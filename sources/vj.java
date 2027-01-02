// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vj extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ gt7 c;
    public final /* synthetic */ gt7 d;
    public final /* synthetic */ gt7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(Context context, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = gt7Var;
        this.d = gt7Var2;
        this.e = gt7Var3;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        gt7 gt7Var = this.c;
        gt7 gt7Var2 = this.d;
        gt7 gt7Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = pm.q;
                i3 = point.x > point.y ? 3 : 5;
                gt7Var.setItemCount(i3);
                gt7Var2.setItemCount(i3);
                gt7Var3.setItemCount(i3);
                gt7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                this.b = true;
                Point point2 = pm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                gt7Var.setItemCount(i3);
                gt7Var2.setItemCount(i3);
                gt7Var3.setItemCount(i3);
                gt7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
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
