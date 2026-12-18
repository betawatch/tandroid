// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zo8 extends FrameLayout {
    public so8 a;
    public FrameLayout b;
    public a c;
    public bn9 d;
    public int e;
    public final /* synthetic */ ap8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo8(ap8 ap8Var, Context context) {
        super(context);
        this.f = ap8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        zo8 zo8Var;
        super.setTranslationX(f);
        ap8 ap8Var = this.f;
        zo8[] zo8VarArr = ap8Var.n;
        if (ap8Var.s && (zo8Var = zo8VarArr[0]) == this) {
            ap8Var.h.j(Math.abs(zo8Var.getTranslationX()) / zo8VarArr[0].getMeasuredWidth(), zo8VarArr[1].e);
        }
    }
}
