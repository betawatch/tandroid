// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w86 extends un9 {
    public final /* synthetic */ a96 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w86(a96 a96Var, Context context) {
        super(context, null);
        this.i3 = a96Var;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
