// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zl2 extends krf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((ho2) view).getClass();
                break;
            case 2:
                f83 f83Var = (f83) view;
                f83Var.j3 = i;
                f83Var.q3.clear();
                f83Var.x3 = f83Var.I1(6) + f83Var.K1(6) <= 0;
                f83Var.L1();
                f83Var.M1(false);
                f83Var.B0(0);
                break;
        }
    }

    @Override // krf
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fg2 fg2Var = (fg2) obj;
                return i != 1 ? i != 2 ? (cm2) fg2Var.b : (fm2) fg2Var.d : (bm2) fg2Var.c;
            case 1:
                jo2 jo2Var = (jo2) obj;
                return i == 2 ? jo2Var.v1 : i == 0 ? jo2Var.t1 : jo2Var.u1;
            case 2:
                i83 i83Var = (i83) obj;
                f83 f83Var = new f83(i83Var, i83Var.getParentActivity());
                i83Var.e.add(f83Var);
                return f83Var;
            case 3:
                return (View) ((zl7) obj).l1.get(i);
            default:
                d78 d78Var = (d78) obj;
                if (i == 1) {
                    return d78Var.h;
                }
                if (i == 0) {
                    return d78Var.n;
                }
                return null;
        }
    }

    @Override // krf
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((jo2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((zl7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // krf
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? md6.M0(2131747201, null).toUpperCase() : md6.M0(2131747200, null).toUpperCase() : md6.M0(2131747195, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : md6.M0(2131747896, null) : md6.M0(2131747894, null) : md6.M0(2131747897, null) : md6.M0(2131747898, null);
        }
    }

    @Override // krf
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((jo2) this.b).G1 || i == 2) {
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
