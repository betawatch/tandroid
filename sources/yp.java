// default package

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class yp {
    public Object a;
    public Object b;

    public yp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        uk ukVar = (uk) this.a;
        if (ukVar != null) {
            try {
                ((bq) this.b).e.unregisterReceiver(ukVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof vpb)) {
            return menuItem;
        }
        vpb vpbVar = (vpb) menuItem;
        lva lvaVar = (lva) this.b;
        if (lvaVar == null) {
            lvaVar = new lva(0);
            this.b = lvaVar;
        }
        MenuItem menuItem2 = (MenuItem) lvaVar.get(vpbVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        s87 s87Var = new s87((Context) this.a, vpbVar);
        ((lva) this.b).put(vpbVar, s87Var);
        return s87Var;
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
        uk ukVar = (uk) this.a;
        if (ukVar == null) {
            ukVar = new uk(this, (byte) 1);
            this.a = ukVar;
        }
        ((bq) this.b).e.registerReceiver(ukVar, d);
    }

    public yp(Context context) {
        this.a = context;
    }

    public yp(bq bqVar) {
        this.b = bqVar;
    }
}
