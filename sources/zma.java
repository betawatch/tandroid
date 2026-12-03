// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zma extends noa {
    public final /* synthetic */ toa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zma(toa toaVar, Context context) {
        super(toaVar, context);
        this.h = toaVar;
    }

    @Override // rc9
    public final void f() {
        super.f();
        toa toaVar = this.h;
        nna P = toaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        toaVar.L.f();
    }
}
