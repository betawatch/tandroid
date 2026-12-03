// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ y1b(c3b c3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                ah7.s1(c3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                ah7.s1(c3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                ah7.s1(c3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                ah7.s1(c3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ah7.s1(c3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
