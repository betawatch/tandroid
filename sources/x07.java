// default package

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class x07 extends pi3 {
    public boolean B0 = false;
    public dq C0;
    public j27 D0;

    public x07() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // pi3
    public final Dialog P() {
        if (this.B0) {
            s17 s17Var = new s17(n());
            this.C0 = s17Var;
            Q();
            s17Var.f(this.D0);
        } else {
            w07 w07Var = new w07(n());
            this.C0 = w07Var;
            Q();
            w07Var.h(this.D0);
        }
        return this.C0;
    }

    public final void Q() {
        j27 j27Var = this.D0;
        if (j27Var == null) {
            Bundle bundle = this.f;
            if (bundle != null) {
                j27Var = j27.b(bundle.getBundle("selector"));
                this.D0 = j27Var;
            }
            if (j27Var == null) {
                this.D0 = j27.c;
            }
        }
    }

    @Override // et4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        dq dqVar = this.C0;
        if (dqVar == null) {
            return;
        }
        if (!this.B0) {
            w07 w07Var = (w07) dqVar;
            w07Var.getWindow().setLayout(w4f.a(w07Var.getContext()), -2);
        } else {
            s17 s17Var = (s17) dqVar;
            Context context = s17Var.n;
            s17Var.getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : w4f.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        }
    }
}
