// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu implements wu8, eo9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ wu(o oVar) {
        this.a = oVar;
    }

    @Override // wu8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.N0;
        fArr[1] = oVar.y0[0].b.getMeasuredHeight();
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        if (!(view instanceof fx)) {
            return false;
        }
        xy xyVar = ((fx) view).n;
        this.a.X(xyVar.a.articles.get(xyVar.b).url);
        return true;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).L) != null && o8Var.isShowing()) {
            oVar.L.d(true);
        }
    }
}
