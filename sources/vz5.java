// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vz5 extends mc9 {
    public final /* synthetic */ zz5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz5(zz5 zz5Var, Context context) {
        super(context, null);
        this.f3 = zz5Var;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
