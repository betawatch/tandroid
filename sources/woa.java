// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class woa extends ag9 {
    public final /* synthetic */ ooa a;
    public final /* synthetic */ poa b;
    public final /* synthetic */ uqa c;

    public woa(uqa uqaVar, ooa ooaVar, poa poaVar) {
        this.c = uqaVar;
        this.a = ooaVar;
        this.b = poaVar;
    }

    @Override // ag9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        uqa uqaVar = this.c;
        kqa[] kqaVarArr = uqaVar.i1;
        poa poaVar = this.b;
        ooa ooaVar = this.a;
        uqaVar.A(ooaVar, (kf9) recyclerView, poaVar);
        if (i2 != 0 && ((i4 = uqaVar.b0[0].y) == 0 || i4 == 5)) {
            kqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = ooaVar.y) == 0 || uqa.n0(i3))) {
            uqa.t1(ooaVar, kqaVarArr, true);
        }
        ooaVar.h.S0(true);
        if (ooaVar.H != null) {
            ooaVar.invalidate();
        }
    }
}
