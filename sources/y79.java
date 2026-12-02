// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class y79 extends ub9 {
    public final /* synthetic */ g89 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y79(g89 g89Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.f3 = g89Var;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        g89 g89Var = this.f3;
        u67 u67Var = g89Var.K;
        if (u67Var != null) {
            u67Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        g89Var.f();
    }
}
