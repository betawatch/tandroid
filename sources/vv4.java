// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class vv4 extends View {
    public int a;
    public final /* synthetic */ yv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv4(yv4 yv4Var, Context context) {
        super(context);
        this.b = yv4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        yv4 yv4Var = this.b;
        lr0 lr0Var = yv4Var.e;
        ArrayList arrayList = yv4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (yv4Var.f0 == yv4.m0) {
            i3 = arrayList.size();
        } else {
            List list = yv4Var.g0;
            if (list != null) {
                i3 = (yv4Var.e0 ? arrayList.size() : 0) + list.size() + (yv4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (gl.q.y - gl.M(62.0f)) - (((int) (((int) (size / lr0Var.J)) * yv4Var.P)) * ((int) Math.ceil(i3 / lr0Var.J)))));
    }
}
