// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ pw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zi(Context context, pw7 pw7Var, byte b) {
        super(context);
        this.a = b;
        this.c = pw7Var;
        this.b = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        pw7 pw7Var = this.c;
        switch (b) {
            case 0:
                yi yiVar = (yi) pw7Var;
                this.b = true;
                Point point = pl.q;
                i3 = point.x > point.y ? 3 : 5;
                yiVar.setItemCount(i3);
                yiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                ej ejVar = (ej) pw7Var;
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
