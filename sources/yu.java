// default package

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu implements av8, ko9, m8 {
    public final /* synthetic */ o a;

    public /* synthetic */ yu(o oVar) {
        this.a = oVar;
    }

    @Override // av8
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.N0;
        fArr[1] = oVar.y0[0].b.getMeasuredHeight();
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        if (!(view instanceof hx)) {
            return false;
        }
        zy zyVar = ((hx) view).n;
        this.a.X(zyVar.a.articles.get(zyVar.b).url);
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
