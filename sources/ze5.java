// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ze5 extends FrameLayout {
    public final /* synthetic */ bc5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze5(bc5 bc5Var, Context context) {
        super(context);
        this.a = bc5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        bc5 bc5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bc5Var.i1.getLayoutParams();
        if (z) {
            int M = pl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = pl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = op8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        bc5Var.h1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(bc5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(pl.M(64.0f), TLObject.FLAG_30), 0);
    }
}
