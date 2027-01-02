// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vd7 extends z79 implements fq7 {
    public b3b H;
    public final Context c;
    public final ku1 f;
    public int h;
    public int n;
    public final ave s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = yhf.w0;
    public final ht6 I = new ht6(this, 11);

    public vd7(Context context, ku1 ku1Var, ave aveVar, int i, boolean z) {
        this.s = aveVar;
        this.c = context;
        this.f = ku1Var;
        this.w = i;
        this.x = z;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 0 || i == 2;
    }

    public final Object E(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return arrayList.get(i);
        }
        return null;
    }

    @Override // d89
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // d89
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.G5 && objArr[0] == this.H) {
            f();
        }
    }

    @Override // d89
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? ut6.e0(i2).c1 : ug5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            n57 n57Var = (n57) arrayList2.get(i4);
            if ((!n57Var.L2() || n57Var.W2) && !hashSet.contains(Integer.valueOf(n57Var.j1()))) {
                arrayList.add(n57Var);
                hashSet.add(Integer.valueOf(n57Var.j1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!ug5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(ug5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!ut6.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(ut6.e0(i2).l0() - this.h, 3, 0);
            }
            this.n = i3;
        }
        int b2 = b();
        if (b >= b2) {
            super.f();
            return;
        }
        if (i5 > 0) {
            m(b - i5, i5);
        }
        p(b, b2 - b);
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        boolean z;
        int i2;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((ud7) view).a(this.H);
                return;
            }
            return;
        }
        fg3 fg3Var = (fg3) view;
        fg3Var.w2 = true;
        n57 n57Var = (n57) E(i);
        long E0 = n57.E0(n57Var.k);
        int i4 = n57Var.k.date;
        if (this.x) {
            fg3Var.u0 = true;
            long X1 = n57Var.X1();
            a9c a9cVar = n57Var.k;
            cec cecVar = a9cVar.fwd_from;
            if (cecVar != null) {
                i2 = cecVar.date;
                if (i2 == 0) {
                    int i5 = cecVar.saved_date;
                    if (i5 != 0) {
                        i2 = i5;
                    }
                }
                z = false;
                E0 = X1;
            }
            i2 = a9cVar.date;
            z = false;
            E0 = X1;
        } else {
            if (n57Var.c4() || lc2.o0(this.r, E0)) {
                E0 = n57Var.d1();
            }
            z = true;
            i2 = i4;
        }
        fg3Var.Z(E0, n57Var, i2, z, false);
        fg3Var.setDialogCellDelegate(new sd7(this));
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View fg3Var;
        Context context = this.c;
        if (i != 0) {
            ave aveVar = this.s;
            if (i != 1) {
                fg3Var = i != 2 ? null : new ud7(context, aveVar);
            } else {
                fl4 fl4Var = new fl4(context, aveVar);
                fl4Var.setIsSingleCell(true);
                fl4Var.setViewType(7);
                fg3Var = fl4Var;
            }
        } else {
            fg3Var = new fg3(null, context, true, this.r, this.s);
        }
        return tm6.k(fg3Var, fg3Var, -1, -2);
    }
}
