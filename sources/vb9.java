// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vb9 extends kf9 {
    public final /* synthetic */ dc9 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb9(dc9 dc9Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.i3 = dc9Var;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        dc9 dc9Var = this.i3;
        t97 t97Var = dc9Var.N;
        if (t97Var != null) {
            t97Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        dc9Var.f();
    }
}
