// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ ydf(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: wdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.A0();
                                if (!(tLObject2 instanceof ted)) {
                                    if (!(tLObject2 instanceof ued)) {
                                        if (tLObject2 instanceof sed) {
                                            int currentTime = ((sed) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(rf6.M0(2131745621, null), rf6.a0("ResetPasswordWait", null, 2131745620, currentTime > 86400 ? rf6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? rf6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? rf6.G(currentTime / 60, "Minutes", new Object[0]) : rf6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((ued) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                                    String M0 = rf6.M0(2131745621, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(bfVar, new of8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (loa.d(flb.b, tLObject2)) {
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
                pm.h3(new Runnable() { // from class: xdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b4) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                twoStepVerificationActivity.getClass();
                final byte b4 = 3;
                pm.h3(new Runnable() { // from class: xdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                twoStepVerificationActivity.getClass();
                final byte b5 = 2;
                pm.h3(new Runnable() { // from class: xdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                twoStepVerificationActivity.getClass();
                pm.h3(new Runnable() { // from class: xdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 5:
                twoStepVerificationActivity.getClass();
                final byte b6 = 4;
                pm.h3(new Runnable() { // from class: xdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.t0(jxbVar2, tLObject2);
                                break;
                            case 1:
                                twoStepVerificationActivity2.p0(jxbVar2, tLObject2);
                                break;
                            case 2:
                                twoStepVerificationActivity2.n0(jxbVar2, tLObject2);
                                break;
                            case 3:
                                twoStepVerificationActivity2.w0(jxbVar2, tLObject2);
                                break;
                            default:
                                twoStepVerificationActivity2.o0(jxbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            default:
                pm.h3(new Runnable() { // from class: wdf
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b3;
                        TLObject tLObject2 = tLObject;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        switch (b42) {
                            case 0:
                                twoStepVerificationActivity2.A0();
                                if (!(tLObject2 instanceof ted)) {
                                    if (!(tLObject2 instanceof ued)) {
                                        if (tLObject2 instanceof sed) {
                                            int currentTime = ((sed) tLObject2).retry_date - twoStepVerificationActivity2.getConnectionsManager().getCurrentTime();
                                            twoStepVerificationActivity2.J0(rf6.M0(2131745621, null), rf6.a0("ResetPasswordWait", null, 2131745620, currentTime > 86400 ? rf6.G(currentTime / 86400, "Days", new Object[0]) : currentTime > 3600 ? rf6.G(currentTime / 86400, "Hours", new Object[0]) : currentTime > 60 ? rf6.G(currentTime / 60, "Minutes", new Object[0]) : rf6.G(Math.max(1, currentTime), "Seconds", new Object[0])));
                                            break;
                                        }
                                    } else {
                                        twoStepVerificationActivity2.H.pending_reset_date = ((ued) tLObject2).until_date;
                                        twoStepVerificationActivity2.L0();
                                        break;
                                    }
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(twoStepVerificationActivity2.getParentActivity());
                                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                                    String M0 = rf6.M0(2131745621, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    bfVar.X = rf6.M0(2131745595, null);
                                    twoStepVerificationActivity2.showDialog(bfVar, new of8(twoStepVerificationActivity2, (byte) 14));
                                    break;
                                }
                                break;
                            default:
                                if (loa.d(flb.b, tLObject2)) {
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
