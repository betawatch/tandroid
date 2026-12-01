// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xg3 extends bte {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gr4 b;

    public xg3(yg3 yg3Var, xg3 xg3Var) {
        this.b = yg3Var;
    }

    @Override // bte
    public final View b(int i) {
        byte b = this.a;
        gr4 gr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((yg3) gr4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + gr4Var + " does not have a view");
        }
    }

    @Override // bte
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((yg3) this.b).A0;
            default:
                return false;
        }
    }

    public xg3(gr4 gr4Var) {
        this.b = gr4Var;
    }
}
