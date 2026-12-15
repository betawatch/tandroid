// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u58 b;

    public /* synthetic */ x48(u58 u58Var, byte b) {
        this.a = b;
        this.b = u58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                x58 x58Var = u58Var.E0;
                if (x58Var != null) {
                    x58Var.invalidate();
                    break;
                }
                break;
            case 1:
                new ut8((e) new zv0(u58Var, (byte) 8), 14, true).show();
                break;
            case 2:
                x58 x58Var2 = u58Var.E0;
                if (x58Var2 != null) {
                    x58Var2.invalidate();
                    break;
                }
                break;
            case 3:
                u58Var.s0(false);
                break;
            default:
                boolean z = tf8.e(u58Var.g1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        yc5 yc5Var = new yc5(u58Var, d21Var, l, (byte) 24);
                        s58 s58Var = new s58(u58Var, u58Var.getContext());
                        s58Var.setIcon(l);
                        s58Var.setText(m);
                        s58Var.setSelected(false);
                        s58Var.setOnClickListener(new gc7(yc5Var, (byte) 6));
                        s58Var.setOnLongClickListener(new yt(u58Var, (byte) 6));
                        u58Var.j1.a(s58Var, l3f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
