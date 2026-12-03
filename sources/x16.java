// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t26 b;

    public /* synthetic */ x16(t26 t26Var, byte b) {
        this.a = b;
        this.b = t26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                ftb ftbVar = t26Var.U0;
                if (ftbVar != null) {
                    t26Var.U0 = null;
                    t26Var.removeView(ftbVar);
                    break;
                }
                break;
            case 1:
                if (t26Var.y0 != null) {
                    t26Var.A0.postRunnable(new x16(t26Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                f28 f28Var = t26Var.f1;
                if (f28Var != null) {
                    f28Var.invalidate();
                    break;
                }
                break;
            case 3:
                f28 f28Var2 = t26Var.f1;
                if (f28Var2 != null) {
                    f28Var2.invalidate();
                    break;
                }
                break;
            case 4:
                t26Var.m0();
                break;
            default:
                boolean z = ac8.e(t26Var.J1).k;
                int i = 0;
                while (true) {
                    List list = s11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        s11 s11Var = (s11) list.get(i);
                        int l = z ? s11Var.l() : s11Var.d();
                        String m = s11Var.m();
                        ea5 ea5Var = new ea5(t26Var, s11Var, l, (byte) 3);
                        r26 r26Var = new r26(t26Var, t26Var.getContext());
                        r26Var.setIcon(l);
                        r26Var.setText(m);
                        r26Var.setSelected(false);
                        r26Var.setOnClickListener(new ne5(ea5Var, (byte) 15));
                        r26Var.setOnLongClickListener(new lt(t26Var, (byte) 5));
                        t26Var.M1.a(r26Var, tye.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
