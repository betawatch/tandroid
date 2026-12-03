// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db7 b;

    public /* synthetic */ xa7(db7 db7Var, byte b) {
        this.a = b;
        this.b = db7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final db7 db7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: wa7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        db7 db7Var2 = db7Var;
                        switch (b3) {
                            case 0:
                                db7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                db7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                db7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: wa7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        db7 db7Var2 = db7Var;
                        switch (b32) {
                            case 0:
                                db7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                db7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                db7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pl.e3(new Runnable() { // from class: wa7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        db7 db7Var2 = db7Var;
                        switch (b32) {
                            case 0:
                                db7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                db7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                db7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
