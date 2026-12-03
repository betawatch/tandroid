// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public mc9 d;
    public s1a e;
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
