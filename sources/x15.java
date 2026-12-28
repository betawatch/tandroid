// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x15 extends View {
    public final /* synthetic */ b25 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x15(b25 b25Var, Context context) {
        super(context);
        this.a = b25Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        int i3 = b25.U1;
        b25 b25Var = this.a;
        ArrayList arrayList = b25Var.m1;
        ov ovVar = b25Var.q1;
        int measuredHeight = ovVar.getMeasuredHeight();
        int i4 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = nm.M(44.0f) * (arrayList.size() + 1);
            }
            i4 = Math.max(0, (((measuredHeight + b25Var.C1) - ovVar.getPaddingTop()) - M) - ovVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i4);
    }
}
