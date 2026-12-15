// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yra extends zf9 {
    public final Context c;
    public final h2a d;
    public boolean h;
    public qpa s;
    public final /* synthetic */ nsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final wea n = new wea(this, 11);
    public final tg9 r = new tg9();
    public final w06 w = new w06(new z20(this, 7));
    public final HashSet x = new HashSet();

    public yra(nsa nsaVar, Context context) {
        this.y = nsaVar;
        this.c = context;
        h2a F1 = nsaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (nsaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        g2a g2aVar;
        if (view instanceof ji3) {
            ji3 ji3Var = (ji3) view;
            long dialogId = ji3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    g2aVar = null;
                    break;
                } else {
                    if (((g2a) arrayList.get(i)).a == dialogId) {
                        g2aVar = (g2a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (g2aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(g2aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = g2aVar.a;
            nsa nsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && nsaVar.F1) {
                    nsaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !nsaVar.F1) {
                    nsaVar.p1(true);
                    t7 t7Var = nsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = nsaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            nsaVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    g2a g2aVar2 = (g2a) arrayList.get(i2);
                    if (g2aVar2.a != longValue) {
                        i2++;
                    } else if (!g2aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = nsaVar.y0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = nsaVar.z0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            ji3Var.c0(hashSet.contains(Long.valueOf(g2aVar.a)), true);
        }
    }

    public final void F(boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(this.d.j);
        if (z) {
            f();
        }
    }

    @Override // fg9
    public final int b() {
        return this.f.size();
    }

    @Override // fg9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((g2a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // fg9
    public final int d(int i) {
        return 13;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        if (view instanceof ji3) {
            ji3 ji3Var = (ji3) view;
            ArrayList arrayList = this.f;
            g2a g2aVar = (g2a) arrayList.get(i);
            ji3Var.d0(g2aVar.a, g2aVar.d, g2aVar.c(), false, false);
            ji3Var.s0 = true;
            ji3Var.c0(this.x.contains(Long.valueOf(g2aVar.a)), false);
            ji3Var.s2 = i + 1 < arrayList.size();
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.y;
        int currentAccount = nsaVar.y1.getCurrentAccount();
        rxb rxbVar = nsaVar.I1;
        xra xraVar = new xra(this, this.c, currentAccount, rxbVar);
        xraVar.setDialogCellDelegate(nsaVar);
        xraVar.r0 = true;
        xyb.h(vxb.X5, rxbVar, xraVar);
        return new kf9(xraVar);
    }
}
