// default package

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 10;
        o oVar = this.b;
        switch (b) {
            case 0:
                float currentProgress = 0.7f - oVar.l0.h0.getCurrentProgress();
                if (currentProgress > 0.0f) {
                    float f = currentProgress < 0.25f ? 0.01f : 0.02f;
                    mh6 mh6Var = oVar.l0.h0;
                    mh6Var.a(true, mh6Var.getCurrentProgress() + f);
                    an.i3(oVar.n0, 100L);
                    break;
                }
                break;
            case 1:
                an.h3(new xu(oVar, b2));
                break;
            case 2:
                oVar.O.a(true);
                break;
            case 3:
                oVar.O.a(true);
                break;
            case 4:
                an.h3(new xu(oVar, b2));
                break;
            case 5:
                oVar.a0();
                break;
            case 6:
                a aVar = oVar.k0;
                if (aVar != null) {
                    aVar.setLayerType(0, null);
                    oVar.d0 = (byte) 0;
                    oVar.K();
                    break;
                }
                break;
            case 7:
                oVar.f0();
                break;
            case 8:
                e T = LaunchActivity.T();
                if (T != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    T.showAsSheet(new q4f(new uu(oVar, (byte) 3)), ti0Var);
                    break;
                }
                break;
            case 9:
                a aVar2 = oVar.k0;
                if (aVar2 != null && oVar.j0 != null) {
                    aVar2.setLayerType(0, null);
                    oVar.d0 = (byte) 0;
                    an.x1(oVar.P.getCurrentFocus());
                    break;
                }
                break;
            case 10:
                oVar.d0();
                break;
            default:
                try {
                    if (oVar.j0.getParent() != null) {
                        ((WindowManager) oVar.P.getSystemService("window")).removeView(oVar.j0);
                        break;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
                break;
        }
    }
}
