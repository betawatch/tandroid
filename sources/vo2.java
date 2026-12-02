// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
