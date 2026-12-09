// default package

import android.graphics.Color;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ym0 extends wm0 {
    public final /* synthetic */ iwb s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym0(iwb iwbVar, iwb iwbVar2) {
        super(iwbVar);
        this.s = iwbVar2;
    }

    @Override // wm0, im0
    public final int C0() {
        int a = a(this.d);
        iwb iwbVar = this.s;
        if (!nwb.i1(iwbVar) || Color.alpha(nwb.w0(nwb.wa, iwbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // wm0, im0
    public final int E1() {
        iwb iwbVar = this.s;
        return nwb.i1(iwbVar) ? nwb.w0(nwb.xa, iwbVar) : a(this.b);
    }

    @Override // wm0, im0
    public final int U() {
        int a = a(this.c);
        iwb iwbVar = this.s;
        if (!nwb.i1(iwbVar) || Color.alpha(nwb.w0(nwb.wa, iwbVar)) == 0) {
            return a;
        }
        return 0;
    }

    @Override // wm0, tm0
    public final float h1() {
        return nwb.i1(this.s) ? bm.O(2.25f) : this.n;
    }

    @Override // wm0, im0
    public final int p0() {
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar)) {
            return nwb.w0(nwb.wa, iwbVar);
        }
        return 0;
    }

    @Override // wm0, im0
    public final float q1() {
        return bm.O(0.6f);
    }

    @Override // wm0, im0
    public final int r1() {
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar)) {
            return nwb.w0(nwb.ya, iwbVar);
        }
        return 0;
    }

    @Override // wm0, tm0
    public final float t0() {
        return nwb.i1(this.s) ? bm.O(1.0f) : this.r;
    }
}
