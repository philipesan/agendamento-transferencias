<script setup lang="ts">
import { watch } from 'vue'
import Button from 'primevue/button'
import DatePicker from 'primevue/datepicker'
import Dialog from 'primevue/dialog'
import InputNumber from 'primevue/inputnumber'
import InputText from 'primevue/inputtext'

import { useTransferSchedule } from '@/composables/transfers/useTransferSchedule'

const visible = defineModel<boolean>('visible', { required: true })

const emit = defineEmits<{ scheduled: [] }>()

const {
  form,
  errors,
  submitting,
  minimumTransferDate,
  estimatedFee,
  feeLabel,
  canSchedule,
  formatCurrency,
  resetForm,
  schedule
} = useTransferSchedule()

function close() {
  visible.value = false
  resetForm()
}

watch(visible, isVisible => {
  if (isVisible) resetForm()
})

async function handleSchedule() {
  if (await schedule()) {
    visible.value = false
    resetForm()
    emit('scheduled')
  }
}
</script>

<template>
  <Dialog
    v-model:visible="visible"
    modal
    :draggable="false"
    :closable="true"
    class="transfer-dialog"
    :style="{ width: '630px' }"
    @hide="resetForm"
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
          <label for="source-account">Conta de origem <span>*</span></label>
          <InputText
            id="source-account"
            v-model="form.sourceAccount"
            placeholder="Digite a conta (10 dígitos)"
            maxlength="10"
            :invalid="!!errors.sourceAccount"
          />
          <small v-if="errors.sourceAccount" class="field-error">{{ errors.sourceAccount }}</small>
        </div>

        <div class="form-field">
          <label for="destination-account">Conta de destino <span>*</span></label>
          <InputText
            id="destination-account"
            v-model="form.destinationAccount"
            placeholder="Digite a conta (10 dígitos)"
            maxlength="10"
            :invalid="!!errors.destinationAccount"
          />
          <small v-if="errors.destinationAccount" class="field-error">{{ errors.destinationAccount }}</small>
        </div>

        <div class="form-field">
          <label for="transfer-amount">Valor da transferência <span>*</span></label>
          <InputNumber
            inputId="transfer-amount"
            v-model="form.amount"
            placeholder="0,00"
            mode="currency"
            currency="BRL"
            locale="pt-BR"
            :min="0"
            :invalid="!!errors.amount"
          />
          <small v-if="errors.amount" class="field-error">{{ errors.amount }}</small>
        </div>

        <div class="form-field">
          <label for="transfer-date">Data da transferência <span>*</span></label>
          <DatePicker
            inputId="transfer-date"
            v-model="form.transferDate"
            placeholder="dd/mm/aaaa"
            dateFormat="dd/mm/yy"
            :minDate="minimumTransferDate"
            :manualInput="false"
            showIcon
            :invalid="!!errors.transferDate"
          />
          <small v-if="errors.transferDate" class="field-error">{{ errors.transferDate }}</small>
        </div>
      </div>

      <div class="fee-preview">
        <div class="fee-icon">
          <i class="pi pi-info-circle"></i>
        </div>
        <div class="fee-content">
          <strong>Prévia da taxa</strong>
          <h2>{{ estimatedFee === null ? '—' : formatCurrency(estimatedFee) }}</h2>
          <p>{{ feeLabel }}</p>
        </div>
      </div>

      <div class="dialog-actions">
        <Button label="Cancelar" outlined class="cancel-button" :disabled="submitting" @click="close" />
        <Button
          label="Agendar transferência"
          icon="pi pi-check"
          class="confirm-button"
          :loading="submitting"
          :disabled="!canSchedule || submitting"
          @click="handleSchedule"
        />
      </div>
    </div>
  </Dialog>
</template>

<style scoped>
.field-error {
  color: #d32f2f;
  font-size: 12px;
}
</style>
