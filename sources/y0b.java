// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y0b extends x0b {
    public final /* synthetic */ z0b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0b(z0b z0bVar, Context context, int i) {
        super(z0bVar.d, context, i, false);
        this.K = z0bVar;
    }

    @Override // x0b, zn9
    public final void f() {
        super.f();
        z0b z0bVar = this.K;
        a1b a1bVar = z0bVar.d;
        int i = z0bVar.a;
        int[] iArr = a1b.i2;
        wza Q = a1bVar.Q(i);
        if (Q != null) {
            uya uyaVar = Q.r;
            nob nobVar = this.s;
            uyaVar.e(nobVar != null && (nobVar.k() || (a1bVar.f0() && this.s.g() > 0)), true);
        }
    }
}
