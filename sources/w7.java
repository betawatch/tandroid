// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w7 extends st4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // bha
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return j8b.a(((x7) viewGroup).getSpeed()) + "x  " + xo6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                cha chaVar = ((dha) viewGroup).y;
                if (chaVar != null) {
                    return chaVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // st4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int f0 = ((dha) this.f).y.f0();
                if (f0 > 0) {
                    return 1.0f / f0;
                }
                return 0.05f;
        }
    }

    @Override // st4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // st4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // st4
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
                eg2 eg2Var = (eg2) viewGroup;
                tf2 tf2Var = eg2Var.J4;
                if (eg2Var.W5.U3()) {
                    f = tf2Var.b;
                    i = tf2Var.f;
                    i2 = zga.E;
                } else {
                    if (!fi7.d5(eg2Var.W5.k)) {
                        if (eg2Var.W5.s4()) {
                            return eg2Var.W5.b0;
                        }
                        return 0.0f;
                    }
                    if (eg2Var.I4) {
                        gha ghaVar = eg2Var.K4;
                        return ghaVar.a / ghaVar.g;
                    }
                    f = tf2Var.b;
                    i = tf2Var.f;
                    i2 = zga.E;
                }
                return f / (i - i2);
            default:
                return ((dha) viewGroup).getProgress();
        }
    }

    @Override // st4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((x7) viewGroup).e(true, f);
                break;
            case 1:
                eg2 eg2Var = (eg2) viewGroup;
                gha ghaVar = eg2Var.K4;
                tf2 tf2Var = eg2Var.J4;
                if (eg2Var.W5.U3()) {
                    tf2Var.g(f);
                } else if (fi7.d5(eg2Var.W5.k)) {
                    if (eg2Var.I4) {
                        ghaVar.g(false, f);
                    } else {
                        tf2Var.g(f);
                    }
                } else if (eg2Var.W5.s4()) {
                    if (eg2Var.I4) {
                        if (ghaVar != null) {
                            ghaVar.g(false, f);
                        }
                    } else if (tf2Var != null) {
                        tf2Var.g(f);
                    }
                    eg2Var.W5.b0 = f;
                }
                eg2Var.Z(f);
                eg2Var.invalidate();
                break;
            default:
                dha dhaVar = (dha) viewGroup;
                dhaVar.x = true;
                dhaVar.setProgress(f);
                dhaVar.f(true, f);
                dhaVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(dha dhaVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = dhaVar;
    }
}
