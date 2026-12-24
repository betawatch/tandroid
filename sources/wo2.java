// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wo2 extends gwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((er2) view).getClass();
                break;
            case 2:
                nb3 nb3Var = (nb3) view;
                nb3Var.g3 = i;
                nb3Var.n3.clear();
                nb3Var.u3 = nb3Var.H1(6) + nb3Var.J1(6) <= 0;
                nb3Var.K1();
                nb3Var.L1(false);
                nb3Var.B0(0);
                break;
        }
    }

    @Override // gwc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cj2 cj2Var = (cj2) obj;
                return i != 1 ? i != 2 ? (zo2) cj2Var.b : (cp2) cj2Var.d : (yo2) cj2Var.c;
            case 1:
                gr2 gr2Var = (gr2) obj;
                return i == 2 ? gr2Var.s1 : i == 0 ? gr2Var.q1 : gr2Var.r1;
            case 2:
                qb3 qb3Var = (qb3) obj;
                nb3 nb3Var = new nb3(qb3Var, qb3Var.getParentActivity());
                qb3Var.e.add(nb3Var);
                return nb3Var;
            case 3:
                return (View) ((ls7) obj).i1.get(i);
            default:
                oe8 oe8Var = (oe8) obj;
                if (i == 1) {
                    return oe8Var.h;
                }
                if (i == 0) {
                    return oe8Var.n;
                }
                return null;
        }
    }

    @Override // gwc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((gr2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((ls7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // gwc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? wi6.M0(2131747262, null).toUpperCase() : wi6.M0(2131747261, null).toUpperCase() : wi6.M0(2131747256, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : wi6.M0(2131747957, null) : wi6.M0(2131747955, null) : wi6.M0(2131747958, null) : wi6.M0(2131747959, null);
        }
    }

    @Override // gwc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((gr2) this.b).D1 || i == 2) {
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
