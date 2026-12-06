// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zoa extends vy5 {
    public tna e;
    public final /* synthetic */ oqa f;

    public zoa(oqa oqaVar) {
        this.f = oqaVar;
    }

    @Override // vy5
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        super.a(recyclerView, ef9Var);
        ef9Var.a.setPressed(false);
    }

    @Override // vy5
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        ie9 adapter = recyclerView.getAdapter();
        lqa lqaVar = adapter instanceof lqa ? (lqa) adapter : null;
        if (!l() || lqaVar == null || !lqaVar.M(ef9Var.b())) {
            return vy5.m(0, 0);
        }
        jpa jpaVar = this.f.n0[0];
        tna tnaVar = jpaVar != null ? jpaVar.h : null;
        this.e = tnaVar;
        if (tnaVar != null) {
            tnaVar.setItemAnimator(jpaVar.d);
        }
        return vy5.m(15, 0);
    }

    @Override // vy5
    public final boolean l() {
        oqa oqaVar = this.f;
        if (oqaVar.F1) {
            return true;
        }
        pna pnaVar = oqaVar.c0;
        return pnaVar != null && pnaVar.f;
    }

    @Override // vy5
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        odb odbVar;
        ArrayList arrayList;
        ie9 adapter = recyclerView.getAdapter();
        lqa lqaVar = adapter instanceof lqa ? (lqa) adapter : null;
        if (lqaVar == null || !lqaVar.M(ef9Var.b()) || !lqaVar.M(ef9Var2.b())) {
            return false;
        }
        int b = ef9Var.b();
        int b2 = ef9Var2.b();
        ArrayList arrayList2 = lqaVar.E;
        if (!lqaVar.h && (odbVar = lqaVar.s) != null && b >= 0 && b < odbVar.i.size() && b2 >= 0 && b2 < lqaVar.s.i.size()) {
            if ((lqaVar.s instanceof idb) || lqaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < lqaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((k97) lqaVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(lqaVar.s.g);
            }
            if (!lqaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                lqaVar.F = true;
            }
            k97 k97Var = (k97) lqaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(k97Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(k97Var.f1()));
            lqaVar.s.C(arrayList, false);
            lqaVar.j(b, b2);
        }
        return true;
    }

    @Override // vy5
    public final void q(ef9 ef9Var, int i) {
        odb odbVar;
        ArrayList arrayList;
        tna tnaVar = this.e;
        if (tnaVar != null && ef9Var != null) {
            tnaVar.i1(false);
        }
        tna tnaVar2 = this.e;
        if (i != 0) {
            if (tnaVar2 != null) {
                tnaVar2.N0(false);
            }
            if (ef9Var != null) {
                ef9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (tnaVar2 != null && (tnaVar2.getAdapter() instanceof lqa)) {
            lqa lqaVar = (lqa) this.e.getAdapter();
            ArrayList arrayList2 = lqaVar.E;
            if (!lqaVar.h && (odbVar = lqaVar.s) != null && lqaVar.F) {
                if (lqaVar.y) {
                    lqaVar.F = false;
                } else {
                    if ((odbVar instanceof idb) || lqaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < lqaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((k97) lqaVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = odbVar.g;
                    }
                    boolean z = arrayList2.size() != arrayList.size();
                    if (!z) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if (arrayList2.get(i3) != arrayList.get(i3)) {
                                z = true;
                                break;
                            }
                            i3++;
                        }
                    }
                    if (z) {
                        lqaVar.s.C(arrayList, true);
                    }
                    lqaVar.F = false;
                }
            }
        }
        tna tnaVar3 = this.e;
        if (tnaVar3 != null) {
            tnaVar3.setItemAnimator(null);
        }
    }

    @Override // vy5
    public final void r(ef9 ef9Var) {
    }
}
