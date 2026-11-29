// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt implements mg8, k99, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ xt(o oVar) {
        this.a = oVar;
    }

    @Override // mg8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // k99
    public final boolean d(int i, View view) {
        if (!(view instanceof iw)) {
            return false;
        }
        zx zxVar = ((iw) view).n;
        this.a.X(zxVar.a.articles.get(zxVar.b).url);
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
