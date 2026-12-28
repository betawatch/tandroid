// default package

import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zd3 implements agf {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public boolean a;
    public byte b;
    public Object c;

    public static void d(int i, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            if (i2 >= 7) {
                i2 = -1;
                break;
            } else if (d[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    @Override // agf
    public final void a() {
        this.a = true;
    }

    @Override // agf
    public final void b() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.a = false;
    }

    @Override // agf
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.b);
    }

    public final dt4 e(dt4 dt4Var) {
        if (!this.a || !((egi) this.c).h(dt4Var)) {
            return dt4Var;
        }
        ct4 a = dt4Var.a();
        String str = dt4Var.l;
        a.s = sm7.n("application/x-media3-cues");
        a.T = ((egi) this.c).x(dt4Var);
        StringBuilder sb = new StringBuilder();
        sb.append(dt4Var.t);
        sb.append(str != null ? " ".concat(str) : "");
        a.k = sb.toString();
        a.x = Long.MAX_VALUE;
        return new dt4(a);
    }
}
