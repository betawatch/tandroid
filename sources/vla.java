// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class vla extends uo9 implements aqb {
    public final /* synthetic */ mma i3;
    public final /* synthetic */ mma j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vla(mma mmaVar, Context context, cb3 cb3Var) {
        super(context, cb3Var);
        this.j3 = mmaVar;
        this.i3 = mmaVar;
    }

    @Override // aqb
    public final void b(int[] iArr) {
        iArr[0] = cn.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
