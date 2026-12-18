// default package

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ zt(o oVar, byte b) {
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
                    kg6 kg6Var = oVar.l0.h0;
                    kg6Var.a(true, kg6Var.getCurrentProgress() + f);
                    cm.g3(oVar.n0, 100L);
                    break;
                }
                break;
            case 1:
                cm.f3(new zt(oVar, b2));
                break;
            case 2:
                oVar.O.a(true);
                break;
            case 3:
                oVar.O.a(true);
                break;
            case 4:
                cm.f3(new zt(oVar, b2));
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
                e S = LaunchActivity.S();
                if (S != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    S.showAsSheet(new uid(new wt(oVar, (byte) 3)), vh0Var);
                    break;
                }
                break;
            case 9:
                a aVar2 = oVar.k0;
                if (aVar2 != null && oVar.j0 != null) {
                    aVar2.setLayerType(0, null);
                    oVar.d0 = (byte) 0;
                    cm.w1(oVar.P.getCurrentFocus());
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
                    pj4.g(e, true);
                    return;
                }
                break;
        }
    }
}
