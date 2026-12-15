// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;

    public /* synthetic */ v48(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                v58 v58Var = s58Var.E0;
                if (v58Var != null) {
                    v58Var.invalidate();
                    break;
                }
                break;
            case 1:
                new st8((e) new zv0(s58Var, (byte) 8), 14, true).show();
                break;
            case 2:
                v58 v58Var2 = s58Var.E0;
                if (v58Var2 != null) {
                    v58Var2.invalidate();
                    break;
                }
                break;
            case 3:
                s58Var.s0(false);
                break;
            default:
                boolean z = rf8.e(s58Var.g1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        wc5 wc5Var = new wc5(s58Var, d21Var, l, (byte) 24);
                        q58 q58Var = new q58(s58Var, s58Var.getContext());
                        q58Var.setIcon(l);
                        q58Var.setText(m);
                        q58Var.setSelected(false);
                        q58Var.setOnClickListener(new ec7(wc5Var, (byte) 6));
                        q58Var.setOnLongClickListener(new yt(s58Var, (byte) 6));
                        s58Var.j1.a(q58Var, j3f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
