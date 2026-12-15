// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yo2 extends xsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((gr2) view).getClass();
                break;
            case 2:
                sb3 sb3Var = (sb3) view;
                sb3Var.h3 = i;
                sb3Var.o3.clear();
                sb3Var.v3 = sb3Var.G1(6) + sb3Var.I1(6) <= 0;
                sb3Var.J1();
                sb3Var.K1(false);
                sb3Var.A0(0);
                break;
        }
    }

    @Override // xsc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cj2 cj2Var = (cj2) obj;
                return i != 1 ? i != 2 ? (bp2) cj2Var.b : (ep2) cj2Var.d : (ap2) cj2Var.c;
            case 1:
                ir2 ir2Var = (ir2) obj;
                return i == 2 ? ir2Var.s1 : i == 0 ? ir2Var.q1 : ir2Var.r1;
            case 2:
                vb3 vb3Var = (vb3) obj;
                sb3 sb3Var = new sb3(vb3Var, vb3Var.getParentActivity());
                vb3Var.e.add(sb3Var);
                return sb3Var;
            case 3:
                return (View) ((hr7) obj).i1.get(i);
            default:
                yc8 yc8Var = (yc8) obj;
                if (i == 1) {
                    return yc8Var.h;
                }
                if (i == 0) {
                    return yc8Var.n;
                }
                return null;
        }
    }

    @Override // xsc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((ir2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((hr7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // xsc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? ii6.M0(2131747311, null).toUpperCase() : ii6.M0(2131747310, null).toUpperCase() : ii6.M0(2131747305, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : ii6.M0(2131748006, null) : ii6.M0(2131748004, null) : ii6.M0(2131748007, null) : ii6.M0(2131748008, null);
        }
    }

    @Override // xsc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ir2) this.b).D1 || i == 2) {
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
