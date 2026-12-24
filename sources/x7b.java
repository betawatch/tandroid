// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a9b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ x7b(a9b a9bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = a9bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                break;
            default:
                pk7.u1(a9bVar.a).b4(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
