// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w7 extends kt4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // ufa
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return d7b.a(((x7) viewGroup).getSpeed()) + "x  " + oo6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                vfa vfaVar = ((wfa) viewGroup).y;
                if (vfaVar != null) {
                    return vfaVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // kt4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int g0 = ((wfa) this.f).y.g0();
                if (g0 > 0) {
                    return 1.0f / g0;
                }
                return 0.05f;
        }
    }

    @Override // kt4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // kt4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // kt4
    public final float k() {
        float f;
        int i;
        int i2;
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((x7) viewGroup).getSpeed();
            case 1:
                vf2 vf2Var = (vf2) viewGroup;
                kf2 kf2Var = vf2Var.J4;
                if (vf2Var.W5.U3()) {
                    f = kf2Var.b;
                    i = kf2Var.f;
                    i2 = tfa.E;
                } else {
                    if (!hh7.d5(vf2Var.W5.k)) {
                        if (vf2Var.W5.s4()) {
                            return vf2Var.W5.b0;
                        }
                        return 0.0f;
                    }
                    if (vf2Var.I4) {
                        zfa zfaVar = vf2Var.K4;
                        return zfaVar.a / zfaVar.g;
                    }
                    f = kf2Var.b;
                    i = kf2Var.f;
                    i2 = tfa.E;
                }
                return f / (i - i2);
            default:
                return ((wfa) viewGroup).getProgress();
        }
    }

    @Override // kt4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                vf2 vf2Var = (vf2) viewGroup;
                zfa zfaVar = vf2Var.K4;
                kf2 kf2Var = vf2Var.J4;
                if (vf2Var.W5.U3()) {
                    kf2Var.g(f);
                } else if (hh7.d5(vf2Var.W5.k)) {
                    if (vf2Var.I4) {
                        zfaVar.g(false, f);
                    } else {
                        kf2Var.g(f);
                    }
                } else if (vf2Var.W5.s4()) {
                    if (vf2Var.I4) {
                        if (zfaVar != null) {
                            zfaVar.g(false, f);
                        }
                    } else if (kf2Var != null) {
                        kf2Var.g(f);
                    }
                    vf2Var.W5.b0 = f;
                }
                vf2Var.X(f);
                vf2Var.invalidate();
                break;
            default:
                wfa wfaVar = (wfa) viewGroup;
                wfaVar.x = true;
                wfaVar.setProgress(f);
                wfaVar.f(true, f);
                wfaVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(wfa wfaVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = wfaVar;
    }
}
