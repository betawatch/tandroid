// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ fv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi(Context context, fv7 fv7Var, byte b) {
        super(context);
        this.a = b;
        this.c = fv7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        fv7 fv7Var = this.c;
        switch (b) {
            case 0:
                yi yiVar = (yi) fv7Var;
                this.b = true;
                Point point = pl.q;
                i3 = point.x > point.y ? 3 : 5;
                yiVar.setItemCount(i3);
                yiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                ej ejVar = (ej) fv7Var;
                this.b = true;
                Point point2 = pl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ejVar.setItemCount(i3);
                ejVar.getLayoutParams().height = pl.M(42.0f) * i3;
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
