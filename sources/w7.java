// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    @Override // t7a
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return rya.a(((x7) viewGroup).getSpeed()) + "x  " + ki6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                u7a u7aVar = ((v7a) viewGroup).y;
                if (u7aVar != null) {
                    return u7aVar.getContentDescription();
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
                int p0 = ((v7a) this.f).y.p0();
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
                    i2 = s7a.E;
                } else {
                    if (!db7.T4(yd2Var.T5.k)) {
                        if (yd2Var.T5.i4()) {
                            return yd2Var.T5.b0;
                        }
                        return 0.0f;
                    }
                    if (yd2Var.F4) {
                        y7a y7aVar = yd2Var.H4;
                        return y7aVar.a / y7aVar.g;
                    }
                    f = nd2Var.b;
                    i = nd2Var.f;
                    i2 = s7a.E;
                }
                return f / (i - i2);
            default:
                return ((v7a) viewGroup).getProgress();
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
                y7a y7aVar = yd2Var.H4;
                nd2 nd2Var = yd2Var.G4;
                if (yd2Var.T5.K3()) {
                    nd2Var.g(f);
                } else if (db7.T4(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        y7aVar.f(false, f);
                    } else {
                        nd2Var.g(f);
                    }
                } else if (yd2Var.T5.i4()) {
                    if (yd2Var.F4) {
                        if (y7aVar != null) {
                            y7aVar.f(false, f);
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
                v7a v7aVar = (v7a) viewGroup;
                v7aVar.x = true;
                v7aVar.setProgress(f);
                v7aVar.f(true, f);
                v7aVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(v7a v7aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = v7aVar;
    }
}
