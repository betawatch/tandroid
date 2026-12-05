// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh4 b;

    public /* synthetic */ yg4(nh4 nh4Var, byte b) {
        this.a = b;
        this.b = nh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nh4 nh4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: zg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nh4 nh4Var2 = nh4Var;
                        switch (b3) {
                            case 0:
                                nh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zt2.u(null, 2131750699, c41.b0(nh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                nh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                nh4Var.getClass();
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: zg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nh4 nh4Var2 = nh4Var;
                        switch (b32) {
                            case 0:
                                nh4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zt2.u(null, 2131750699, c41.b0(nh4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                nh4Var2.g0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
