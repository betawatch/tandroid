// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf4 b;

    public /* synthetic */ ye4(nf4 nf4Var, byte b) {
        this.a = b;
        this.b = nf4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nf4 nf4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hm.c3(new Runnable() { // from class: ze4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nf4 nf4Var2 = nf4Var;
                        switch (b3) {
                            case 0:
                                nf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ht2.v(null, 2131750675, d41.b0(nf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                nf4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                nf4Var.getClass();
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: ze4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nf4 nf4Var2 = nf4Var;
                        switch (b32) {
                            case 0:
                                nf4Var2.F = 0;
                                if (tL_error2 == null) {
                                    ht2.v(null, 2131750675, d41.b0(nf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                nf4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
