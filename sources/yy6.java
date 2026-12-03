// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class yy6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public zz6 D0;

    public yy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // rh3, yr4
    public final void I() {
        super.I();
        pp ppVar = this.C0;
        if (ppVar == null || this.B0) {
            return;
        }
        ((xy6) ppVar).i(false);
    }

    @Override // rh3
    public final Dialog P() {
        if (this.B0) {
            sz6 sz6Var = new sz6(n());
            this.C0 = sz6Var;
            sz6Var.i(this.D0);
        } else {
            this.C0 = new xy6(n());
        }
        return this.C0;
    }

    @Override // yr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar != null) {
            if (this.B0) {
                ((sz6) ppVar).j();
            } else {
                ((xy6) ppVar).s();
            }
        }
    }
}
