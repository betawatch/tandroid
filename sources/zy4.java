// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zy4 extends View {
    public int a;
    public final /* synthetic */ cz4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy4(cz4 cz4Var, Context context) {
        super(context);
        this.b = cz4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        cz4 cz4Var = this.b;
        r32 r32Var = cz4Var.e;
        ArrayList arrayList = cz4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (cz4Var.i0 == cz4.p0) {
            i3 = arrayList.size();
        } else {
            List list = cz4Var.j0;
            if (list != null) {
                i3 = (cz4Var.h0 ? arrayList.size() : 0) + list.size() + (cz4Var.g0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (nm.q.y - nm.M(62.0f)) - (((int) (((int) (size / r32Var.J)) * cz4Var.S)) * ((int) Math.ceil(i3 / r32Var.J)))));
    }
}
