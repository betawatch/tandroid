// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zpa extends be9 {
    public final Context c;
    public final p0a d;
    public boolean h;
    public tna s;
    public final /* synthetic */ oqa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kna n = new kna((Object) this, (byte) 4);
    public final we9 r = new we9();
    public final yy5 w = new yy5(new v20(this, 7));
    public final HashSet x = new HashSet();

    public zpa(oqa oqaVar, Context context) {
        this.y = oqaVar;
        this.c = context;
        p0a F1 = oqaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (oqaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        o0a o0aVar;
        if (view instanceof sh3) {
            sh3 sh3Var = (sh3) view;
            long dialogId = sh3Var.getDialogId();
            int i = 0;
            while (true) {
                arrayList = this.f;
                if (i >= arrayList.size()) {
                    o0aVar = null;
                    break;
                } else {
                    if (((o0a) arrayList.get(i)).a == dialogId) {
                        o0aVar = (o0a) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (o0aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(o0aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = o0aVar.a;
            oqa oqaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && oqaVar.F1) {
                    oqaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !oqaVar.F1) {
                    oqaVar.p1(true);
                    t7 t7Var = oqaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = oqaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            oqaVar.n1(hashSet.size(), true);
            boolean z = hashSet.size() > 0;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    o0a o0aVar2 = (o0a) arrayList.get(i2);
                    if (o0aVar2.a != longValue) {
                        i2++;
                    } else if (!o0aVar2.b) {
                        z = false;
                    }
                }
                if (!z) {
                    break;
                }
            }
            t7 t7Var3 = oqaVar.y0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(z ? 8 : 0);
            }
            t7 t7Var4 = oqaVar.z0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(z ? 0 : 8);
            }
            sh3Var.d0(hashSet.contains(Long.valueOf(o0aVar.a)), true);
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

    @Override // ie9
    public final int b() {
        return this.f.size();
    }

    @Override // ie9
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((o0a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override // ie9
    public final int d(int i) {
        return 13;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        if (view instanceof sh3) {
            sh3 sh3Var = (sh3) view;
            ArrayList arrayList = this.f;
            o0a o0aVar = (o0a) arrayList.get(i);
            sh3Var.e0(o0aVar.a, o0aVar.d, o0aVar.c(), false, false);
            sh3Var.s0 = true;
            sh3Var.d0(this.x.contains(Long.valueOf(o0aVar.a)), false);
            sh3Var.s2 = i + 1 < arrayList.size();
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.y;
        int currentAccount = oqaVar.y1.getCurrentAccount();
        nvb nvbVar = oqaVar.I1;
        ypa ypaVar = new ypa(this, this.c, currentAccount, nvbVar);
        ypaVar.setDialogCellDelegate(oqaVar);
        ypaVar.r0 = true;
        qwb.h(svb.d6, nvbVar, ypaVar);
        return new md9(ypaVar);
    }
}
