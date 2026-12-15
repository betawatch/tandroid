// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xpa extends rg9 {
    public final /* synthetic */ npa a;
    public final /* synthetic */ opa b;
    public final /* synthetic */ nsa c;

    public xpa(nsa nsaVar, npa npaVar, opa opaVar) {
        this.c = nsaVar;
        this.a = npaVar;
        this.b = opaVar;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        nsa nsaVar = this.c;
        csa[] csaVarArr = nsaVar.w1;
        opa opaVar = this.b;
        npa npaVar = this.a;
        nsaVar.A(npaVar, (ag9) recyclerView, opaVar);
        if (i2 != 0 && ((i4 = nsaVar.n0[0].F) == 0 || i4 == 5)) {
            csaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = npaVar.F) == 0 || nsa.m0(i3))) {
            nsa.q1(npaVar, csaVarArr, true);
        }
        npaVar.h.R0(true);
        if (npaVar.G != null) {
            npaVar.invalidate();
        }
    }
}
