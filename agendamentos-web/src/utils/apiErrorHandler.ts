type ErrorNotifier = (message: string) => void
let errorNotifier: ErrorNotifier | null = null

export function registerErrorNotifier(notifier: ErrorNotifier) {
    errorNotifier = notifier
}

export function notifyApiError(message: string) {
    errorNotifier?.(message)
}