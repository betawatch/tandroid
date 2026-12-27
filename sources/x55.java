// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x55 extends View {
    public final /* synthetic */ c65 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x55(c65 c65Var, Context context) {
        super(context);
        this.a = c65Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = c65.U1;
        c65 c65Var = this.a;
        ArrayList arrayList = c65Var.m1;
        cw cwVar = c65Var.q1;
        int measuredHeight = cwVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = an.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + c65Var.C1) - cwVar.getPaddingTop()) - M) - cwVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
