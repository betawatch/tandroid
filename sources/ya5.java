// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ya5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ou7 b;
    public final /* synthetic */ ua5 c;
    public final /* synthetic */ va5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya5(LaunchActivity launchActivity, ou7 ou7Var, ua5 ua5Var, va5 va5Var) {
        super(launchActivity);
        this.b = ou7Var;
        this.c = ua5Var;
        this.d = va5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        ou7 ou7Var = this.b;
        ou7Var.setItemCount(5);
        ua5 ua5Var = this.c;
        ua5Var.setItemCount(5);
        va5 va5Var = this.d;
        va5Var.setItemCount(5);
        ou7Var.getLayoutParams().height = gl.M(54.0f) * 5;
        ua5Var.getLayoutParams().height = gl.M(54.0f) * 5;
        va5Var.getLayoutParams().height = gl.M(54.0f) * 5;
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
