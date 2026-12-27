// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y55 extends View {
    public final /* synthetic */ d65 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y55(d65 d65Var, Context context) {
        super(context);
        this.a = d65Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = d65.U1;
        d65 d65Var = this.a;
        ArrayList arrayList = d65Var.m1;
        cw cwVar = d65Var.q1;
        int measuredHeight = cwVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = an.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + d65Var.C1) - cwVar.getPaddingTop()) - M) - cwVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
