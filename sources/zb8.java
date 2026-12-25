// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc8 b;

    public /* synthetic */ zb8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                ad8 ad8Var = xc8Var.H0;
                if (ad8Var != null) {
                    ad8Var.invalidate();
                    break;
                }
                break;
            case 1:
                new a19((e) new lx0(xc8Var, (byte) 8), 14, true).show();
                break;
            case 2:
                ad8 ad8Var2 = xc8Var.H0;
                if (ad8Var2 != null) {
                    ad8Var2.invalidate();
                    break;
                }
                break;
            case 3:
                xc8Var.s0(false);
                break;
            default:
                boolean z = vm8.e(xc8Var.l1).k;
                int i = 0;
                while (true) {
                    List list = s31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        s31 s31Var = (s31) list.get(i);
                        int l = z ? s31Var.l() : s31Var.d();
                        String m = s31Var.m();
                        tf5 tf5Var = new tf5(xc8Var, s31Var, l, (byte) 23);
                        vc8 vc8Var = new vc8(xc8Var, xc8Var.getContext());
                        vc8Var.setIcon(l);
                        vc8Var.setText(m);
                        vc8Var.setSelected(false);
                        vc8Var.setOnClickListener(new tw6(tf5Var, (byte) 9));
                        vc8Var.setOnLongClickListener(new av(xc8Var, (byte) 7));
                        xc8Var.o1.a(vc8Var, eff.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
