// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej7 b;

    public /* synthetic */ xi7(ej7 ej7Var, byte b) {
        this.a = b;
        this.b = ej7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ej7 ej7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: wi7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej7 ej7Var2 = ej7Var;
                        switch (b3) {
                            case 0:
                                ej7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ej7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                ej7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: wi7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej7 ej7Var2 = ej7Var;
                        switch (b32) {
                            case 0:
                                ej7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ej7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                ej7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                cm.f3(new Runnable() { // from class: wi7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ej7 ej7Var2 = ej7Var;
                        switch (b32) {
                            case 0:
                                ej7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ej7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                ej7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
