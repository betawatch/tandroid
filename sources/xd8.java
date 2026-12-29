// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd8 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd8 b;

    public /* synthetic */ xd8(yd8 yd8Var, byte b) {
        this.a = b;
        this.b = yd8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        ke8 ke8Var;
        fe8 fe8Var;
        byte b = this.a;
        yd8 yd8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                fe8 fe8Var2 = yd8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) fe8Var2.Q.get(num);
                fe8Var2.O = starGift;
                ne8 ne8Var = fe8Var2.t0;
                xm9 xm9Var = fe8Var2.N;
                if (starGift != null) {
                    if (xm9Var != null) {
                        break;
                    }
                    i = ((e) ne8Var).currentAccount;
                    xm9 xm9Var2 = new xm9(i, fe8Var2.O.id, new xd8(yd8Var, (byte) 2));
                    xm9Var2.y = true;
                    fe8Var2.N = xm9Var2;
                    xm9Var2.r(false);
                } else if (xm9Var != null) {
                    xm9Var.i();
                    fe8Var2.N = null;
                }
                fe8Var2.e();
                (ne8Var.M.getCurrentPosition() == 1 ? ne8Var.n : ne8Var.h).d();
                break;
            case 1:
                fe8 fe8Var3 = yd8Var.e;
                fe8Var3.h = ((Integer) obj).intValue();
                fe8Var3.r = null;
                fe8Var3.s = null;
                fe8Var3.M = null;
                fe8Var3.j(true);
                fe8Var3.i();
                fe8Var3.f(true);
                ee8 ee8Var = fe8Var3.H;
                if (ee8Var != null) {
                    ee8Var.invalidate();
                }
                ne8 ne8Var2 = fe8Var3.t0;
                fe8 fe8Var4 = ne8Var2.n;
                if (fe8Var4 != null && (ke8Var = fe8Var4.a) != null && (fe8Var = ne8Var2.h) != null) {
                    ke8Var.a(fe8Var.h);
                    break;
                }
                break;
            default:
                yd8Var.e.d();
                break;
        }
    }
}
