// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ww6 extends fg3 {
    public boolean B0 = false;
    public dp C0;
    public iy6 D0;

    public ww6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // fg3
    public final Dialog P() {
        if (this.B0) {
            rx6 rx6Var = new rx6(n());
            this.C0 = rx6Var;
            Q();
            rx6Var.f(this.D0);
        } else {
            vw6 vw6Var = new vw6(n());
            this.C0 = vw6Var;
            Q();
            vw6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        iy6 iy6Var = this.D0;
        if (iy6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                iy6Var = iy6.b(bundle.getBundle("selector"));
                this.D0 = iy6Var;
            }
            if (iy6Var == null) {
                this.D0 = iy6.c;
            }
        }
    }

    @Override // jq4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dp dpVar = this.C0;
        if (dpVar == null) {
            return;
        }
        if (!this.B0) {
            vw6 vw6Var = (vw6) dpVar;
            vw6Var.getWindow().setLayout(eye.a(vw6Var.getContext()), -2);
        } else {
            rx6 rx6Var = (rx6) dpVar;
            Context context = rx6Var.n;
            rx6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : eye.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
