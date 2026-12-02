// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs implements qi8, kb9, k8 {
    public final /* synthetic */ o a;

    public /* synthetic */ vs(o oVar) {
        this.a = oVar;
    }

    @Override // qi8
    public final void a(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        if (!(view instanceof hv)) {
            return false;
        }
        yw ywVar = ((hv) view).n;
        this.a.X(ywVar.a.articles.get(ywVar.b).url);
        return true;
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        o oVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (oVar = this.a).I) != null && m8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
