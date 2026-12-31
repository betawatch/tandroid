// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ vv7 c;
    public final /* synthetic */ vv7 d;
    public final /* synthetic */ vv7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(Context context, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        vv7 vv7Var = this.c;
        vv7 vv7Var2 = this.d;
        vv7 vv7Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = pm.q;
                i3 = point.x > point.y ? 3 : 5;
                vv7Var.setItemCount(i3);
                vv7Var2.setItemCount(i3);
                vv7Var3.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                this.b = true;
                Point point2 = pm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                vv7Var.setItemCount(i3);
                vv7Var2.setItemCount(i3);
                vv7Var3.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }
}
