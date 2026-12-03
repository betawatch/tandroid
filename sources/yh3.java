// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public lc9 d;
    public r1a e;
    public int f;
    public final /* synthetic */ zh3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh3(zh3 zh3Var, Context context) {
        super(context);
        this.h = zh3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        yh3 yh3Var;
        super.setTranslationX(f);
        zh3 zh3Var = this.h;
        yh3[] yh3VarArr = zh3Var.f;
        if (zh3Var.n && (yh3Var = yh3VarArr[0]) == this) {
            zh3Var.e.i(Math.abs(yh3Var.getTranslationX()) / yh3VarArr[0].getMeasuredWidth(), yh3VarArr[1].f);
        }
    }
}
