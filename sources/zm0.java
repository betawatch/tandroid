// default package

import android.graphics.Color;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zm0 extends xm0 {
    public final /* synthetic */ rxb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(rxb rxbVar, rxb rxbVar2) {
        super(rxbVar);
        this.s = rxbVar2;
    }

    @Override // xm0, jm0
    public final int A0() {
        int a = a(this.d);
        rxb rxbVar = this.s;
        if (!vxb.g1(rxbVar) || Color.alpha(vxb.u0(vxb.qa, rxbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int M() {
        int a = a(this.c);
        rxb rxbVar = this.s;
        if (!vxb.g1(rxbVar) || Color.alpha(vxb.u0(vxb.qa, rxbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // xm0, um0
    public final float W0() {
        return vxb.g1(this.s) ? bm.O(2.25f) : this.n;
    }

    @Override // xm0, jm0
    public final float c1() {
        return bm.O(0.6f);
    }

    @Override // xm0, jm0
    public final int g1() {
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar)) {
            return vxb.u0(vxb.sa, rxbVar);
        }
        return 0;
    }

    @Override // xm0, jm0
    public final int h1() {
        rxb rxbVar = this.s;
        return vxb.g1(rxbVar) ? vxb.u0(vxb.ra, rxbVar) : a(this.b);
    }

    @Override // xm0, jm0
    public final int j0() {
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar)) {
            return vxb.u0(vxb.qa, rxbVar);
        }
        return 0;
    }

    @Override // xm0, um0
    public final float r0() {
        return vxb.g1(this.s) ? bm.O(1.0f) : this.r;
    }
}
