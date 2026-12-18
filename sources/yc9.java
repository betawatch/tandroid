// default package

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yc9 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ bd9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc9(bd9 bd9Var, Activity activity) {
        super(activity);
        this.b = bd9Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bd9 bd9Var = this.b;
        s48 s48Var = bd9Var.L;
        s48 s48Var2 = bd9Var.K;
        this.a = true;
        Point point = cm.q;
        int i3 = point.x > point.y ? 3 : 5;
        s48Var2.setItemCount(i3);
        s48Var.setItemCount(i3);
        s48Var2.getLayoutParams().height = cm.M(54.0f) * i3;
        s48Var.getLayoutParams().height = cm.M(54.0f) * i3;
        this.a = false;
        int size = View.MeasureSpec.getSize(i);
        bd9Var.R = size;
        if (size != 0) {
            bd9Var.c(false);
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
