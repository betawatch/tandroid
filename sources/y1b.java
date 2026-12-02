// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            default:
                zg7.s1(c3bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
