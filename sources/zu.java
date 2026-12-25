// default package

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ zu(o oVar, byte b) {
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
                    rh6 rh6Var = oVar.l0.h0;
                    rh6Var.a(true, rh6Var.getCurrentProgress() + f);
                    cn.h3(oVar.n0, 100L);
                    break;
                }
                break;
            case 1:
                cn.g3(new zu(oVar, b2));
                break;
            case 2:
                oVar.O.a(true);
                break;
            case 3:
                oVar.O.a(true);
                break;
            case 4:
                cn.g3(new zu(oVar, b2));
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
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    T.showAsSheet(new akd(new wu(oVar, (byte) 3)), wi0Var);
                    break;
                }
                break;
            case 9:
                a aVar2 = oVar.k0;
                if (aVar2 != null && oVar.j0 != null) {
                    aVar2.setLayerType(0, null);
                    oVar.d0 = (byte) 0;
                    cn.x1(oVar.P.getCurrentFocus());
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
                    rk4.g(e, true);
                    return;
                }
                break;
        }
    }
}
