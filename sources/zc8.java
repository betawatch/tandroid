// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd8 b;

    public /* synthetic */ zc8(xd8 xd8Var, byte b) {
        this.a = b;
        this.b = xd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                ae8 ae8Var = xd8Var.H0;
                if (ae8Var != null) {
                    ae8Var.invalidate();
                    break;
                }
                break;
            case 1:
                new z19((e) new mx0(xd8Var, (byte) 8), 14, true).show();
                break;
            case 2:
                ae8 ae8Var2 = xd8Var.H0;
                if (ae8Var2 != null) {
                    ae8Var2.invalidate();
                    break;
                }
                break;
            case 3:
                xd8Var.s0(false);
                break;
            default:
                boolean z = vn8.e(xd8Var.l1).k;
                int i = 0;
                while (true) {
                    List list = u31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        u31 u31Var = (u31) list.get(i);
                        int l = z ? u31Var.l() : u31Var.d();
                        String m = u31Var.m();
                        xf5 xf5Var = new xf5(xd8Var, u31Var, l, (byte) 23);
                        vd8 vd8Var = new vd8(xd8Var, xd8Var.getContext());
                        vd8Var.setIcon(l);
                        vd8Var.setText(m);
                        vd8Var.setSelected(false);
                        vd8Var.setOnClickListener(new jx6(xf5Var, (byte) 8));
                        vd8Var.setOnLongClickListener(new av(xd8Var, (byte) 7));
                        xd8Var.o1.a(vd8Var, mgf.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
