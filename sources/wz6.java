// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class wz6 extends ci3 {
    public boolean B0 = false;
    public cq C0;
    public j17 D0;

    public wz6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // ci3
    public final Dialog P() {
        if (this.B0) {
            s07 s07Var = new s07(n());
            this.C0 = s07Var;
            Q();
            s07Var.f(this.D0);
        } else {
            vz6 vz6Var = new vz6(n());
            this.C0 = vz6Var;
            Q();
            vz6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        j17 j17Var = this.D0;
        if (j17Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                j17Var = j17.b(bundle.getBundle("selector"));
                this.D0 = j17Var;
            }
            if (j17Var == null) {
                this.D0 = j17.c;
            }
        }
    }

    @Override // os4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        cq cqVar = this.C0;
        if (cqVar == null) {
            return;
        }
        if (!this.B0) {
            vz6 vz6Var = (vz6) cqVar;
            vz6Var.getWindow().setLayout(o2f.a(vz6Var.getContext()), -2);
        } else {
            s07 s07Var = (s07) cqVar;
            Context context = s07Var.n;
            s07Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : o2f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
