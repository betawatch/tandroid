// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vm2 extends mrf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mrf
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((dp2) view).getClass();
                break;
            case 2:
                k93 k93Var = (k93) view;
                k93Var.j3 = i;
                k93Var.q3.clear();
                k93Var.x3 = k93Var.I1(6) + k93Var.K1(6) <= 0;
                k93Var.L1();
                k93Var.M1(false);
                k93Var.B0(0);
                break;
        }
    }

    @Override // mrf
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ah2 ah2Var = (ah2) obj;
                return i != 1 ? i != 2 ? (ym2) ah2Var.b : (bn2) ah2Var.d : (xm2) ah2Var.c;
            case 1:
                fp2 fp2Var = (fp2) obj;
                return i == 2 ? fp2Var.v1 : i == 0 ? fp2Var.t1 : fp2Var.u1;
            case 2:
                n93 n93Var = (n93) obj;
                k93 k93Var = new k93(n93Var, n93Var.getParentActivity());
                n93Var.e.add(k93Var);
                return k93Var;
            case 3:
                return (View) ((no7) obj).l1.get(i);
            default:
                w98 w98Var = (w98) obj;
                if (i == 1) {
                    return w98Var.h;
                }
                if (i == 0) {
                    return w98Var.n;
                }
                return null;
        }
    }

    @Override // mrf
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((fp2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((no7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // mrf
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? rf6.M0(2131747201, null).toUpperCase() : rf6.M0(2131747200, null).toUpperCase() : rf6.M0(2131747195, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : rf6.M0(2131747896, null) : rf6.M0(2131747894, null) : rf6.M0(2131747897, null) : rf6.M0(2131747898, null);
        }
    }

    @Override // mrf
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((fp2) this.b).G1 || i == 2) {
                    return 2;
                }
                return i == 0 ? 0 : 1;
            case 2:
            default:
                return super.h(i);
            case 3:
            case 4:
                return i;
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }
}
