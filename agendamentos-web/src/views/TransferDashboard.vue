<script setup lang="ts">
  import { onMounted, ref } from 'vue';
  import { transferService } from '@/services/transferService'
  import type { TransferFeeRule, TransferFilterForm } from '@/types/transfer'

  import TransferFilters from '@/components/transfers/TransferFilters.vue'
  import TransferTable from '@/components/transfers/TransferTable.vue'

  import { useTransferStatement } from '@/composables/transfers/useTransferStatement.ts'

  import Button from 'primevue/button';
  import Card from 'primevue/card';
  import InputText from 'primevue/inputtext';
  import DatePicker from 'primevue/datepicker';
  import InputNumber from 'primevue/inputnumber';
  import Dialog from 'primevue/dialog';

  const showTransferDialog = ref(false)

  const feeRules = ref<TransferFeeRule[]>([])

  async function loadFeeRules() {
    try {
      feeRules.value = await transferService.findFeeRules()
    } catch {
      // O interceptor do Axios já apresenta a notificação de erro.
    }
  }

  onMounted(loadFeeRules)

  const {
    transfers,
    loading,
    page,
    rows,
    totalRecords,
    loadTransfers,
    changePage,
    search,
    clearFilters
  } = useTransferStatement()

  const filterForm = ref<TransferFilterForm>({
    sourceAccount: '',
    destinationAccount: '',
    transferDateRange: [],
    schedulingDateRange: []
  })

  function resetFilters() {
    filterForm.value = {
      sourceAccount: '',
      destinationAccount: '',
      transferDateRange: [],
      schedulingDateRange: []
    }

    clearFilters()
  }

  onMounted(loadTransfers)
</script>

<template>
  <div class="app-container">

    <!-- Header -->
    <header class="app-header">
      <div class="header-content">
        <div class="brand">
          <i class="pi pi-building-columns brand-icon"></i>

          <div class="brand-divider"></div>

          <div>
            <h1>Agendamento de Transferências</h1>
            <p>Consulte e gerencie seus agendamentos</p>
          </div>
        </div>

        <Button
            label="Nova transferência"
            icon="pi pi-plus"
            class="new-transfer-button"
            @click="showTransferDialog = true"
        />
      </div>
    </header>

    <!-- Main -->
    <main class="main-content">

      <Card class="dashboard-card">

        <template #title>
          <div class="section-title">
            <i class="pi pi-file-edit"></i>
            <span>Extrato de agendamentos</span>
          </div>
        </template>

        <template #content>
          <TransferFilters
              v-model="filterForm"
              @search="search"
              @clear="resetFilters"
          />

          <TransferTable
              :transfers="transfers"
              :loading="loading"
              :total-records="totalRecords"
              :rows="rows"
              :first="page * rows"
              @page="changePage"
          />
        </template>
      </Card>
    </main>

    <!-- Static transfer dialog -->
    <Dialog
        v-model:visible="showTransferDialog"
        modal
        :draggable="false"
        :closable="true"
        class="transfer-dialog"
        :style="{ width: '630px' }"
    >
      <template #header>
        <div class="dialog-title">
          <i class="pi pi-calendar-plus"></i>
          <span>Nova transferência</span>
        </div>
      </template>

      <div class="transfer-form">

        <div class="form-grid">

          <div class="form-field">
            <label>Conta de origem <span>*</span></label>
            <InputText placeholder="Digite a conta (10 dígitos)" />
          </div>

          <div class="form-field">
            <label>Conta de destino <span>*</span></label>
            <InputText placeholder="Digite a conta (10 dígitos)" />
          </div>

          <div class="form-field">
            <label>Valor da transferência <span>*</span></label>
            <InputNumber
                placeholder="0,00"
                mode="currency"
                currency="BRL"
                locale="pt-BR"
            />
          </div>

          <div class="form-field">
            <label>Data da transferência <span>*</span></label>
            <DatePicker
                placeholder="dd/mm/aaaa"
                dateFormat="dd/mm/yy"
                showIcon
            />
          </div>

        </div>

        <!-- Fee Preview -->
        <div class="fee-preview">

          <div class="fee-icon">
            <i class="pi pi-info-circle"></i>
          </div>

          <div class="fee-content">
            <strong>Prévia da taxa</strong>
            <h2>R$ 28,00</h2>
            <p>
              Valor estimado; a taxa final será recalculada pelo servidor.
            </p>
          </div>

        </div>

        <!-- Dialog Actions -->
        <div class="dialog-actions">
          <Button
              label="Cancelar"
              outlined
              class="cancel-button"
              @click="showTransferDialog = false"
          />

          <Button
              label="Agendar transferência"
              icon="pi pi-check"
              class="confirm-button"
          />
        </div>

      </div>
    </Dialog>

  </div>
</template>

<style scoped>

</style>
