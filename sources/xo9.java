// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class xo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq9 b;
    public final /* synthetic */ wl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ xo9(cq9 cq9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        wl0 wl0Var = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                J1 = wl0Var != null ? cq9Var.J1(wl0Var) : null;
                if (J1 instanceof xt9) {
                    xt9 xt9Var = (xt9) J1;
                    xt9Var.A();
                    xt9Var.getEditText().setSelection(Math.min(i, xt9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = wl0Var != null ? cq9Var.J1(wl0Var) : null;
                if (J1 instanceof xt9) {
                    xt9 xt9Var2 = (xt9) J1;
                    xt9Var2.A();
                    xt9Var2.getEditText().setSelection(Math.min(i, xt9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = cq9Var.J1(wl0Var);
                if (J12 instanceof xt9) {
                    xt9 xt9Var3 = (xt9) J12;
                    xt9Var3.A();
                    xt9Var3.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = cq9Var.J1(wl0Var);
                if (J13 instanceof xt9) {
                    xt9 xt9Var4 = (xt9) J13;
                    xt9Var4.A();
                    xt9Var4.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = cq9Var.J1(wl0Var);
                if (J14 instanceof xt9) {
                    xt9 xt9Var5 = (xt9) J14;
                    xt9Var5.A();
                    xt9Var5.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = cq9Var.J1(wl0Var);
                if (J15 instanceof xt9) {
                    xt9 xt9Var6 = (xt9) J15;
                    xt9Var6.A();
                    xt9Var6.getEditText().setSelection(Math.max(0, Math.min(i, xt9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
