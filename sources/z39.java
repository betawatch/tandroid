// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z39 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ c49 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z39(c49 c49Var, Activity activity) {
        super(activity);
        this.b = c49Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c49 c49Var = this.b;
        ww7 ww7Var = c49Var.I;
        ww7 ww7Var2 = c49Var.H;
        this.a = true;
        Point point = ul.q;
        int i3 = point.x > point.y ? 3 : 5;
        ww7Var2.setItemCount(i3);
        ww7Var.setItemCount(i3);
        ww7Var2.getLayoutParams().height = ul.M(54.0f) * i3;
        ww7Var.getLayoutParams().height = ul.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        c49Var.O = size;
        if (size != 0) {
            c49Var.c(false);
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
