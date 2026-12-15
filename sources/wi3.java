// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wi3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public eg9 d;
    public xc9 e;
    public int f;
    public final /* synthetic */ xi3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi3(xi3 xi3Var, Context context) {
        super(context);
        this.h = xi3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        wi3 wi3Var;
        super.setTranslationX(f);
        xi3 xi3Var = this.h;
        wi3[] wi3VarArr = xi3Var.f;
        if (xi3Var.n && (wi3Var = wi3VarArr[0]) == this) {
            xi3Var.e.j(Math.abs(wi3Var.getTranslationX()) / wi3VarArr[0].getMeasuredWidth(), wi3VarArr[1].f);
        }
    }
}
