// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yw5 extends l99 {
    public final /* synthetic */ cx5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw5(cx5 cx5Var, Context context) {
        super(context, null);
        this.f3 = cx5Var;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.t1) {
            return;
        }
        super.requestLayout();
    }
}
