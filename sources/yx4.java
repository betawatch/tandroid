// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class yx4 extends View {
    public int a;
    public final /* synthetic */ by4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx4(by4 by4Var, Context context) {
        super(context);
        this.b = by4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        by4 by4Var = this.b;
        js0 js0Var = by4Var.e;
        ArrayList arrayList = by4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (by4Var.f0 == by4.m0) {
            i3 = arrayList.size();
        } else {
            List list = by4Var.g0;
            if (list != null) {
                i3 = (by4Var.e0 ? arrayList.size() : 0) + list.size() + (by4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * by4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
    }
}
