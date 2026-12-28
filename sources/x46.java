// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t56 b;

    public /* synthetic */ x46(t56 t56Var, byte b) {
        this.a = b;
        this.b = t56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        t56 t56Var = this.b;
        switch (b) {
            case 0:
                jie jieVar = t56Var.E0;
                if (jieVar != null) {
                    t56Var.E0 = null;
                    t56Var.removeView(jieVar);
                    break;
                }
                break;
            case 1:
                if (t56Var.i0 != null) {
                    t56Var.k0.postRunnable(new x46(t56Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                b68 b68Var = t56Var.P0;
                if (b68Var != null) {
                    b68Var.invalidate();
                    break;
                }
                break;
            case 3:
                b68 b68Var2 = t56Var.P0;
                if (b68Var2 != null) {
                    b68Var2.invalidate();
                    break;
                }
                break;
            case 4:
                t56Var.e0();
                break;
            default:
                boolean z = nf8.e(t56Var.u1).k;
                int i = 0;
                while (true) {
                    List list = m21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        m21 m21Var = (m21) list.get(i);
                        int l = z ? m21Var.l() : m21Var.d();
                        String m = m21Var.m();
                        lb5 lb5Var = new lb5(t56Var, m21Var, l, b2);
                        r56 r56Var = new r56(t56Var, t56Var.getContext());
                        r56Var.setIcon(l);
                        r56Var.setText(m);
                        r56Var.setSelected(false);
                        r56Var.setOnClickListener(new s35(lb5Var, (byte) 21));
                        r56Var.setOnLongClickListener(new ku(t56Var, (byte) 6));
                        t56Var.x1.a(r56Var, nqh.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
