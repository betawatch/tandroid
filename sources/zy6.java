// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class zy6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public a07 D0;

    public zy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // rh3, zr4
    public final void I() {
        super.I();
        pp ppVar = this.C0;
        if (ppVar == null || this.B0) {
            return;
        }
        ((yy6) ppVar).i(false);
    }

    @Override // rh3
    public final Dialog P() {
        if (this.B0) {
            tz6 tz6Var = new tz6(n());
            this.C0 = tz6Var;
            tz6Var.i(this.D0);
        } else {
            this.C0 = new yy6(n());
        }
        return this.C0;
    }

    @Override // zr4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar != null) {
            if (this.B0) {
                ((tz6) ppVar).j();
            } else {
                ((yy6) ppVar).s();
            }
        }
    }
}
