// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xxa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ xxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: owa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wza wzaVar2 = wzaVar;
                        switch (b3) {
                            case 0:
                                hwa hwaVar = wzaVar2.o3;
                                wzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z = wzaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm.users, false);
                                    wzaVar2.m3 = paymentForm;
                                    gl.r(hwaVar);
                                    gl.d3(hwaVar);
                                    break;
                                }
                            default:
                                wzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z2 = wzaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm2.users, false);
                                    wzaVar2.m3 = paymentForm2;
                                    wzaVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: owa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        wza wzaVar2 = wzaVar;
                        switch (b32) {
                            case 0:
                                hwa hwaVar = wzaVar2.o3;
                                wzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z = wzaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm.users, false);
                                    wzaVar2.m3 = paymentForm;
                                    gl.r(hwaVar);
                                    gl.d3(hwaVar);
                                    break;
                                }
                            default:
                                wzaVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    h31 Z2 = wzaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(wzaVar2.a).j4(paymentForm2.users, false);
                                    wzaVar2.m3 = paymentForm2;
                                    wzaVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
