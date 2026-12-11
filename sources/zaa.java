// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zaa extends ye9 implements seb {
    public final /* synthetic */ qba g3;
    public final /* synthetic */ qba h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaa(qba qbaVar, Context context, e83 e83Var) {
        super(context, e83Var);
        this.h3 = qbaVar;
        this.g3 = qbaVar;
    }

    @Override // seb
    public final void b(int[] iArr) {
        iArr[0] = am.M(this.g3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.h3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
