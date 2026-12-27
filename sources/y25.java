// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class y25 extends View {
    public int a;
    public final /* synthetic */ b35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y25(b35 b35Var, Context context) {
        super(context);
        this.b = b35Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        b35 b35Var = this.b;
        o52 o52Var = b35Var.e;
        ArrayList arrayList = b35Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (b35Var.i0 == b35.p0) {
            i3 = arrayList.size();
        } else {
            List list = b35Var.j0;
            if (list != null) {
                i3 = (b35Var.h0 ? arrayList.size() : 0) + list.size() + (b35Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (an.q.y - an.M(62.0f)) - (((int) (((int) (size / o52Var.J)) * b35Var.S)) * ((int) Math.ceil(i3 / o52Var.J)))));
    }
}
