// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs implements pi8, jb9, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ vs(o oVar) {
        this.a = oVar;
    }

    @Override // pi8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        if (!(view instanceof hv)) {
            return false;
        }
        yw ywVar = ((hv) view).n;
        this.a.X(ywVar.a.articles.get(ywVar.b).url);
        return true;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        o oVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (oVar = this.a).I) != null && m8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
