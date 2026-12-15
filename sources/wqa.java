// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wqa extends lsa {
    public final /* synthetic */ rsa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqa(rsa rsaVar, Context context) {
        super(rsaVar, context);
        this.h = rsaVar;
    }

    @Override // jg9
    public final void f() {
        super.f();
        rsa rsaVar = this.h;
        lra R = rsaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        rsaVar.L.f();
    }
}
