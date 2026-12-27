// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vmb extends b76 {
    public int f;
    public final /* synthetic */ cnb g;

    public vmb(cnb cnbVar) {
        this.g = cnbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        int i = qo9Var.f;
        if (i == 3 || i != qo9Var2.f) {
            return false;
        }
        cnb cnbVar = this.g;
        if (cnbVar.L1 == null) {
            return false;
        }
        int b = qo9Var.b();
        int b2 = qo9Var2.b();
        cnbVar.L1.documents.add(b2, cnbVar.L1.documents.remove(b));
        cnbVar.m1.j(b, b2);
        this.f = b2;
        return true;
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        cnb cnbVar = this.g;
        if (i != 0 || cnbVar.o1 == null || this.f <= 0) {
            if (i == 2) {
                cnbVar.o1 = ((glb) qo9Var.a).getSticker();
            }
        } else {
            jgd jgdVar = new jgd();
            jgdVar.position = this.f;
            jgdVar.sticker = c57.d0(cnbVar.o1, "").document;
            this.f = -1;
            cnbVar.o1 = null;
        }
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
    }

    @Override // z66
    public final void p(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2, int i, int i2, int i3) {
    }
}
