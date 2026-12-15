// default package

import android.graphics.Color;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zm0 extends xm0 {
    public final /* synthetic */ ayb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(ayb aybVar, ayb aybVar2) {
        super(aybVar);
        this.s = aybVar2;
    }

    @Override // xm0, jm0
    public final int A0() {
        int a = a(this.d);
        ayb aybVar = this.s;
        if (!eyb.g1(aybVar) || Color.alpha(eyb.u0(eyb.qa, aybVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int M() {
        int a = a(this.c);
        ayb aybVar = this.s;
        if (!eyb.g1(aybVar) || Color.alpha(eyb.u0(eyb.qa, aybVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, um0
    public final float W0() {
        return eyb.g1(this.s) ? bm.O(2.25f) : this.n;
    }

    @Override // xm0, jm0
    public final float c1() {
        return bm.O(0.6f);
    }

    @Override // xm0, jm0
    public final int g1() {
        ayb aybVar = this.s;
        if (eyb.g1(aybVar)) {
            return eyb.u0(eyb.sa, aybVar);
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int h1() {
        ayb aybVar = this.s;
        return eyb.g1(aybVar) ? eyb.u0(eyb.ra, aybVar) : a(this.b);
    }

    @Override // xm0, jm0
    public final int j0() {
        ayb aybVar = this.s;
        if (eyb.g1(aybVar)) {
            return eyb.u0(eyb.qa, aybVar);
        }
        return 0;
    }

    @Override // xm0, um0
    public final float r0() {
        return eyb.g1(this.s) ? bm.O(1.0f) : this.r;
    }
}
