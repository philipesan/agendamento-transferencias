
<script setup lang="ts">
import InputText from 'primevue/inputtext'
import DatePicker from 'primevue/datepicker'
import Button from 'primevue/button'
import type { TransferFilterForm } from '@/types/transfer'

const filters = defineModel<TransferFilterForm>({ required: true })

const emit = defineEmits<{
  search: [filters: TransferFilterForm]
  clear: []
}>()
</script>

<template>
  <div class="filters-container">

    <div class="filter-field">
      <label>Conta de origem</label>
      <InputText
          v-model="filters.sourceAccount"
          placeholder="Digite a conta (10 dígitos)"
          maxlength="10"
      />
    </div>

    <div class="filter-field">
      <label>Conta de destino</label>
      <InputText
          v-model="filters.destinationAccount"
          placeholder="Digite a conta (10 dígitos)"
          maxlength="10"
      />
    </div>

    <div class="filter-field date-range-field">
      <label>Data da transferência</label>
      <DatePicker
          v-model="filters.transferDateRange"
          placeholder="Selecione o período"
          dateFormat="dd/mm/yy"
          selectionMode="range"
          :manualInput="false"
          showIcon
      />
    </div>

    <div class="filter-field date-range-field">
      <label>Data do agendamento</label>
      <DatePicker
          v-model="filters.schedulingDateRange"
          placeholder="Selecione o período"
          dateFormat="dd/mm/yy"
          selectionMode="range"
          :manualInput="false"
          showIcon
      />
    </div>

    <div class="filter-actions">
      <Button
          label="Pesquisar"
          icon="pi pi-search"
          class="search-button"
          @click="emit('search', filters)"
      />

      <Button
          label="Limpar"
          icon="pi pi-refresh"
          text
          class="clear-button"
          @click="emit('clear')"
      />
    </div>

  </div>
</template>
