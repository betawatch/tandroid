// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap2 b;

    public /* synthetic */ vo2(ap2 ap2Var, byte b) {
        this.a = b;
        this.b = ap2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap2 ap2Var = this.b;
        switch (b) {
            case 0:
                ap2Var.b0();
                break;
            default:
                or7 notificationCenter = ap2Var.getNotificationCenter();
                int i = fg7.s5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
