// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v9e implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ v9e(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: t9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (!(tLObject2 instanceof bgc)) {
                                    if (!(tLObject2 instanceof cgc)) {
                                        if (tLObject2 instanceof agc) {
                                            int currentTime = ((agc) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(oo6.M0(2131745654, null), oo6.a0("ResetPasswordWait", null, 2131745653, currentTime > 86400 ? oo6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? oo6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? oo6.G(currentTime / 60, "Minutes", new Object[0]) : oo6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((cgc) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(oo6.M0(2131747396, null), null);
                                    String M0 = oo6.M0(2131745654, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = oo6.M0(2131745628, null);
                                    twoStepVerificationActivity2.showDialog(dfVar, new aq8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new Runnable() { // from class: u9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                twoStepVerificationActivity.getClass();
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: u9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                final byte b5 = 3;
                an.h3(new Runnable() { // from class: u9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                an.h3(new Runnable() { // from class: u9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                an.h3(new Runnable() { // from class: u9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.x0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.o0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.p0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                an.h3(new Runnable() { // from class: t9e
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.B0();
                                if (!(tLObject2 instanceof bgc)) {
                                    if (!(tLObject2 instanceof cgc)) {
                                        if (tLObject2 instanceof agc) {
                                            int currentTime = ((agc) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(oo6.M0(2131745654, null), oo6.a0("ResetPasswordWait", null, 2131745653, currentTime > 86400 ? oo6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? oo6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? oo6.G(currentTime / 60, "Minutes", new Object[0]) : oo6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((cgc) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(oo6.M0(2131747396, null), null);
                                    String M0 = oo6.M0(2131745654, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M0;
                                    dfVar.X = oo6.M0(2131745628, null);
                                    twoStepVerificationActivity2.showDialog(dfVar, new aq8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.H.pending_reset_date = 0;
                                    twoStepVerificationActivity2.L0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
