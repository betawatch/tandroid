// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vm2 extends elc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((ep2) view).getClass();
                break;
            case 2:
                g93 g93Var = (g93) view;
                g93Var.g3 = i;
                g93Var.n3.clear();
                g93Var.u3 = g93Var.C1(6) + g93Var.E1(6) <= 0;
                g93Var.F1();
                g93Var.G1(false);
                g93Var.y0(0);
                break;
        }
    }

    @Override // elc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ah2 ah2Var = (ah2) obj;
                return i != 1 ? i != 2 ? (ym2) ah2Var.b : (an2) ah2Var.d : (xm2) ah2Var.c;
            case 1:
                gp2 gp2Var = (gp2) obj;
                return i == 2 ? gp2Var.w1 : i == 0 ? gp2Var.u1 : gp2Var.v1;
            case 2:
                j93 j93Var = (j93) obj;
                g93 g93Var = new g93(j93Var, j93Var.getParentActivity());
                j93Var.e.add(g93Var);
                return g93Var;
            case 3:
                return (View) ((dm7) obj).m1.get(i);
            default:
                g68 g68Var = (g68) obj;
                if (i == 1) {
                    return g68Var.h;
                }
                if (i == 0) {
                    return g68Var.n;
                }
                return null;
        }
    }

    @Override // elc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((gp2) obj).H1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((dm7) obj).m1.size();
            default:
                return 2;
        }
    }

    @Override // elc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? sc6.M0(2131747388, null).toUpperCase() : sc6.M0(2131747387, null).toUpperCase() : sc6.M0(2131747382, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : sc6.M0(2131748041, null) : sc6.M0(2131748039, null) : sc6.M0(2131748042, null) : sc6.M0(2131748043, null);
        }
    }

    @Override // elc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((gp2) this.b).H1 || i == 2) {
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
