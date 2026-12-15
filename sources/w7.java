// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w7 extends uo4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // r7a
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return pya.a(((x7) viewGroup).getSpeed()) + "x  " + ii6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                s7a s7aVar = ((t7a) viewGroup).y;
                if (s7aVar != null) {
                    return s7aVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // uo4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int p0 = ((t7a) this.f).y.p0();
                if (p0 > 0) {
                    return 1.0f / p0;
                }
                return 0.05f;
        }
    }

    @Override // uo4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // uo4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // uo4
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
                yd2 yd2Var = (yd2) viewGroup;
                nd2 nd2Var = yd2Var.G4;
                if (yd2Var.T5.K3()) {
                    f = nd2Var.b;
                    i = nd2Var.f;
                    i2 = q7a.E;
                } else {
                    if (!bb7.T4(yd2Var.T5.k)) {
                        if (yd2Var.T5.i4()) {
                            return yd2Var.T5.b0;
                        }
                        return 0.0f;
                    }
                    if (yd2Var.F4) {
                        w7a w7aVar = yd2Var.H4;
                        return w7aVar.a / w7aVar.g;
                    }
                    f = nd2Var.b;
                    i = nd2Var.f;
                    i2 = q7a.E;
                }
                return f / (i - i2);
            default:
                return ((t7a) viewGroup).getProgress();
        }
    }

    @Override // uo4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                yd2 yd2Var = (yd2) viewGroup;
                w7a w7aVar = yd2Var.H4;
                nd2 nd2Var = yd2Var.G4;
                if (yd2Var.T5.K3()) {
                    nd2Var.g(f);
                } else if (bb7.T4(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        w7aVar.f(false, f);
                    } else {
                        nd2Var.g(f);
                    }
                } else if (yd2Var.T5.i4()) {
                    if (yd2Var.F4) {
                        if (w7aVar != null) {
                            w7aVar.f(false, f);
                        }
                    } else if (nd2Var != null) {
                        nd2Var.g(f);
                    }
                    yd2Var.T5.b0 = f;
                }
                yd2Var.f(f);
                yd2Var.invalidate();
                break;
            default:
                t7a t7aVar = (t7a) viewGroup;
                t7aVar.x = true;
                t7aVar.setProgress(f);
                t7aVar.f(true, f);
                t7aVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(t7a t7aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = t7aVar;
    }
}
