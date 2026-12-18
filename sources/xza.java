// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xza extends an9 {
    public final Context c;
    public final caa d;
    public boolean h;
    public txa s;
    public final /* synthetic */ m0b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final cla n = new cla(this, 16);
    public final un9 r = new un9();
    public final e66 w = new e66(new j30(this, 7));
    public final HashSet x = new HashSet();

    public xza(m0b m0bVar, Context context) {
        this.y = m0bVar;
        this.c = context;
        caa F1 = m0bVar.i1.getMessagesController().F1();
        this.d = F1;
        if (m0bVar.j0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        baa baaVar;
        if (view instanceof yk3) {
            yk3 yk3Var = (yk3) view;
            long dialogId = yk3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    baaVar = null;
                    break;
                } else {
                    if (((baa) arrayList.get(i)).a == dialogId) {
                        baaVar = (baa) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (baaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(baaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = baaVar.a;
            m0b m0bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && m0bVar.p1) {
                    m0bVar.q1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !m0bVar.p1) {
                    m0bVar.q1(true);
                    t7 t7Var = m0bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = m0bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            m0bVar.o1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    baa baaVar2 = (baa) arrayList.get(i2);
                    if (baaVar2.a != longValue) {
                        i2++;
                    } else if (!baaVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = m0bVar.m0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = m0bVar.n0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            yk3Var.b0(hashSet.contains(Long.valueOf(baaVar.a)), true);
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

    @Override // gn9
    public final int b() {
        return this.f.size();
    }

    @Override // gn9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((baa) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // gn9
    public final int d(int i) {
        return 13;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        if (view instanceof yk3) {
            yk3 yk3Var = (yk3) view;
            ArrayList arrayList = this.f;
            baa baaVar = (baa) arrayList.get(i);
            yk3Var.c0(baaVar.a, baaVar.d, baaVar.c(), false, false);
            yk3Var.v0 = true;
            yk3Var.b0(this.x.contains(Long.valueOf(baaVar.a)), false);
            yk3Var.v2 = i + 1 < arrayList.size();
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.y;
        int currentAccount = m0bVar.i1.getCurrentAccount();
        f6c f6cVar = m0bVar.s1;
        wza wzaVar = new wza(this, this.c, currentAccount, f6cVar);
        wzaVar.setDialogCellDelegate(m0bVar);
        wzaVar.u0 = true;
        m7c.h(j6c.X5, f6cVar, wzaVar);
        return new lm9(wzaVar);
    }
}
