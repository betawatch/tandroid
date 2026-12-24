// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yra extends si9 {
    public final /* synthetic */ qra a;
    public final /* synthetic */ rra b;
    public final /* synthetic */ kua c;

    public yra(kua kuaVar, qra qraVar, rra rraVar) {
        this.c = kuaVar;
        this.a = qraVar;
        this.b = rraVar;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.R0 = i != 0;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        kua kuaVar = this.c;
        zta[] ztaVarArr = kuaVar.f1;
        rra rraVar = this.b;
        qra qraVar = this.a;
        kuaVar.A(qraVar, (bi9) recyclerView, rraVar);
        if (i2 != 0 && ((i4 = kuaVar.V[0].y) == 0 || i4 == 5)) {
            ztaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = qraVar.y) == 0 || kua.m0(i3))) {
            kua.s1(qraVar, ztaVarArr, true);
        }
        qraVar.h.S0(true);
        if (qraVar.E != null) {
            qraVar.invalidate();
        }
    }
}
