// default package

import android.graphics.Color;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zm0 extends xm0 {
    public final /* synthetic */ ewb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(ewb ewbVar, ewb ewbVar2) {
        super(ewbVar);
        this.s = ewbVar2;
    }

    @Override // xm0, um0
    public final float B0() {
        return jwb.i1(this.s) ? am.O(1.0f) : this.r;
    }

    @Override // xm0, jm0
    public final int F0() {
        int a = a(this.d);
        ewb ewbVar = this.s;
        if (!jwb.i1(ewbVar) || Color.alpha(jwb.w0(jwb.wa, ewbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int F1() {
        ewb ewbVar = this.s;
        return jwb.i1(ewbVar) ? jwb.w0(jwb.xa, ewbVar) : a(this.b);
    }

    @Override // xm0, jm0
    public final int U() {
        int a = a(this.c);
        ewb ewbVar = this.s;
        if (!jwb.i1(ewbVar) || Color.alpha(jwb.w0(jwb.wa, ewbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, um0
    public final float i1() {
        return jwb.i1(this.s) ? am.O(2.25f) : this.n;
    }

    @Override // xm0, jm0
    public final float r1() {
        return am.O(0.6f);
    }

    @Override // xm0, jm0
    public final int s1() {
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar)) {
            return jwb.w0(jwb.ya, ewbVar);
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int t0() {
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar)) {
            return jwb.w0(jwb.wa, ewbVar);
        }
        return 0;
    }
}
