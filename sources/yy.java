// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz b;

    public /* synthetic */ yy(iz izVar, byte b) {
        this.a = b;
        this.b = izVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz izVar = this.b;
        switch (b) {
            case 0:
                izVar.b.invalidate();
                o22 o22Var = izVar.d;
                if (o22Var != null) {
                    o22Var.invalidate();
                    break;
                }
                break;
            case 1:
                izVar.q();
                break;
            case 2:
                izVar.U = false;
                if (!izVar.N) {
                    izVar.q();
                    break;
                }
                break;
            case 3:
                if (!izVar.N) {
                    if (izVar.b0 >= 0 && izVar.T.g > 0) {
                        izVar.u();
                        break;
                    } else {
                        izVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = iz.q0;
                fz fzVar = izVar.b;
                if (izVar.b0 >= 0 && fzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) fzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(fzVar.getWindowToken(), 0, new dz(izVar, izVar.c0)) && !izVar.d0) {
                            yy yyVar = izVar.e0;
                            bm.r(yyVar);
                            bm.g3(yyVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                break;
        }
    }
}
