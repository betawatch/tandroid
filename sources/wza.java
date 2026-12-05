// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ wza(d2b d2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                kh7.s1(d2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                kh7.s1(d2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
