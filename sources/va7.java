// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb7 b;

    public /* synthetic */ va7(bb7 bb7Var, byte b) {
        this.a = b;
        this.b = bb7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bb7 bb7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: ua7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bb7 bb7Var2 = bb7Var;
                        switch (b3) {
                            case 0:
                                bb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                bb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                bb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: ua7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bb7 bb7Var2 = bb7Var;
                        switch (b32) {
                            case 0:
                                bb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                bb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                bb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                ol.d3(new Runnable() { // from class: ua7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bb7 bb7Var2 = bb7Var;
                        switch (b32) {
                            case 0:
                                bb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                bb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                bb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
