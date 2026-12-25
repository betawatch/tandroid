// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class veb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zfb b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ veb(zfb zfbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = zfbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                break;
            default:
                cq7.w1(zfbVar.a).e4(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
