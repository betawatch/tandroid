// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yqa extends nsa {
    public final /* synthetic */ tsa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqa(tsa tsaVar, Context context) {
        super(tsaVar, context);
        this.h = tsaVar;
    }

    @Override // lg9
    public final void f() {
        super.f();
        tsa tsaVar = this.h;
        nra R = tsaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        tsaVar.L.f();
    }
}
