// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vg1 extends an9 {
    public final /* synthetic */ ch1 c;

    public vg1(ch1 ch1Var) {
        this.c = ch1Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 4;
    }

    @Override // gn9
    public final int b() {
        ch1 ch1Var = this.c;
        bn9 bn9Var = ch1Var.b;
        ArrayList arrayList = ch1Var.w;
        if (bn9Var != null) {
            ArrayList arrayList2 = bn9Var.O2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                bn9Var.O2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ch1Var.b.O2.add(Long.valueOf(cm.x2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        return i != b() - 1 ? 4 : 2;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        ch1 ch1Var = this.c;
        long j = ch1Var.y;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            ((qq5) view).setText(on6.M0(i == 0 ? j != 0 ? 2131752960 : 2131745096 : 2131743164, null));
            return;
        }
        if (i2 == 2) {
            ((r3c) view).setText(on6.M0(j != 0 ? 2131752912 : 2131743163, null));
            return;
        }
        if (i2 == 3) {
            ch1Var.n = true;
            wg1 wg1Var = (wg1) view;
            ch1Var.H = wg1Var;
            wg1Var.a.setText(ch1Var.r);
            ch1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ch1Var.w.get(i - 4);
        yg1 yg1Var = (yg1) view;
        if (tL_username.editable) {
            ch1Var.I = yg1Var;
        } else if (ch1Var.I == yg1Var) {
            ch1Var.I = null;
        }
        yg1Var.a(tL_username, i < b() - 2, false, ch1Var.y);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ch1 ch1Var = this.c;
        if (i == 0) {
            return new lm9(new qq5(ch1Var.getParentActivity()));
        }
        if (i == 1) {
            bh1 bh1Var = new bh1(ch1Var, ch1Var.getParentActivity());
            bh1Var.setTag(-33024);
            return new lm9(bh1Var);
        }
        if (i == 2) {
            return new lm9(new r3c(ch1Var.getParentActivity()));
        }
        if (i == 3) {
            return new lm9(new wg1(ch1Var, ch1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new lm9(new ug1(this, ch1Var.getParentActivity(), ch1Var.getResourceProvider()));
    }
}
