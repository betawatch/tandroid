// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz b;

    public /* synthetic */ yy(hz hzVar, byte b) {
        this.a = b;
        this.b = hzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hz hzVar = this.b;
        switch (b) {
            case 0:
                hzVar.b.invalidate();
                d22 d22Var = hzVar.d;
                if (d22Var != null) {
                    d22Var.invalidate();
                    break;
                }
                break;
            case 1:
                hzVar.q();
                break;
            case 2:
                hzVar.U = false;
                if (!hzVar.N) {
                    hzVar.q();
                    break;
                }
                break;
            case 3:
                if (!hzVar.N) {
                    if (hzVar.b0 >= 0 && hzVar.T.g > 0) {
                        hzVar.t();
                        break;
                    } else {
                        hzVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = hz.q0;
                ez ezVar = hzVar.b;
                if (hzVar.b0 >= 0 && ezVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) ezVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(ezVar.getWindowToken(), 0, new cz(hzVar, hzVar.c0)) && !hzVar.d0) {
                            yy yyVar = hzVar.e0;
                            bm.r(yyVar);
                            bm.h3(yyVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                break;
        }
    }
}
