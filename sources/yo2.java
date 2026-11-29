// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp2 b;

    public /* synthetic */ yo2(dp2 dp2Var, byte b) {
        this.a = b;
        this.b = dp2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dp2 dp2Var = this.b;
        switch (b) {
            case 0:
                dp2Var.b0();
                break;
            default:
                op7 notificationCenter = dp2Var.getNotificationCenter();
                int i = ye7.t5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
