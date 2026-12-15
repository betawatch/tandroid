// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w7 extends ro4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // n7a
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return lya.a(((x7) viewGroup).getSpeed()) + "x  " + fi6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                o7a o7aVar = ((p7a) viewGroup).y;
                if (o7aVar != null) {
                    return o7aVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // ro4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int p0 = ((p7a) this.f).y.p0();
                if (p0 > 0) {
                    return 1.0f / p0;
                }
                return 0.05f;
        }
    }

    @Override // ro4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // ro4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // ro4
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
                    i2 = m7a.E;
                } else {
                    if (!xa7.T4(yd2Var.T5.k)) {
                        if (yd2Var.T5.i4()) {
                            return yd2Var.T5.b0;
                        }
                        return 0.0f;
                    }
                    if (yd2Var.F4) {
                        s7a s7aVar = yd2Var.H4;
                        return s7aVar.a / s7aVar.g;
                    }
                    f = nd2Var.b;
                    i = nd2Var.f;
                    i2 = m7a.E;
                }
                return f / (i - i2);
            default:
                return ((p7a) viewGroup).getProgress();
        }
    }

    @Override // ro4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                yd2 yd2Var = (yd2) viewGroup;
                s7a s7aVar = yd2Var.H4;
                nd2 nd2Var = yd2Var.G4;
                if (yd2Var.T5.K3()) {
                    nd2Var.g(f);
                } else if (xa7.T4(yd2Var.T5.k)) {
                    if (yd2Var.F4) {
                        s7aVar.f(false, f);
                    } else {
                        nd2Var.g(f);
                    }
                } else if (yd2Var.T5.i4()) {
                    if (yd2Var.F4) {
                        if (s7aVar != null) {
                            s7aVar.f(false, f);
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
                p7a p7aVar = (p7a) viewGroup;
                p7aVar.x = true;
                p7aVar.setProgress(f);
                p7aVar.f(true, f);
                p7aVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(p7a p7aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = p7aVar;
    }
}
