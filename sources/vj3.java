// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vj3 extends ma {
    public final boolean d;
    public final /* synthetic */ ql3 e;

    public vj3(ql3 ql3Var, boolean z) {
        this.e = ql3Var;
        this.d = z;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // of9
    public final int b() {
        boolean z = this.d;
        ql3 ql3Var = this.e;
        return (z ? ql3Var.H : ql3Var.y).size();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        yj3 yj3Var = (yj3) kg9Var.a;
        yj3Var.b = i;
        boolean z = this.d;
        ql3 ql3Var = this.e;
        if (z) {
            yj3Var.setDialogId(((wj3) ql3Var.H.get(i)).c);
        } else {
            yj3Var.setDialogId(((wj3) ql3Var.y.get(i)).c);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        yj3 yj3Var = new yj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        yj3Var.R = z;
        if (z) {
            yj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ue9(yj3Var);
    }
}
