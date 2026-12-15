// default package

import android.graphics.Color;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zm0 extends xm0 {
    public final /* synthetic */ cyb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(cyb cybVar, cyb cybVar2) {
        super(cybVar);
        this.s = cybVar2;
    }

    @Override // xm0, jm0
    public final int A0() {
        int a = a(this.d);
        cyb cybVar = this.s;
        if (!gyb.g1(cybVar) || Color.alpha(gyb.u0(gyb.qa, cybVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int M() {
        int a = a(this.c);
        cyb cybVar = this.s;
        if (!gyb.g1(cybVar) || Color.alpha(gyb.u0(gyb.qa, cybVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, um0
    public final float W0() {
        return gyb.g1(this.s) ? bm.O(2.25f) : this.n;
    }

    @Override // xm0, jm0
    public final float c1() {
        return bm.O(0.6f);
    }

    @Override // xm0, jm0
    public final int g1() {
        cyb cybVar = this.s;
        if (gyb.g1(cybVar)) {
            return gyb.u0(gyb.sa, cybVar);
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int h1() {
        cyb cybVar = this.s;
        return gyb.g1(cybVar) ? gyb.u0(gyb.ra, cybVar) : a(this.b);
    }

    @Override // xm0, jm0
    public final int j0() {
        cyb cybVar = this.s;
        if (gyb.g1(cybVar)) {
            return gyb.u0(gyb.qa, cybVar);
        }
        return 0;
    }

    @Override // xm0, um0
    public final float r0() {
        return gyb.g1(this.s) ? bm.O(1.0f) : this.r;
    }
}
