// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ x1b(b3b b3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = b3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        b3b b3bVar = this.b;
        switch (b) {
            case 0:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            default:
                yg7.s1(b3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
