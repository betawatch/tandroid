// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki4 b;

    public /* synthetic */ vh4(ki4 ki4Var, byte b) {
        this.a = b;
        this.b = ki4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ki4 ki4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: wh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ki4 ki4Var2 = ki4Var;
                        switch (b3) {
                            case 0:
                                ki4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zu2.u(null, 2131750701, m41.b0(ki4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ki4Var2.h0(tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                ki4Var.getClass();
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: wh4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ki4 ki4Var2 = ki4Var;
                        switch (b32) {
                            case 0:
                                ki4Var2.F = 0;
                                if (tL_error2 == null) {
                                    zu2.u(null, 2131750701, m41.b0(ki4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                ki4Var2.h0(tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
