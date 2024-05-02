package com.sugerplus.util

enum class Status(val value :Int) {
    PENDING(0),
    PAYMENT_SUCCESS(1),
    ORDER_FAILED(2),
    CANCELLED(3),
    REJECTED_ADMIN(4),
    ACCEPTED_ADMIN(5),
    PACKED_ORDER(6),
    SHIPPED(7),
    DELIVERED(8),
    ReadyForShipment(9)
}