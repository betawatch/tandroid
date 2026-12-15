// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xx4 extends View {
    public int a;
    public final /* synthetic */ ay4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx4(ay4 ay4Var, Context context) {
        super(context);
        this.b = ay4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        ay4 ay4Var = this.b;
        js0 js0Var = ay4Var.e;
        ArrayList arrayList = ay4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (ay4Var.f0 == ay4.m0) {
            i3 = arrayList.size();
        } else {
            List list = ay4Var.g0;
            if (list != null) {
                i3 = (ay4Var.e0 ? arrayList.size() : 0) + list.size() + (ay4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * ay4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
    }
}
