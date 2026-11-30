// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wm2 extends mmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((fp2) view).getClass();
                break;
            case 2:
                j93 j93Var = (j93) view;
                j93Var.g3 = i;
                j93Var.n3.clear();
                j93Var.u3 = j93Var.C1(6) + j93Var.E1(6) <= 0;
                j93Var.F1();
                j93Var.G1(false);
                j93Var.y0(0);
                break;
        }
    }

    @Override // mmc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bh2 bh2Var = (bh2) obj;
                return i != 1 ? i != 2 ? (zm2) bh2Var.b : (bn2) bh2Var.d : (ym2) bh2Var.c;
            case 1:
                hp2 hp2Var = (hp2) obj;
                return i == 2 ? hp2Var.w1 : i == 0 ? hp2Var.u1 : hp2Var.v1;
            case 2:
                m93 m93Var = (m93) obj;
                j93 j93Var = new j93(m93Var, m93Var.getParentActivity());
                m93Var.e.add(j93Var);
                return j93Var;
            case 3:
                return (View) ((fn7) obj).m1.get(i);
            default:
                n78 n78Var = (n78) obj;
                if (i == 1) {
                    return n78Var.h;
                }
                if (i == 0) {
                    return n78Var.n;
                }
                return null;
        }
    }

    @Override // mmc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((hp2) obj).H1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((fn7) obj).m1.size();
            default:
                return 2;
        }
    }

    @Override // mmc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? xd6.M0(2131747388, null).toUpperCase() : xd6.M0(2131747387, null).toUpperCase() : xd6.M0(2131747382, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : xd6.M0(2131748041, null) : xd6.M0(2131748039, null) : xd6.M0(2131748042, null) : xd6.M0(2131748043, null);
        }
    }

    @Override // mmc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((hp2) this.b).H1 || i == 2) {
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
