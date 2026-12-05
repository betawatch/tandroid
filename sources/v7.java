// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v7 extends yn4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // l5a
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ewa.a(((w7) viewGroup).getSpeed()) + "x  " + ag6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                m5a m5aVar = ((n5a) viewGroup).y;
                if (m5aVar != null) {
                    return m5aVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // yn4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int i0 = ((n5a) this.f).y.i0();
                if (i0 > 0) {
                    return 1.0f / i0;
                }
                return 0.05f;
        }
    }

    @Override // yn4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // yn4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // yn4
    public final float k() {
        float f;
        int i;
        int i2;
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((w7) viewGroup).getSpeed();
            case 1:
                ld2 ld2Var = (ld2) viewGroup;
                ad2 ad2Var = ld2Var.G4;
                if (ld2Var.T5.J3()) {
                    f = ad2Var.b;
                    i = ad2Var.f;
                    i2 = k5a.E;
                } else {
                    if (!e97.R4(ld2Var.T5.k)) {
                        if (ld2Var.T5.h4()) {
                            return ld2Var.T5.b0;
                        }
                        return 0.0f;
                    }
                    if (ld2Var.F4) {
                        q5a q5aVar = ld2Var.H4;
                        return q5aVar.a / q5aVar.g;
                    }
                    f = ad2Var.b;
                    i = ad2Var.f;
                    i2 = k5a.E;
                }
                return f / (i - i2);
            default:
                return ((n5a) viewGroup).getProgress();
        }
    }

    @Override // yn4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((w7) viewGroup).e(true, f);
                break;
            case 1:
                ld2 ld2Var = (ld2) viewGroup;
                q5a q5aVar = ld2Var.H4;
                ad2 ad2Var = ld2Var.G4;
                if (ld2Var.T5.J3()) {
                    ad2Var.g(f);
                } else if (e97.R4(ld2Var.T5.k)) {
                    if (ld2Var.F4) {
                        q5aVar.f(false, f);
                    } else {
                        ad2Var.g(f);
                    }
                } else if (ld2Var.T5.h4()) {
                    if (ld2Var.F4) {
                        if (q5aVar != null) {
                            q5aVar.f(false, f);
                        }
                    } else if (ad2Var != null) {
                        ad2Var.g(f);
                    }
                    ld2Var.T5.b0 = f;
                }
                ld2Var.g(f);
                ld2Var.invalidate();
                break;
            default:
                n5a n5aVar = (n5a) viewGroup;
                n5aVar.x = true;
                n5aVar.setProgress(f);
                n5aVar.f(true, f);
                n5aVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(n5a n5aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = n5aVar;
    }
}
