// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s26 b;

    public /* synthetic */ w16(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                etb etbVar = s26Var.U0;
                if (etbVar != null) {
                    s26Var.U0 = null;
                    s26Var.removeView(etbVar);
                    break;
                }
                break;
            case 1:
                if (s26Var.y0 != null) {
                    s26Var.A0.postRunnable(new w16(s26Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                e28 e28Var = s26Var.f1;
                if (e28Var != null) {
                    e28Var.invalidate();
                    break;
                }
                break;
            case 3:
                e28 e28Var2 = s26Var.f1;
                if (e28Var2 != null) {
                    e28Var2.invalidate();
                    break;
                }
                break;
            case 4:
                s26Var.m0();
                break;
            default:
                boolean z = zb8.e(s26Var.J1).k;
                int i = 0;
                while (true) {
                    List list = s11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        s11 s11Var = (s11) list.get(i);
                        int l = z ? s11Var.l() : s11Var.d();
                        String m = s11Var.m();
                        da5 da5Var = new da5(s26Var, s11Var, l, (byte) 3);
                        q26 q26Var = new q26(s26Var, s26Var.getContext());
                        q26Var.setIcon(l);
                        q26Var.setText(m);
                        q26Var.setSelected(false);
                        q26Var.setOnClickListener(new me5(da5Var, (byte) 15));
                        q26Var.setOnLongClickListener(new lt(s26Var, (byte) 5));
                        s26Var.M1.a(q26Var, sye.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
