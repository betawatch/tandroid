// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x26 extends bi9 {
    public final /* synthetic */ b36 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x26(b36 b36Var, Context context) {
        super(context, null);
        this.f3 = b36Var;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
