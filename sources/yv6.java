// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class yv6 extends kg3 {
    public boolean E0 = false;
    public rq F0;
    public kx6 G0;

    public yv6() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // kg3
    public final Dialog P() {
        if (this.E0) {
            sw6 sw6Var = new sw6(n());
            this.F0 = sw6Var;
            Q();
            sw6Var.f(this.G0);
        } else {
            xv6 xv6Var = new xv6(n());
            this.F0 = xv6Var;
            Q();
            xv6Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        kx6 kx6Var = this.G0;
        if (kx6Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                kx6Var = kx6.b(bundle.getBundle("selector"));
                this.G0 = kx6Var;
            }
            if (kx6Var == null) {
                this.G0 = kx6.c;
            }
        }
    }

    @Override // sp4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        rq rqVar = this.F0;
        if (rqVar == null) {
            return;
        }
        if (!this.E0) {
            xv6 xv6Var = (xv6) rqVar;
            xv6Var.getWindow().setLayout(y3i.a(xv6Var.getContext()), -2);
        } else {
            sw6 sw6Var = (sw6) rqVar;
            Context context = sw6Var.n;
            sw6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : y3i.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
