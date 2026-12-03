// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb7 b;

    public /* synthetic */ wa7(cb7 cb7Var, byte b) {
        this.a = b;
        this.b = cb7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cb7 cb7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: va7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cb7 cb7Var2 = cb7Var;
                        switch (b3) {
                            case 0:
                                cb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                cb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                cb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: va7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cb7 cb7Var2 = cb7Var;
                        switch (b32) {
                            case 0:
                                cb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                cb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                cb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                ol.d3(new Runnable() { // from class: va7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cb7 cb7Var2 = cb7Var;
                        switch (b32) {
                            case 0:
                                cb7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                cb7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                cb7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
