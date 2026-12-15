// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ x5b(a7b a7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = a7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ij7.s1(a7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
