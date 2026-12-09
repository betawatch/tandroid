// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vqa extends gf9 {
    public final Context c;
    public final k1a d;
    public boolean h;
    public ooa s;
    public final /* synthetic */ kra y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final jea n = new jea(this, 10);
    public final ag9 r = new ag9();
    public final c06 w = new c06(new a30(this, 7));
    public final HashSet x = new HashSet();

    public vqa(kra kraVar, Context context) {
        this.y = kraVar;
        this.c = context;
        k1a F1 = kraVar.y1.getMessagesController().F1();
        this.d = F1;
        if (kraVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        j1a j1aVar;
        if (view instanceof yh3) {
            yh3 yh3Var = (yh3) view;
            long dialogId = yh3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    j1aVar = null;
                    break;
                } else {
                    if (((j1a) arrayList.get(i)).a == dialogId) {
                        j1aVar = (j1a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (j1aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(j1aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = j1aVar.a;
            kra kraVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && kraVar.F1) {
                    kraVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !kraVar.F1) {
                    kraVar.p1(true);
                    t7 t7Var = kraVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = kraVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            kraVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    j1a j1aVar2 = (j1a) arrayList.get(i2);
                    if (j1aVar2.a != longValue) {
                        i2++;
                    } else if (!j1aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = kraVar.y0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = kraVar.z0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            yh3Var.c0(hashSet.contains(Long.valueOf(j1aVar.a)), true);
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

    @Override // mf9
    public final int b() {
        return this.f.size();
    }

    @Override // mf9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((j1a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // mf9
    public final int d(int i) {
        return 13;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        if (view instanceof yh3) {
            yh3 yh3Var = (yh3) view;
            ArrayList arrayList = this.f;
            j1a j1aVar = (j1a) arrayList.get(i);
            yh3Var.d0(j1aVar.a, j1aVar.d, j1aVar.c(), false, false);
            yh3Var.s0 = true;
            yh3Var.c0(this.x.contains(Long.valueOf(j1aVar.a)), false);
            yh3Var.s2 = i + 1 < arrayList.size();
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.y;
        int currentAccount = kraVar.y1.getCurrentAccount();
        iwb iwbVar = kraVar.I1;
        uqa uqaVar = new uqa(this, this.c, currentAccount, iwbVar);
        uqaVar.setDialogCellDelegate(kraVar);
        uqaVar.r0 = true;
        lxb.h(nwb.d6, iwbVar, uqaVar);
        return new re9(uqaVar);
    }
}
