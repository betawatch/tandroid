// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws implements lh8, ha9, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ ws(o oVar) {
        this.a = oVar;
    }

    @Override // lh8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        if (!(view instanceof iv)) {
            return false;
        }
        zw zwVar = ((iv) view).n;
        this.a.X(zwVar.a.articles.get(zwVar.b).url);
        return true;
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        o oVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (oVar = this.a).I) != null && m8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
