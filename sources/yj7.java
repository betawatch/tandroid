// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk7 b;

    public /* synthetic */ yj7(gk7 gk7Var, byte b) {
        this.a = b;
        this.b = gk7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gk7 gk7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: xj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gk7 gk7Var2 = gk7Var;
                        switch (b3) {
                            case 0:
                                gk7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                gk7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                gk7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: xj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gk7 gk7Var2 = gk7Var;
                        switch (b32) {
                            case 0:
                                gk7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                gk7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                gk7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: xj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gk7 gk7Var2 = gk7Var;
                        switch (b32) {
                            case 0:
                                gk7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                gk7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                gk7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
