// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class yhb extends om5 {
    public final /* synthetic */ gib a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yhb(gib gibVar, Context context) {
        super(context);
        this.a = gibVar;
    }

    @Override // om5, android.view.View
    public final void invalidate() {
        super.invalidate();
        z30 z30Var = this.a.G0;
        if (z30Var != null) {
            z30Var.m();
        }
    }
}
