// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz b;

    public /* synthetic */ xy(gz gzVar, byte b) {
        this.a = b;
        this.b = gzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gz gzVar = this.b;
        switch (b) {
            case 0:
                gzVar.b.invalidate();
                k22 k22Var = gzVar.d;
                if (k22Var != null) {
                    k22Var.invalidate();
                    break;
                }
                break;
            case 1:
                gzVar.r();
                break;
            case 2:
                gzVar.U = false;
                if (!gzVar.N) {
                    gzVar.r();
                    break;
                }
                break;
            case 3:
                if (!gzVar.N) {
                    if (gzVar.b0 >= 0 && gzVar.T.g > 0) {
                        gzVar.u();
                        break;
                    } else {
                        gzVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = gz.q0;
                dz dzVar = gzVar.b;
                if (gzVar.b0 >= 0 && dzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) dzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(dzVar.getWindowToken(), 0, new bz(gzVar, gzVar.c0)) && !gzVar.d0) {
                            xy xyVar = gzVar.e0;
                            am.r(xyVar);
                            am.g3(xyVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                break;
        }
    }
}
