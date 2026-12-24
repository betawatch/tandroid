// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wj7 extends g22 {
    public final /* synthetic */ g22 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ fk7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj7(fk7 fk7Var, Context context, int i, h8c h8cVar, g22 g22Var, boolean z) {
        super(i, h8cVar, context, false);
        this.E0 = fk7Var;
        this.C0 = g22Var;
        this.D0 = z;
    }

    @Override // g22
    public final boolean b() {
        return this.C0.b();
    }

    @Override // g22
    public final boolean c() {
        return this.C0.c();
    }

    @Override // g22
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // g22
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // g22
    public final boolean j() {
        return this.C0.j();
    }
}
