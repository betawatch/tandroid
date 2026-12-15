// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class vx4 extends View {
    public int a;
    public final /* synthetic */ yx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx4(yx4 yx4Var, Context context) {
        super(context);
        this.b = yx4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        yx4 yx4Var = this.b;
        js0 js0Var = yx4Var.e;
        ArrayList arrayList = yx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (yx4Var.f0 == yx4.m0) {
            i3 = arrayList.size();
        } else {
            List list = yx4Var.g0;
            if (list != null) {
                i3 = (yx4Var.e0 ? arrayList.size() : 0) + list.size() + (yx4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * yx4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
    }
}
