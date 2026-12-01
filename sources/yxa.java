// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ yxa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: pwa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        xza xzaVar2 = xzaVar;
                        switch (b3) {
                            case 0:
                                iwa iwaVar = xzaVar2.o3;
                                xzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z = xzaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm.users, false);
                                    xzaVar2.m3 = paymentForm;
                                    gl.r(iwaVar);
                                    gl.d3(iwaVar);
                                    break;
                                }
                            default:
                                xzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z2 = xzaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm2.users, false);
                                    xzaVar2.m3 = paymentForm2;
                                    xzaVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: pwa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        xza xzaVar2 = xzaVar;
                        switch (b32) {
                            case 0:
                                iwa iwaVar = xzaVar2.o3;
                                xzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z = xzaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm.users, false);
                                    xzaVar2.m3 = paymentForm;
                                    gl.r(iwaVar);
                                    gl.d3(iwaVar);
                                    break;
                                }
                            default:
                                xzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z2 = xzaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(xzaVar2.a).j4(paymentForm2.users, false);
                                    xzaVar2.m3 = paymentForm2;
                                    xzaVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
