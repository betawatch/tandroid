// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vl3 extends oa {
    public final boolean d;
    public final /* synthetic */ qn3 e;

    public vl3(qn3 qn3Var, boolean z) {
        this.e = qn3Var;
        this.d = z;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // gn9
    public final int b() {
        boolean z = this.d;
        qn3 qn3Var = this.e;
        return (z ? qn3Var.H : qn3Var.y).size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        yl3 yl3Var = (yl3) co9Var.a;
        yl3Var.b = i;
        boolean z = this.d;
        qn3 qn3Var = this.e;
        if (z) {
            yl3Var.setDialogId(((wl3) qn3Var.H.get(i)).c);
        } else {
            yl3Var.setDialogId(((wl3) qn3Var.y.get(i)).c);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        yl3 yl3Var = new yl3(this.e, viewGroup.getContext());
        boolean z = this.d;
        yl3Var.R = z;
        if (z) {
            yl3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new lm9(yl3Var);
    }
}
