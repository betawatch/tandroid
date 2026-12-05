// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class va7 extends c02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ eb7 B0;
    public final /* synthetic */ c02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va7(eb7 eb7Var, Context context, int i, hvb hvbVar, c02 c02Var, boolean z) {
        super(i, hvbVar, context, false);
        this.B0 = eb7Var;
        this.z0 = c02Var;
        this.A0 = z;
    }

    @Override // c02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // c02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // c02
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // c02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // c02
    public final boolean j() {
        return this.z0.j();
    }
}
