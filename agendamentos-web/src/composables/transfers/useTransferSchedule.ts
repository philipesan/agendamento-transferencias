import { computed, onMounted, reactive, ref } from 'vue'
import { useToast } from 'primevue/usetoast'

import { transferService } from '@/services/transferService'
import type { TransferFeeRule, TransferScheduleRequest } from '@/types/transfer'

export type TransferScheduleForm = {
  sourceAccount: string
  destinationAccount: string
  amount: number | null
  transferDate: Date | null
}

type FormField = keyof TransferScheduleRequest
type FormErrors = Partial<Record<FormField, string>>

export function useTransferSchedule() {
  const toast = useToast()
  const feeRules = ref<TransferFeeRule[]>([])
  const submitting = ref(false)
  const errors = reactive<FormErrors>({})
  const form = reactive<TransferScheduleForm>({
    sourceAccount: '',
    destinationAccount: '',
    amount: null,
    transferDate: null
  })

  const minimumTransferDate = computed(() => {
    const date = new Date()
    date.setHours(0, 0, 0, 0)
    return date
  })

  const daysInAdvance = computed(() => {
    if (!form.transferDate) return null

    const today = new Date()
    const todayUtc = Date.UTC(today.getFullYear(), today.getMonth(), today.getDate())
    const transferDateUtc = Date.UTC(
      form.transferDate.getFullYear(),
      form.transferDate.getMonth(),
      form.transferDate.getDate()
    )

    return Math.round((transferDateUtc - todayUtc) / 86_400_000)
  })

  const applicableFeeRule = computed(() => {
    if (daysInAdvance.value === null) return undefined

    return feeRules.value.find(rule =>
      daysInAdvance.value! >= rule.minDays && daysInAdvance.value! <= rule.maxDays
    )
  })

  const estimatedFee = computed(() => {
    if (!applicableFeeRule.value || form.amount === null || form.amount <= 0) {
      return null
    }

    const { fixedFee, percentage } = applicableFeeRule.value

    // Equivalente ao TransferFeeCalculator: fixedFee + amount * percentage,
    // arredondado para 2 casas com HALF_UP.
    return Math.round((fixedFee + form.amount * percentage) * 100 + Number.EPSILON) / 100
  })

  const feeLabel = computed(() => {
    if (daysInAdvance.value === null || form.amount === null || form.amount <= 0) {
      return 'Informe a data e o valor para consultar a taxa.'
    }

    if (!applicableFeeRule.value) {
      return 'Não é possível agendar para esta data, pois não há uma taxa disponível.'
    }

    return 'Taxa prevista para a data selecionada.'
  })

  const canSchedule = computed(() => applicableFeeRule.value !== undefined)

  function formatCurrency(value: number) {
    return value.toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })
  }

  function clearErrors() {
    Object.keys(errors).forEach(key => {
      delete errors[key as FormField]
    })
  }

  function validate() {
    clearErrors()

    if (!/^\d{10}$/.test(form.sourceAccount)) {
      errors.sourceAccount = 'A conta deve conter exatamente 10 dígitos.'
    }

    if (!/^\d{10}$/.test(form.destinationAccount)) {
      errors.destinationAccount = 'A conta deve conter exatamente 10 dígitos.'
    }

    if (form.amount === null || form.amount <= 0) {
      errors.amount = 'O valor deve ser maior que zero.'
    }

    if (!form.transferDate || form.transferDate < minimumTransferDate.value) {
      errors.transferDate = 'A data deve ser hoje ou posterior.'
    }

    return Object.keys(errors).length === 0
  }

  function formatDate(date: Date) {
    const year = date.getFullYear()
    const month = String(date.getMonth() + 1).padStart(2, '0')
    const day = String(date.getDate()).padStart(2, '0')

    return `${year}-${month}-${day}`
  }

  function resetForm() {
    form.sourceAccount = ''
    form.destinationAccount = ''
    form.amount = null
    form.transferDate = null
    clearErrors()
  }

  async function schedule() {
    if (!validate() || !form.transferDate || form.amount === null || !applicableFeeRule.value) {
      return false
    }

    const request: TransferScheduleRequest = {
      sourceAccount: form.sourceAccount,
      destinationAccount: form.destinationAccount,
      amount: form.amount,
      transferDate: formatDate(form.transferDate)
    }

    submitting.value = true

    try {
      await transferService.schedule(request)
      toast.add({
        severity: 'success',
        summary: 'Transferência agendada',
        detail: 'O agendamento foi criado com sucesso.',
        life: 4000
      })
      return true
    } finally {
      submitting.value = false
    }
  }

  async function loadFeeRules() {
    try {
      feeRules.value = await transferService.findFeeRules()
    } catch {
      // O interceptor do Axios já apresenta a notificação de erro.
    }
  }

  onMounted(loadFeeRules)

  return {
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
  }
}
