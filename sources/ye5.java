// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ye5 extends FrameLayout {
    public final /* synthetic */ ac5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(ac5 ac5Var, Context context) {
        super(context);
        this.a = ac5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ac5 ac5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ac5Var.i1.getLayoutParams();
        if (z) {
            int M = ol.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = ol.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = op8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        ac5Var.h1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(ac5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(ol.M(64.0f), TLObject.FLAG_30), 0);
    }
}
