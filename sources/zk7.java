// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ zk7(cm7 cm7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = cm7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        cm7 cm7Var = this.b;
        switch (b) {
            case 0:
                uv7 notificationCenter = cm7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, tL_chatFull, 0, bool, bool);
                break;
            default:
                uv7 notificationCenter2 = cm7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
