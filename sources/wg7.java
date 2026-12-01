// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi7 b;
    public final /* synthetic */ TLRPC.TL_chatFull c;

    public /* synthetic */ wg7(vi7 vi7Var, TLRPC.TL_chatFull tL_chatFull, byte b) {
        this.a = b;
        this.b = vi7Var;
        this.c = tL_chatFull;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatFull tL_chatFull = this.c;
        vi7 vi7Var = this.b;
        switch (b) {
            case 0:
                or7 notificationCenter = vi7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(31, tL_chatFull, 0, bool, bool);
                break;
            default:
                or7 notificationCenter2 = vi7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(31, tL_chatFull, 0, bool2, bool2);
                break;
        }
    }
}
