// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wq2 extends ine {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((ft2) view).getClass();
                break;
            case 2:
                td3 td3Var = (td3) view;
                td3Var.j3 = i;
                td3Var.q3.clear();
                td3Var.x3 = td3Var.I1(6) + td3Var.K1(6) <= 0;
                td3Var.L1();
                td3Var.M1(false);
                td3Var.B0(0);
                break;
        }
    }

    @Override // ine
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yk2 yk2Var = (yk2) obj;
                return i != 1 ? i != 2 ? (zq2) yk2Var.b : (cr2) yk2Var.d : (yq2) yk2Var.c;
            case 1:
                ht2 ht2Var = (ht2) obj;
                return i == 2 ? ht2Var.v1 : i == 0 ? ht2Var.t1 : ht2Var.u1;
            case 2:
                wd3 wd3Var = (wd3) obj;
                td3 td3Var = new td3(wd3Var, wd3Var.getParentActivity());
                wd3Var.e.add(td3Var);
                return td3Var;
            case 3:
                return (View) ((gy7) obj).l1.get(i);
            default:
                xj8 xj8Var = (xj8) obj;
                if (i == 1) {
                    return xj8Var.h;
                }
                if (i == 0) {
                    return xj8Var.n;
                }
                return null;
        }
    }

    @Override // ine
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((ht2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((gy7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // ine
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? oo6.M0(2131747234, null).toUpperCase() : oo6.M0(2131747233, null).toUpperCase() : oo6.M0(2131747228, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : oo6.M0(2131747929, null) : oo6.M0(2131747927, null) : oo6.M0(2131747930, null) : oo6.M0(2131747931, null);
        }
    }

    @Override // ine
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ht2) this.b).G1 || i == 2) {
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
