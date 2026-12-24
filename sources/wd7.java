// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wd7 extends b02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ fe7 B0;
    public final /* synthetic */ b02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd7(fe7 fe7Var, Context context, int i, k0c k0cVar, b02 b02Var, boolean z) {
        super(i, k0cVar, context, false);
        this.B0 = fe7Var;
        this.z0 = b02Var;
        this.A0 = z;
    }

    @Override // b02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // b02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // b02
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // b02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // b02
    public final boolean j() {
        return this.z0.j();
    }
}
