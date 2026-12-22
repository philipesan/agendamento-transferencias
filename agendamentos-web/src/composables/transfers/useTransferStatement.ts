import { ref } from 'vue'

import {transferService} from '@/services/transferService'
import type {
    TransferFilterForm,
    TransferFilters,
    TransferResponse
} from '@/types/transfer'

export function useTransferStatement() {
    const transfers = ref<TransferResponse[]>([])
    const loading = ref(false)

    const page = ref(0)
    const rows = ref(10)
    const totalRecords = ref(0)
    const filters = ref<TransferFilters>({})

    const sortFields: Record<string, string> = {
        sourceAccountNumber: 'sourceAccount.accountNumber',
        destinationAccountNumber: 'destinationAccount.accountNumber',
        amount: 'amount',
        fee: 'fee',
        transferDate: 'transferDate',
        schedulingDate: 'schedulingDate'
    }

    async function loadTransfers() {
        loading.value = true

        try {
            const response = await transferService.findAll({
                ...filters.value,
                page: page.value,
                size: rows.value
            })

            transfers.value = response.content
            totalRecords.value = response.totalElements
        } catch {
            // O interceptor do Axios já apresenta a notificação de erro.
        } finally {
            loading.value = false
        }
    }

    async function changePage(event: { page: number; rows: number }) {
        page.value = event.page
        rows.value = event.rows

        await loadTransfers()
    }

    async function changeSort(event: { sortField?: string; sortOrder?: number | null }) {
        const newSortField = event.sortField
        const newSortOrder = event.sortOrder === 1 ? 1 : event.sortOrder === -1 ? -1 : null

        if (!newSortOrder) {
            filters.value.sort = undefined
            page.value = 0

            await loadTransfers()
            return
        }

        if (!newSortField || !sortFields[newSortField]) return

        filters.value.sort = `${sortFields[newSortField]},${newSortOrder === 1 ? 'asc' : 'desc'}`
        page.value = 0

        await loadTransfers()
    }

    function formatDate(date: Date | null) {
        if (!date) return undefined

        const year = date.getFullYear()
        const month = String(date.getMonth() + 1).padStart(2, '0')
        const day = String(date.getDate()).padStart(2, '0')

        return `${year}-${month}-${day}`
    }

    async function search(newFilters: TransferFilterForm) {
        const [startTransferDate, endTransferDate] = newFilters.transferDateRange
        const [startSchedulingDate, endSchedulingDate] = newFilters.schedulingDateRange

        filters.value = {
            sort: filters.value.sort,
            sourceAccount: newFilters.sourceAccount || undefined,
            destinationAccount: newFilters.destinationAccount || undefined,
            startSchedulingDate: formatDate(startSchedulingDate),
            endSchedulingDate: formatDate(endSchedulingDate),
            startTransferDate: formatDate(startTransferDate),
            endTransferDate: formatDate(endTransferDate)
        }
        page.value = 0

        await loadTransfers()
    }

    async function clearFilters() {
        filters.value = { sort: filters.value.sort }
        page.value = 0

        await loadTransfers()
    }

    return {
        transfers,
        loading,
        page,
        rows,
        totalRecords,
        loadTransfers,
        changePage,
        changeSort,
        search,
        clearFilters
    }
}
