// default package

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow0 b;

    public /* synthetic */ zu0(ow0 ow0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                sv0 sv0Var = ow0Var.c;
                if (sv0Var != null) {
                    sv0Var.b();
                }
                LaunchActivity.K();
                break;
            case 1:
                if (ow0Var.T) {
                    ow0Var.T = false;
                    sv0 sv0Var2 = ow0Var.c;
                    if (sv0Var2 != null) {
                        sv0Var2.t(false);
                    }
                }
                ow0Var.a();
                ow0Var.O = false;
                ow0Var.Q = 0L;
                ow0Var.U = false;
                kw0 kw0Var = ow0Var.a;
                if (kw0Var != null) {
                    kw0Var.onResume();
                    ow0Var.a.reload();
                    break;
                }
                break;
            default:
                mw0 mw0Var = ow0Var.K0;
                qr0 qr0Var = ow0Var.l0;
                qr0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", qr0Var.c());
                    if (qr0Var.c()) {
                        jSONObject.put("access_requested", qr0Var.d);
                        if (qr0Var.d) {
                            if (qr0Var.e && qr0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                ow0Var.u(mw0Var, "location_checked", jSONObject);
                break;
        }
    }
}
