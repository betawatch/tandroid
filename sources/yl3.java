// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yl3 extends vtg {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xx4 b;

    public yl3(zl3 zl3Var, yl3 yl3Var) {
        this.b = zl3Var;
    }

    @Override // vtg
    public final View b(int i) {
        byte b = this.a;
        xx4 xx4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((zl3) xx4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + xx4Var + " does not have a view");
        }
    }

    @Override // vtg
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((zl3) this.b).D0;
            default:
                return false;
        }
    }

    public yl3(xx4 xx4Var) {
        this.b = xx4Var;
    }
}
