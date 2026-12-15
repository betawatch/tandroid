// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wqa extends t06 {
    public qpa e;
    public final /* synthetic */ nsa f;

    public wqa(nsa nsaVar) {
        this.f = nsaVar;
    }

    @Override // t06
    public final void a(RecyclerView recyclerView, bh9 bh9Var) {
        super.a(recyclerView, bh9Var);
        bh9Var.a.setPressed(false);
    }

    @Override // t06
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        fg9 adapter = recyclerView.getAdapter();
        ksa ksaVar = adapter instanceof ksa ? (ksa) adapter : null;
        if (!l() || ksaVar == null || !ksaVar.M(bh9Var.b())) {
            return t06.m(0, 0);
        }
        gra graVar = this.f.n0[0];
        qpa qpaVar = graVar != null ? graVar.h : null;
        this.e = qpaVar;
        if (qpaVar != null) {
            qpaVar.setItemAnimator(graVar.d);
        }
        return t06.m(15, 0);
    }

    @Override // t06
    public final boolean l() {
        nsa nsaVar = this.f;
        if (nsaVar.F1) {
            return true;
        }
        mpa mpaVar = nsaVar.c0;
        return mpaVar != null && mpaVar.f;
    }

    @Override // t06
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        rfb rfbVar;
        ArrayList arrayList;
        fg9 adapter = recyclerView.getAdapter();
        ksa ksaVar = adapter instanceof ksa ? (ksa) adapter : null;
        if (ksaVar == null || !ksaVar.M(bh9Var.b()) || !ksaVar.M(bh9Var2.b())) {
            return false;
        }
        int b = bh9Var.b();
        int b2 = bh9Var2.b();
        ArrayList arrayList2 = ksaVar.E;
        if (!ksaVar.h && (rfbVar = ksaVar.s) != null && b >= 0 && b < rfbVar.i.size() && b2 >= 0 && b2 < ksaVar.s.i.size()) {
            if ((ksaVar.s instanceof lfb) || ksaVar.n > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < ksaVar.s.i.size(); i++) {
                    arrayList.add(Integer.valueOf(((xa7) ksaVar.s.i.get(i)).f1()));
                }
            } else {
                arrayList = new ArrayList(ksaVar.s.g);
            }
            if (!ksaVar.F) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                ksaVar.F = true;
            }
            xa7 xa7Var = (xa7) ksaVar.s.i.get(b);
            arrayList.remove(Integer.valueOf(xa7Var.f1()));
            arrayList.add(Utilities.j(b2, arrayList.size(), 0), Integer.valueOf(xa7Var.f1()));
            ksaVar.s.C(arrayList, false);
            ksaVar.j(b, b2);
        }
        return true;
    }

    @Override // t06
    public final void q(bh9 bh9Var, int i) {
        rfb rfbVar;
        ArrayList arrayList;
        qpa qpaVar = this.e;
        if (qpaVar != null && bh9Var != null) {
            qpaVar.i1(false);
        }
        qpa qpaVar2 = this.e;
        if (i != 0) {
            if (qpaVar2 != null) {
                qpaVar2.O0(false);
            }
            if (bh9Var != null) {
                bh9Var.a.setPressed(true);
                return;
            }
            return;
        }
        if (qpaVar2 != null && (qpaVar2.getAdapter() instanceof ksa)) {
            ksa ksaVar = (ksa) this.e.getAdapter();
            ArrayList arrayList2 = ksaVar.E;
            if (!ksaVar.h && (rfbVar = ksaVar.s) != null && ksaVar.F) {
                if (ksaVar.y) {
                    ksaVar.F = false;
                } else {
                    if ((rfbVar instanceof lfb) || ksaVar.n > 0) {
                        arrayList = new ArrayList();
                        for (int i2 = 0; i2 < ksaVar.s.i.size(); i2++) {
                            arrayList.add(Integer.valueOf(((xa7) ksaVar.s.i.get(i2)).f1()));
                        }
                    } else {
                        arrayList = rfbVar.g;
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
                        ksaVar.s.C(arrayList, true);
                    }
                    ksaVar.F = false;
                }
            }
        }
        qpa qpaVar3 = this.e;
        if (qpaVar3 != null) {
            qpaVar3.setItemAnimator(null);
        }
    }

    @Override // t06
    public final void r(bh9 bh9Var) {
    }
}
