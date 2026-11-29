// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;

    public /* synthetic */ xz5(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                iqb iqbVar = t06Var.Q0;
                if (iqbVar != null) {
                    t06Var.Q0 = null;
                    t06Var.removeView(iqbVar);
                    break;
                }
                break;
            case 1:
                if (t06Var.u0 != null) {
                    t06Var.w0.postRunnable(new xz5(t06Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                pz7 pz7Var = t06Var.b1;
                if (pz7Var != null) {
                    pz7Var.invalidate();
                    break;
                }
                break;
            case 3:
                pz7 pz7Var2 = t06Var.b1;
                if (pz7Var2 != null) {
                    pz7Var2.invalidate();
                    break;
                }
                break;
            case 4:
                t06Var.k0();
                break;
            default:
                boolean z = j98.e(t06Var.F1).k;
                int i = 0;
                while (true) {
                    List list = u11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        u11 u11Var = (u11) list.get(i);
                        int l = z ? u11Var.l() : u11Var.d();
                        String m = u11Var.m();
                        d85 d85Var = new d85(t06Var, u11Var, l, (byte) 3);
                        r06 r06Var = new r06(t06Var, t06Var.getContext());
                        r06Var.setIcon(l);
                        r06Var.setText(m);
                        r06Var.setSelected(false);
                        r06Var.setOnClickListener(new fc5(d85Var, (byte) 16));
                        r06Var.setOnLongClickListener(new zt(t06Var, (byte) 5));
                        t06Var.I1.a(r06Var, dve.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
