// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
