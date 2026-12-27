// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wj9 extends pn9 {
    public final /* synthetic */ ek9 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj9(ek9 ek9Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.i3 = ek9Var;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ek9 ek9Var = this.i3;
        dg7 dg7Var = ek9Var.N;
        if (dg7Var != null) {
            dg7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        ek9Var.f();
    }
}
