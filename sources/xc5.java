// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xc5 extends FrameLayout {
    public final /* synthetic */ z95 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc5(z95 z95Var, Context context) {
        super(context);
        this.a = z95Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        z95 z95Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z95Var.m1.getLayoutParams();
        if (z) {
            int L = hm.L(80.0f);
            marginLayoutParams.leftMargin = L;
            marginLayoutParams.rightMargin = L;
        } else {
            int L2 = hm.L(16.0f);
            marginLayoutParams.leftMargin = L2;
            marginLayoutParams.rightMargin = L2;
        }
        int D = um8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        z95Var.l1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(z95Var.n1, 0, 0, View.MeasureSpec.makeMeasureSpec(hm.L(64.0f), TLObject.FLAG_30), 0);
    }
}
