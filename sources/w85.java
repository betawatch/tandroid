// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w85 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ cs7 b;
    public final /* synthetic */ s85 c;
    public final /* synthetic */ t85 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w85(LaunchActivity launchActivity, cs7 cs7Var, s85 s85Var, t85 t85Var) {
        super(launchActivity);
        this.b = cs7Var;
        this.c = s85Var;
        this.d = t85Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        cs7 cs7Var = this.b;
        cs7Var.setItemCount(5);
        s85 s85Var = this.c;
        s85Var.setItemCount(5);
        t85 t85Var = this.d;
        t85Var.setItemCount(5);
        cs7Var.getLayoutParams().height = gl.M(54.0f) * 5;
        s85Var.getLayoutParams().height = gl.M(54.0f) * 5;
        t85Var.getLayoutParams().height = gl.M(54.0f) * 5;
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
