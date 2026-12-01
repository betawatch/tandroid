// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x79 extends tb9 {
    public final /* synthetic */ f89 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x79(f89 f89Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.f3 = f89Var;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        f89 f89Var = this.f3;
        v67 v67Var = f89Var.K;
        if (v67Var != null) {
            v67Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        f89Var.f();
    }
}
