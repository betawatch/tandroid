// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ylb extends bp5 {
    public final /* synthetic */ gmb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylb(gmb gmbVar, Context context) {
        super(context);
        this.a = gmbVar;
    }

    @Override // bp5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
