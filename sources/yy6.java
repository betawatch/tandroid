// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class yy6 extends rh3 {
    public boolean B0 = false;
    public qp C0;
    public l07 D0;

    public yy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // rh3
    public final Dialog P() {
        if (this.B0) {
            tz6 tz6Var = new tz6(n());
            this.C0 = tz6Var;
            Q();
            tz6Var.f(this.D0);
        } else {
            xy6 xy6Var = new xy6(n());
            this.C0 = xy6Var;
            Q();
            xy6Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        l07 l07Var = this.D0;
        if (l07Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                l07Var = l07.b(bundle.getBundle("selector"));
                this.D0 = l07Var;
            }
            if (l07Var == null) {
                this.D0 = l07.c;
            }
        }
    }

    @Override // is4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        qp qpVar = this.C0;
        if (qpVar == null) {
            return;
        }
        if (!this.B0) {
            xy6 xy6Var = (xy6) qpVar;
            xy6Var.getWindow().setLayout(y1f.a(xy6Var.getContext()), -2);
        } else {
            tz6 tz6Var = (tz6) qpVar;
            Context context = tz6Var.n;
            tz6Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : y1f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
