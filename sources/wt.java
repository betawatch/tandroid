// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt implements ym8, wf9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ wt(o oVar) {
        this.a = oVar;
    }

    @Override // ym8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        if (!(view instanceof fw)) {
            return false;
        }
        wx wxVar = ((fw) view).n;
        this.a.X(wxVar.a.articles.get(wxVar.b).url);
        return true;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).I) != null && o8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
