// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w7 extends il4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // jy9
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return hna.a(((x7) viewGroup).getSpeed()) + "x  " + md6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                ky9 ky9Var = ((ly9) viewGroup).y;
                if (ky9Var != null) {
                    return ky9Var.getContentDescription();
                }
                return null;
        }
    }

    @Override // il4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int G0 = ((ly9) this.f).y.G0();
                if (G0 > 0) {
                    return 1.0f / G0;
                }
                return 0.05f;
        }
    }

    @Override // il4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // il4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // il4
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
                nb2 nb2Var = (nb2) viewGroup;
                cb2 cb2Var = nb2Var.J4;
                if (nb2Var.W5.W3()) {
                    f = cb2Var.b;
                    i = cb2Var.f;
                    i2 = hy9.E;
                } else {
                    if (!n57.f5(nb2Var.W5.k)) {
                        if (nb2Var.W5.u4()) {
                            return nb2Var.W5.b0;
                        }
                        return 0.0f;
                    }
                    if (nb2Var.I4) {
                        oy9 oy9Var = nb2Var.K4;
                        return oy9Var.a / oy9Var.g;
                    }
                    f = cb2Var.b;
                    i = cb2Var.f;
                    i2 = hy9.E;
                }
                return f / (i - i2);
            default:
                return ((ly9) viewGroup).getProgress();
        }
    }

    @Override // il4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                nb2 nb2Var = (nb2) viewGroup;
                oy9 oy9Var = nb2Var.K4;
                cb2 cb2Var = nb2Var.J4;
                if (nb2Var.W5.W3()) {
                    cb2Var.g(f);
                } else if (n57.f5(nb2Var.W5.k)) {
                    if (nb2Var.I4) {
                        oy9Var.g(false, f);
                    } else {
                        cb2Var.g(f);
                    }
                } else if (nb2Var.W5.u4()) {
                    if (nb2Var.I4) {
                        if (oy9Var != null) {
                            oy9Var.g(false, f);
                        }
                    } else if (cb2Var != null) {
                        cb2Var.g(f);
                    }
                    nb2Var.W5.b0 = f;
                }
                nb2Var.e(f);
                nb2Var.invalidate();
                break;
            default:
                ly9 ly9Var = (ly9) viewGroup;
                ly9Var.x = true;
                ly9Var.setProgress(f);
                ly9Var.f(true, f);
                ly9Var.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(ly9 ly9Var, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = ly9Var;
    }
}
