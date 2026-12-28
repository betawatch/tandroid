// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class w07 extends cj3 {
    public boolean E0 = false;
    public pq F0;
    public i27 G0;

    public w07() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // cj3
    public final Dialog P() {
        if (this.E0) {
            q17 q17Var = new q17(n());
            this.F0 = q17Var;
            Q();
            q17Var.f(this.G0);
        } else {
            v07 v07Var = new v07(n());
            this.F0 = v07Var;
            Q();
            v07Var.h(this.G0);
        }
        return this.F0;
    }

    public final void Q() {
        i27 i27Var = this.G0;
        if (i27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                i27Var = i27.b(bundle.getBundle("selector"));
                this.G0 = i27Var;
            }
            if (i27Var == null) {
                this.G0 = i27.c;
            }
        }
    }

    @Override // zt4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        pq pqVar = this.F0;
        if (pqVar == null) {
            return;
        }
        if (!this.E0) {
            v07 v07Var = (v07) pqVar;
            v07Var.getWindow().setLayout(bsh.a(v07Var.getContext()), -2);
        } else {
            q17 q17Var = (q17) pqVar;
            Context context = q17Var.n;
            q17Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : bsh.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
