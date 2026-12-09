// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w7 extends eo4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // p6a
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ixa.a(((x7) viewGroup).getSpeed()) + "x  " + kh6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                q6a q6aVar = ((r6a) viewGroup).y;
                if (q6aVar != null) {
                    return q6aVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // eo4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int i0 = ((r6a) this.f).y.i0();
                if (i0 > 0) {
                    return 1.0f / i0;
                }
                return 0.05f;
        }
    }

    @Override // eo4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // eo4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // eo4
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
                vd2 vd2Var = (vd2) viewGroup;
                kd2 kd2Var = vd2Var.F4;
                if (vd2Var.S5.J3()) {
                    f = kd2Var.b;
                    i = kd2Var.f;
                    i2 = o6a.E;
                } else {
                    if (!pa7.R4(vd2Var.S5.k)) {
                        if (vd2Var.S5.h4()) {
                            return vd2Var.S5.b0;
                        }
                        return 0.0f;
                    }
                    if (vd2Var.E4) {
                        u6a u6aVar = vd2Var.G4;
                        return u6aVar.a / u6aVar.g;
                    }
                    f = kd2Var.b;
                    i = kd2Var.f;
                    i2 = o6a.E;
                }
                return f / (i - i2);
            default:
                return ((r6a) viewGroup).getProgress();
        }
    }

    @Override // eo4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                vd2 vd2Var = (vd2) viewGroup;
                u6a u6aVar = vd2Var.G4;
                kd2 kd2Var = vd2Var.F4;
                if (vd2Var.S5.J3()) {
                    kd2Var.g(f);
                } else if (pa7.R4(vd2Var.S5.k)) {
                    if (vd2Var.E4) {
                        u6aVar.f(false, f);
                    } else {
                        kd2Var.g(f);
                    }
                } else if (vd2Var.S5.h4()) {
                    if (vd2Var.E4) {
                        if (u6aVar != null) {
                            u6aVar.f(false, f);
                        }
                    } else if (kd2Var != null) {
                        kd2Var.g(f);
                    }
                    vd2Var.S5.b0 = f;
                }
                vd2Var.f(f);
                vd2Var.invalidate();
                break;
            default:
                r6a r6aVar = (r6a) viewGroup;
                r6aVar.x = true;
                r6aVar.setProgress(f);
                r6aVar.f(true, f);
                r6aVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(r6a r6aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = r6aVar;
    }
}
