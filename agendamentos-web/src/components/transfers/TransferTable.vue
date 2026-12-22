<script setup lang="ts">
import DataTable from 'primevue/datatable'
import Column from 'primevue/column'

import type { TransferResponse } from '@/types/transfer'

defineProps<{
  transfers: TransferResponse[]
  loading: boolean
  totalRecords: number
  rows: number
  first: number
}>()

const emit = defineEmits<{
  page: [event: { page: number; rows: number }]
  sort: [event: { sortField?: string; sortOrder?: number | null }]
}>()

const dateFormatter = new Intl.DateTimeFormat('pt-BR', {
  day: '2-digit',
  month: '2-digit',
  year: 'numeric',
  timeZone: 'UTC'
})

function formatDate(value?: string) {
  if (!value) return '-'

  if (/^\d{2}\/\d{2}\/\d{4}/.test(value)) {
    return value.slice(0, 10)
  }

  const date = new Date(`${value.slice(0, 10)}T00:00:00Z`)

  return Number.isNaN(date.getTime()) ? value : dateFormatter.format(date)
}
</script>

<template>
  <DataTable
      :value="transfers"
      :loading="loading"
      :totalRecords="totalRecords"
      :rows="rows"
      :first="first"
      :lazy="true"
      :paginator="true"
      removableSort
      dataKey="id"
      @page="emit('page', $event)"
      @sort="emit('sort', $event)"
  >
    <Column field="sourceAccountNumber" header="Conta de origem" sortable />
    <Column field="destinationAccountNumber" header="Conta de destino" sortable />

    <Column field="amount" header="Valor" sortable>
      <template #body="{ data }">
        {{ data.amount.toLocaleString('pt-BR', {
        style: 'currency',
        currency: 'BRL'
      }) }}
      </template>
    </Column>

    <Column field="fee" header="Taxa" sortable>
      <template #body="{ data }">
        {{ data.fee.toLocaleString('pt-BR', {
        style: 'currency',
        currency: 'BRL'
      }) }}
      </template>
    </Column>

    <Column field="transferDate" header="Data da transferência" sortable>
      <template #body="{ data }">
        {{ formatDate(data.transferDate) }}
      </template>
    </Column>

    <Column field="schedulingDate" header="Data do agendamento" sortable>
      <template #body="{ data }">
        {{ formatDate(data.schedulingDate) }}
      </template>
    </Column>
  </DataTable>
</template>
