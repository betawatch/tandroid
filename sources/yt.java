// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt implements ot8, rm9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ yt(o oVar) {
        this.a = oVar;
    }

    @Override // ot8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.N0;
        fArr[1] = oVar.y0[0].b.getMeasuredHeight();
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        if (!(view instanceof hw)) {
            return false;
        }
        yx yxVar = ((hw) view).n;
        this.a.X(yxVar.a.articles.get(yxVar.b).url);
        return true;
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).L) != null && o8Var.isShowing()) {
            oVar.L.d(true);
        }
    }
}
