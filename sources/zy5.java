// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class zy5 extends ub9 {
    public final /* synthetic */ dz5 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy5(dz5 dz5Var, Context context) {
        super(context, null);
        this.f3 = dz5Var;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
