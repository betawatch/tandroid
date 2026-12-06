// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wi extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ww7 b;
    public final /* synthetic */ ww7 c;
    public final /* synthetic */ ww7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(Context context, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        super(context);
        this.b = ww7Var;
        this.c = ww7Var2;
        this.d = ww7Var3;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        Point point = ul.q;
        int i3 = point.x > point.y ? 3 : 5;
        ww7 ww7Var = this.b;
        ww7Var.setItemCount(i3);
        ww7 ww7Var2 = this.c;
        ww7Var2.setItemCount(i3);
        ww7 ww7Var3 = this.d;
        ww7Var3.setItemCount(i3);
        ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
        ww7Var2.getLayoutParams().height = ul.M(42.0f) * i3;
        ww7Var3.getLayoutParams().height = ul.M(42.0f) * i3;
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
