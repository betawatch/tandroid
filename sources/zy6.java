// default package

import android.app.Dialog;
import android.content.res.Configuration;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class zy6 extends sh3 {
    public boolean B0 = false;
    public qp C0;
    public a07 D0;

    public zy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // sh3, as4
    public final void I() {
        super.I();
        qp qpVar = this.C0;
        if (qpVar == null || this.B0) {
            return;
        }
        ((yy6) qpVar).i(false);
    }

    @Override // sh3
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

    @Override // as4, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        qp qpVar = this.C0;
        if (qpVar != null) {
            if (this.B0) {
                ((tz6) qpVar).j();
            } else {
                ((yy6) qpVar).s();
            }
        }
    }
}
