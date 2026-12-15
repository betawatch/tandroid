// default package

import android.graphics.Color;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zm0 extends xm0 {
    public final /* synthetic */ yxb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(yxb yxbVar, yxb yxbVar2) {
        super(yxbVar);
        this.s = yxbVar2;
    }

    @Override // xm0, jm0
    public final int A0() {
        int a = a(this.d);
        yxb yxbVar = this.s;
        if (!cyb.g1(yxbVar) || Color.alpha(cyb.u0(cyb.qa, yxbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int M() {
        int a = a(this.c);
        yxb yxbVar = this.s;
        if (!cyb.g1(yxbVar) || Color.alpha(cyb.u0(cyb.qa, yxbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, um0
    public final float W0() {
        return cyb.g1(this.s) ? bm.O(2.25f) : this.n;
    }

    @Override // xm0, jm0
    public final float c1() {
        return bm.O(0.6f);
    }

    @Override // xm0, jm0
    public final int g1() {
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar)) {
            return cyb.u0(cyb.sa, yxbVar);
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int h1() {
        yxb yxbVar = this.s;
        return cyb.g1(yxbVar) ? cyb.u0(cyb.ra, yxbVar) : a(this.b);
    }

    @Override // xm0, jm0
    public final int j0() {
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar)) {
            return cyb.u0(cyb.qa, yxbVar);
        }
        return 0;
    }

    @Override // xm0, um0
    public final float r0() {
        return cyb.g1(this.s) ? bm.O(1.0f) : this.r;
    }
}
