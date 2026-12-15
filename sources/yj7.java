// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ yj7(wl7 wl7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = wl7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        wl7 wl7Var = this.b;
        switch (b) {
            case 0:
                ov7 notificationCenter = wl7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                ov7 notificationCenter2 = wl7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
