// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x45 extends View {
    public final /* synthetic */ c55 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x45(c55 c55Var, Context context) {
        super(context);
        this.a = c55Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = c55.Q1;
        c55 c55Var = this.a;
        ArrayList arrayList = c55Var.m1;
        ev evVar = c55Var.t1;
        int measuredHeight = evVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = cm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + c55Var.F1) - evVar.getPaddingTop()) - M) - evVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
