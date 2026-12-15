// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vi3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public ag9 d;
    public tc9 e;
    public int f;
    public final /* synthetic */ wi3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi3(wi3 wi3Var, Context context) {
        super(context);
        this.h = wi3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        vi3 vi3Var;
        super.setTranslationX(f);
        wi3 wi3Var = this.h;
        vi3[] vi3VarArr = wi3Var.f;
        if (wi3Var.n && (vi3Var = vi3VarArr[0]) == this) {
            wi3Var.e.j(Math.abs(vi3Var.getTranslationX()) / vi3VarArr[0].getMeasuredWidth(), vi3VarArr[1].f);
        }
    }
}
