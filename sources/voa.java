// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class voa extends yf9 {
    public final /* synthetic */ loa a;
    public final /* synthetic */ moa b;
    public final /* synthetic */ kra c;

    public voa(kra kraVar, loa loaVar, moa moaVar) {
        this.c = kraVar;
        this.a = loaVar;
        this.b = moaVar;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        kra kraVar = this.c;
        zqa[] zqaVarArr = kraVar.w1;
        moa moaVar = this.b;
        loa loaVar = this.a;
        kraVar.A(loaVar, (hf9) recyclerView, moaVar);
        if (i2 != 0 && ((i4 = kraVar.n0[0].F) == 0 || i4 == 5)) {
            zqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = loaVar.F) == 0 || kra.m0(i3))) {
            kra.q1(loaVar, zqaVarArr, true);
        }
        loaVar.h.Q0(true);
        if (loaVar.G != null) {
            loaVar.invalidate();
        }
    }
}
