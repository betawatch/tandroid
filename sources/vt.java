// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt implements sl8, oe9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ vt(o oVar) {
        this.a = oVar;
    }

    @Override // sl8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        if (!(view instanceof ew)) {
            return false;
        }
        vx vxVar = ((ew) view).n;
        this.a.X(vxVar.a.articles.get(vxVar.b).url);
        return true;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).I) != null && o8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
