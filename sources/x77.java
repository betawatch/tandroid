// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class x77 extends fm3 {
    public boolean E0 = false;
    public er F0;
    public y87 G0;

    public x77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // fm3, cy4
    public final void I() {
        super.I();
        er erVar = this.F0;
        if (erVar == null || this.E0) {
            return;
        }
        ((w77) erVar).i(false);
    }

    @Override // fm3
    public final Dialog P() {
        if (this.E0) {
            r87 r87Var = new r87(n());
            this.F0 = r87Var;
            r87Var.i(this.G0);
        } else {
            this.F0 = new w77(n());
        }
        return this.F0;
    }

    @Override // cy4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        er erVar = this.F0;
        if (erVar != null) {
            if (this.E0) {
                ((r87) erVar).j();
            } else {
                ((w77) erVar).s();
            }
        }
    }
}
