// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yi7 extends y12 {
    public final /* synthetic */ y12 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ hj7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi7(hj7 hj7Var, Context context, int i, bqd bqdVar, y12 y12Var, boolean z) {
        super(i, bqdVar, context, false);
        this.E0 = hj7Var;
        this.C0 = y12Var;
        this.D0 = z;
    }

    @Override // y12
    public final boolean b() {
        return this.C0.b();
    }

    @Override // y12
    public final boolean c() {
        return this.C0.c();
    }

    @Override // y12
    public final boolean f() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // y12
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // y12
    public final boolean j() {
        return this.C0.j();
    }
}
