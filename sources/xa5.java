// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xa5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ pu7 b;
    public final /* synthetic */ ta5 c;
    public final /* synthetic */ ua5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa5(LaunchActivity launchActivity, pu7 pu7Var, ta5 ta5Var, ua5 ua5Var) {
        super(launchActivity);
        this.b = pu7Var;
        this.c = ta5Var;
        this.d = ua5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        pu7 pu7Var = this.b;
        pu7Var.setItemCount(5);
        ta5 ta5Var = this.c;
        ta5Var.setItemCount(5);
        ua5 ua5Var = this.d;
        ua5Var.setItemCount(5);
        pu7Var.getLayoutParams().height = gl.M(54.0f) * 5;
        ta5Var.getLayoutParams().height = gl.M(54.0f) * 5;
        ua5Var.getLayoutParams().height = gl.M(54.0f) * 5;
        this.a = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
