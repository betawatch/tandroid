// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt implements cm8, xe9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ vt(o oVar) {
        this.a = oVar;
    }

    @Override // cm8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        if (!(view instanceof fw)) {
            return false;
        }
        wx wxVar = ((fw) view).n;
        this.a.X(wxVar.a.articles.get(wxVar.b).url);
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
