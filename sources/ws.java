// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws implements dg8, b99, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ ws(o oVar) {
        this.a = oVar;
    }

    @Override // dg8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // b99
    public final boolean e(int i, View view) {
        if (!(view instanceof iv)) {
            return false;
        }
        zw zwVar = ((iv) view).n;
        this.a.X(zwVar.a.articles.get(zwVar.b).url);
        return true;
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        o oVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (oVar = this.a).I) != null && m8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
