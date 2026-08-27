package com.skigear.mall.common;

public final class Constants {
    private Constants() {
    }

    public static final int ROLE_USER = 0;
    public static final int ROLE_ADMIN = 1;
    public static final int STATUS_DISABLED = 0;
    public static final int STATUS_ENABLED = 1;

    public static final int PRODUCT_OFF = 0;
    public static final int PRODUCT_ON = 1;

    public static final int ORDER_CANCELLED = 0;
    public static final int ORDER_PENDING_PAY = 1;
    public static final int ORDER_PENDING_SHIP = 2;
    public static final int ORDER_PENDING_RECEIVE = 3;
    public static final int ORDER_FINISHED = 4;
}
