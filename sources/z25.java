// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class z25 extends View {
    public int a;
    public final /* synthetic */ c35 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z25(c35 c35Var, Context context) {
        super(context);
        this.b = c35Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        c35 c35Var = this.b;
        p52 p52Var = c35Var.e;
        ArrayList arrayList = c35Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (c35Var.i0 == c35.p0) {
            i3 = arrayList.size();
        } else {
            List list = c35Var.j0;
            if (list != null) {
                i3 = (c35Var.h0 ? arrayList.size() : 0) + list.size() + (c35Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (an.q.y - an.M(62.0f)) - (((int) (((int) (size / p52Var.J)) * c35Var.S)) * ((int) Math.ceil(i3 / p52Var.J)))));
    }
}
