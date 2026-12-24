// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xjc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ xjc(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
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
                bm.g3(new Runnable() { // from class: vjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.u0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.C0(wi6.M0(2131745682, null), wi6.a0("ResetPasswordWait", null, 2131745681, currentTime > 86400 ? wi6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? wi6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? wi6.G(currentTime / 60, "Minutes", new Object[0]) : wi6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.E.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.E0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                                    String M0 = wi6.M0(2131745682, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131745656, null);
                                    twoStepVerificationActivity2.showDialog(deVar, new qk8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.E.pending_reset_date = 0;
                                    twoStepVerificationActivity2.E0();
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.g3(new Runnable() { // from class: wjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                twoStepVerificationActivity.getClass();
                final byte b4 = 2;
                bm.g3(new Runnable() { // from class: wjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                final byte b5 = 3;
                bm.g3(new Runnable() { // from class: wjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                bm.g3(new Runnable() { // from class: wjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                bm.g3(new Runnable() { // from class: wjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.m0(tLObject2, tL_error2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.i0(tLObject2, tL_error2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.q0(tLObject2, tL_error2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.g0(tLObject2, tL_error2);
                                break;
                            default:
                                twoStepVerificationActivity2.h0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                bm.g3(new Runnable() { // from class: vjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.u0();
                                if (!(tLObject2 instanceof TL_account.resetPasswordOk)) {
                                    if (!(tLObject2 instanceof TL_account.resetPasswordRequestedWait)) {
                                        if (tLObject2 instanceof TL_account.resetPasswordFailedWait) {
                                            int currentTime = ((TL_account.resetPasswordFailedWait) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.C0(wi6.M0(2131745682, null), wi6.a0("ResetPasswordWait", null, 2131745681, currentTime > 86400 ? wi6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? wi6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? wi6.G(currentTime / 60, "Minutes", new Object[0]) : wi6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.E.pending_reset_date = ((TL_account.resetPasswordRequestedWait) tLObject2).until_date;
                                        twoStepVerificationActivity2.E0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                                    String M0 = wi6.M0(2131745682, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = wi6.M0(2131745656, null);
                                    twoStepVerificationActivity2.showDialog(deVar, new qk8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    twoStepVerificationActivity2.E.pending_reset_date = 0;
                                    twoStepVerificationActivity2.E0();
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
