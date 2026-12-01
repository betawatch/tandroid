// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class wv4 extends View {
    public int a;
    public final /* synthetic */ zv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv4(zv4 zv4Var, Context context) {
        super(context);
        this.b = zv4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        zv4 zv4Var = this.b;
        lr0 lr0Var = zv4Var.e;
        ArrayList arrayList = zv4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (zv4Var.f0 == zv4.m0) {
            i3 = arrayList.size();
        } else {
            List list = zv4Var.g0;
            if (list != null) {
                i3 = (zv4Var.e0 ? arrayList.size() : 0) + list.size() + (zv4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (gl.q.y - gl.M(62.0f)) - (((int) (((int) (size / lr0Var.J)) * zv4Var.P)) * ((int) Math.ceil(i3 / lr0Var.J)))));
    }
}
