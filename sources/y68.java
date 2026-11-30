// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y68 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z68 b;

    public /* synthetic */ y68(z68 z68Var, byte b) {
        this.a = b;
        this.b = z68Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        l78 l78Var;
        g78 g78Var;
        byte b = this.a;
        z68 z68Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                g78 g78Var2 = z68Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) g78Var2.N.get(num);
                g78Var2.L = starGift;
                n78 n78Var = g78Var2.q0;
                vg9 vg9Var = g78Var2.K;
                if (starGift != null) {
                    if (vg9Var != null) {
                        break;
                    }
                    i = ((e) n78Var).currentAccount;
                    vg9 vg9Var2 = new vg9(i, g78Var2.L.id, new y68(z68Var, (byte) 2));
                    vg9Var2.x = true;
                    g78Var2.K = vg9Var2;
                    vg9Var2.o(false);
                } else if (vg9Var != null) {
                    vg9Var.i();
                    g78Var2.K = null;
                }
                g78Var2.e();
                (n78Var.J.getCurrentPosition() == 1 ? n78Var.n : n78Var.h).d();
                break;
            case 1:
                g78 g78Var3 = z68Var.e;
                g78Var3.h = ((Integer) obj).intValue();
                g78Var3.r = null;
                g78Var3.s = null;
                g78Var3.J = null;
                g78Var3.j(true);
                g78Var3.i();
                g78Var3.f(true);
                f78 f78Var = g78Var3.E;
                if (f78Var != null) {
                    f78Var.invalidate();
                }
                n78 n78Var2 = g78Var3.q0;
                g78 g78Var4 = n78Var2.n;
                if (g78Var4 != null && (l78Var = g78Var4.a) != null && (g78Var = n78Var2.h) != null) {
                    l78Var.a(g78Var.h);
                    break;
                }
                break;
            default:
                z68Var.e.d();
                break;
        }
    }
}
