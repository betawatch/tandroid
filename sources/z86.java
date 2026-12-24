// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z86 extends uo9 {
    public final /* synthetic */ d96 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z86(d96 d96Var, Context context) {
        super(context, null);
        this.i3 = d96Var;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
