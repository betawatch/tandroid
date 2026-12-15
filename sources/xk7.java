// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ xk7(am7 am7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = am7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        am7 am7Var = this.b;
        switch (b) {
            case 0:
                sv7 notificationCenter = am7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                sv7 notificationCenter2 = am7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
