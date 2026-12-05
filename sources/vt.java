// default package

import org.telegram.ui.o;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vt(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        float f = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((o) obj).i0.N.c(true, f);
                break;
            case 1:
                k21 k21Var = (k21) obj;
                if (k21Var.a.getTranslationX() == f) {
                    k21Var.E.b();
                    break;
                }
                break;
            case 2:
                ((HttpGetFileTask) obj).lambda$doInBackground$0(f);
                break;
            case 3:
                tu8 tu8Var = (tu8) obj;
                yrc yrcVar = tu8Var.c;
                int i = yrcVar.x;
                if (f > 0.0f) {
                    if (i < 2) {
                        yrcVar.c(i + 1, true);
                    }
                } else if (i > 0) {
                    yrcVar.c(i - 1, true);
                }
                tu8Var.b = false;
                break;
            case 4:
                wx9 wx9Var = ((lx9) obj).a;
                if (wx9Var.t0 != f) {
                    wx9Var.t0 = f;
                    wx9Var.r();
                    wx9Var.f.requestLayout();
                    break;
                }
                break;
            default:
                jy9 jy9Var = (jy9) obj;
                jy9Var.i = f;
                t84 t84Var = jy9Var.f;
                if (t84Var != null) {
                    t84Var.R(f);
                    break;
                }
                break;
        }
    }
}
