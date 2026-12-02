// default package

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yi extends LinearLayout {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ fv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yi(Context context, fv7 fv7Var, byte b) {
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
                xi xiVar = (xi) fv7Var;
                this.b = true;
                Point point = ol.q;
                i3 = point.x > point.y ? 3 : 5;
                xiVar.setItemCount(i3);
                xiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                dj djVar = (dj) fv7Var;
                this.b = true;
                Point point2 = ol.q;
                i3 = point2.x > point2.y ? 3 : 5;
                djVar.setItemCount(i3);
                djVar.getLayoutParams().height = ol.M(42.0f) * i3;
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
