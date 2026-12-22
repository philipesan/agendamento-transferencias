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
        filters.value = {}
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
        search,
        clearFilters
    }
}
