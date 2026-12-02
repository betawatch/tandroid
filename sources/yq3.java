// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yq3 extends wg0 {
    public dr3 d;

    @Override // wg0
    public final cc9 a() {
        dr3 dr3Var = new dr3(dgc.t0, this.a);
        this.d = dr3Var;
        dr3Var.r = this;
        return dr3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dr3 dr3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = dr3Var.f;
        fr3 fr3Var = new fr3(context, dr3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            fr3Var.a((er3) arrayList.get(i4));
            fr3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((er3) arrayList.get(i4)).e = i3;
            i3 += fr3Var.getMeasuredHeight();
        }
        dr3Var.n = i3;
    }
}
