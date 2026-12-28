// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd7 b;

    public /* synthetic */ yc7(dd7 dd7Var, byte b) {
        this.a = b;
        this.b = dd7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dd7 dd7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: xc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dd7 dd7Var2 = dd7Var;
                        switch (b3) {
                            case 0:
                                dd7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                dd7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                dd7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: xc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dd7 dd7Var2 = dd7Var;
                        switch (b32) {
                            case 0:
                                dd7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                dd7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                dd7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: xc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dd7 dd7Var2 = dd7Var;
                        switch (b32) {
                            case 0:
                                dd7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                dd7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                dd7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
