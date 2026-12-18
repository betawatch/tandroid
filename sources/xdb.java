// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ afb b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ xdb(afb afbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = afbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        afb afbVar = this.b;
        switch (b) {
            case 0:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ep7.s1(afbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
