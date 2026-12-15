// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt implements sm8, qf9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ wt(o oVar) {
        this.a = oVar;
    }

    @Override // sm8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override // qf9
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
