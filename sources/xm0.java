// default package

import android.graphics.Color;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xm0 extends vm0 {
    public final /* synthetic */ k0c s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm0(k0c k0cVar, k0c k0cVar2) {
        super(k0cVar);
        this.s = k0cVar2;
    }

    @Override // vm0, im0
    public final int H0() {
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar)) {
            return p0c.u0(p0c.qa, k0cVar);
        }
        return 0;
    }

    @Override // vm0, im0
    public final int P0() {
        int a = a(this.d);
        k0c k0cVar = this.s;
        if (!p0c.g1(k0cVar) || Color.alpha(p0c.u0(p0c.qa, k0cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // vm0, im0
    public final int P1() {
        k0c k0cVar = this.s;
        return p0c.g1(k0cVar) ? p0c.u0(p0c.ra, k0cVar) : a(this.b);
    }

    @Override // vm0
    public final float b() {
        return p0c.g1(this.s) ? bm.O(1.0f) : this.r;
    }

    @Override // vm0
    public final float c() {
        return p0c.g1(this.s) ? bm.O(2.25f) : this.n;
    }

    @Override // vm0, im0
    public final int r0() {
        int a = a(this.c);
        k0c k0cVar = this.s;
        if (!p0c.g1(k0cVar) || Color.alpha(p0c.u0(p0c.qa, k0cVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // vm0, im0
    public final float x1() {
        return bm.O(0.6f);
    }

    @Override // vm0, im0
    public final int y1() {
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar)) {
            return p0c.u0(p0c.sa, k0cVar);
        }
        return 0;
    }
}
