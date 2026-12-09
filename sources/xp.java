// default package

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class xp {
    public Object a;
    public Object b;

    public xp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        uk ukVar = (uk) this.a;
        if (ukVar != null) {
            try {
                ((aq) this.b).e.unregisterReceiver(ukVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof hob)) {
            return menuItem;
        }
        hob hobVar = (hob) menuItem;
        hua huaVar = (hua) this.b;
        if (huaVar == null) {
            huaVar = new hua(0);
            this.b = huaVar;
        }
        MenuItem menuItem2 = (MenuItem) huaVar.get(hobVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        g87 g87Var = new g87((Context) this.a, hobVar);
        ((hua) this.b).put(hobVar, g87Var);
        return g87Var;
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
        ((aq) this.b).e.registerReceiver(ukVar, d);
    }

    public xp(Context context) {
        this.a = context;
    }

    public xp(aq aqVar) {
        this.b = aqVar;
    }
}
