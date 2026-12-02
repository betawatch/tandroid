// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
