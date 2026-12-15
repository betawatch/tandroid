// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vc7 extends i02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ ed7 B0;
    public final /* synthetic */ i02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc7(ed7 ed7Var, Context context, int i, cyb cybVar, i02 i02Var, boolean z) {
        super(i, cybVar, context, false);
        this.B0 = ed7Var;
        this.z0 = i02Var;
        this.A0 = z;
    }

    @Override // i02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // i02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // i02
    public final boolean f() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // i02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // i02
    public final boolean j() {
        return this.z0.j();
    }
}
