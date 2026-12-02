// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy b;

    public /* synthetic */ zx(jy jyVar, byte b) {
        this.a = b;
        this.b = jyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy jyVar = this.b;
        switch (b) {
            case 0:
                jyVar.b.invalidate();
                s12 s12Var = jyVar.d;
                if (s12Var != null) {
                    s12Var.invalidate();
                    break;
                }
                break;
            case 1:
                jyVar.q();
                break;
            case 2:
                jyVar.U = false;
                if (!jyVar.N) {
                    jyVar.q();
                    break;
                }
                break;
            case 3:
                if (!jyVar.N) {
                    if (jyVar.b0 >= 0 && jyVar.T.g > 0) {
                        jyVar.t();
                        break;
                    } else {
                        jyVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = jy.q0;
                gy gyVar = jyVar.b;
                if (jyVar.b0 >= 0 && gyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) gyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(gyVar.getWindowToken(), 0, new ey(jyVar, jyVar.c0)) && !jyVar.d0) {
                            zx zxVar = jyVar.e0;
                            gl.r(zxVar);
                            gl.e3(zxVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                break;
        }
    }
}
