// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu implements wt8, fn9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ wu(o oVar) {
        this.a = oVar;
    }

    @Override // wt8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.N0;
        fArr[1] = oVar.y0[0].b.getMeasuredHeight();
    }

    @Override // fn9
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
