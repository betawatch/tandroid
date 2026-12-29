// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ y46(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                hle hleVar = u56Var.E0;
                if (hleVar != null) {
                    u56Var.E0 = null;
                    u56Var.removeView(hleVar);
                    break;
                }
                break;
            case 1:
                if (u56Var.i0 != null) {
                    u56Var.k0.postRunnable(new y46(u56Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                t78 t78Var = u56Var.P0;
                if (t78Var != null) {
                    t78Var.invalidate();
                    break;
                }
                break;
            case 3:
                t78 t78Var2 = u56Var.P0;
                if (t78Var2 != null) {
                    t78Var2.invalidate();
                    break;
                }
                break;
            case 4:
                u56Var.e0();
                break;
            default:
                boolean z = fh8.e(u56Var.u1).k;
                int i = 0;
                while (true) {
                    List list = n21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        n21 n21Var = (n21) list.get(i);
                        int l = z ? n21Var.l() : n21Var.d();
                        String m = n21Var.m();
                        nb5 nb5Var = new nb5(u56Var, n21Var, l, b2);
                        s56 s56Var = new s56(u56Var, u56Var.getContext());
                        s56Var.setIcon(l);
                        s56Var.setText(m);
                        s56Var.setSelected(false);
                        s56Var.setOnClickListener(new t35(nb5Var, (byte) 21));
                        s56Var.setOnLongClickListener(new ku(u56Var, (byte) 6));
                        u56Var.x1.a(s56Var, euh.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
