// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y49 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ c59 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y49(c59 c59Var, Activity activity) {
        super(activity);
        this.b = c59Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c59 c59Var = this.b;
        ox7 ox7Var = c59Var.I;
        ox7 ox7Var2 = c59Var.H;
        this.a = true;
        Point point = am.q;
        int i3 = point.x > point.y ? 3 : 5;
        ox7Var2.setItemCount(i3);
        ox7Var.setItemCount(i3);
        ox7Var2.getLayoutParams().height = am.M(54.0f) * i3;
        ox7Var.getLayoutParams().height = am.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        c59Var.O = size;
        if (size != 0) {
            c59Var.c(false);
        }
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
