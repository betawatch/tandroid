// default package

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yo {
    public Object a;
    public Object b;

    public yo() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        ak akVar = (ak) this.a;
        if (akVar != null) {
            try {
                ((bp) this.b).e.unregisterReceiver(akVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof rjb)) {
            return menuItem;
        }
        rjb rjbVar = (rjb) menuItem;
        npa npaVar = (npa) this.b;
        if (npaVar == null) {
            npaVar = new npa(0);
            this.b = npaVar;
        }
        MenuItem menuItem2 = (MenuItem) npaVar.get(rjbVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        t47 t47Var = new t47((Context) this.a, rjbVar);
        ((npa) this.b).put(rjbVar, t47Var);
        return t47Var;
    }

    public final int g(int i, int i2) {
        int i3 = i(i);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = i(i6);
            i4 += i7;
            if (i4 == i2) {
                i5++;
                i4 = 0;
            } else if (i4 > i2) {
                i5++;
                i4 = i7;
            }
        }
        return i4 + i3 > i2 ? i5 + 1 : i5;
    }

    public int h(int i, int i2) {
        int i3 = i(i);
        if (i3 != i2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i(i5);
                i4 += i6;
                if (i4 == i2) {
                    i4 = 0;
                } else if (i4 > i2) {
                    i4 = i6;
                }
            }
            if (i3 + i4 <= i2) {
                return i4;
            }
        }
        return 0;
    }

    public abstract int i(int i);

    public final void j() {
        ((SparseIntArray) this.a).clear();
    }

    public abstract void k();

    public final void l() {
        c();
        IntentFilter d = d();
        if (d.countActions() == 0) {
            return;
        }
        ak akVar = (ak) this.a;
        if (akVar == null) {
            akVar = new ak(this, (byte) 1);
            this.a = akVar;
        }
        ((bp) this.b).e.registerReceiver(akVar, d);
    }

    public yo(Context context) {
        this.a = context;
    }

    public yo(bp bpVar) {
        this.b = bpVar;
    }
}
