// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf4 b;

    public /* synthetic */ xe4(mf4 mf4Var, byte b) {
        this.a = b;
        this.b = mf4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mf4 mf4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: ye4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mf4 mf4Var2 = mf4Var;
                        switch (b3) {
                            case 0:
                                mf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ls2.u(null, 2131750699, e31.b0(mf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                mf4Var2.f0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                mf4Var.getClass();
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: ye4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mf4 mf4Var2 = mf4Var;
                        switch (b32) {
                            case 0:
                                mf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ls2.u(null, 2131750699, e31.b0(mf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                mf4Var2.f0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
