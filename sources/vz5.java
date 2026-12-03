// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
