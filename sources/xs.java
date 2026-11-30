// default package

import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.a;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ xs(o oVar, byte b) {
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
                float currentProgress = 0.7f - oVar.i0.e0.getCurrentProgress();
                if (currentProgress > 0.0f) {
                    float f = currentProgress < 0.25f ? 0.01f : 0.02f;
                    q56 q56Var = oVar.i0.e0;
                    q56Var.a(true, q56Var.getCurrentProgress() + f);
                    gl.e3(oVar.k0, 100L);
                    break;
                }
                break;
            case 1:
                gl.d3(new xs(oVar, b2));
                break;
            case 2:
                oVar.L.a(true);
                break;
            case 3:
                oVar.L.a(true);
                break;
            case 4:
                gl.d3(new xs(oVar, b2));
                break;
            case 5:
                oVar.a0();
                break;
            case 6:
                a aVar = oVar.h0;
                if (aVar != null) {
                    aVar.setLayerType(0, null);
                    oVar.a0 = (byte) 0;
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
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    S.showAsSheet(new f0d(new us(oVar, (byte) 3)), bg0Var);
                    break;
                }
                break;
            case 9:
                a aVar2 = oVar.h0;
                if (aVar2 != null && oVar.g0 != null) {
                    aVar2.setLayerType(0, null);
                    oVar.a0 = (byte) 0;
                    gl.u1(oVar.M.getCurrentFocus());
                    break;
                }
                break;
            case 10:
                oVar.d0();
                break;
            default:
                try {
                    if (oVar.g0.getParent() != null) {
                        ((WindowManager) oVar.M.getSystemService("window")).removeView(oVar.g0);
                        break;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
        }
    }
}
