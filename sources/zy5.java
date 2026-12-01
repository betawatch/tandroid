// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
