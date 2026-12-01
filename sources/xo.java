// default package

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class xo {
    public Object a;
    public Object b;

    public xo() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        zj zjVar = (zj) this.a;
        if (zjVar != null) {
            try {
                ((ap) this.b).e.unregisterReceiver(zjVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (!(menuItem instanceof wkb)) {
            return menuItem;
        }
        wkb wkbVar = (wkb) menuItem;
        uqa uqaVar = (uqa) this.b;
        if (uqaVar == null) {
            uqaVar = new uqa(0);
            this.b = uqaVar;
        }
        MenuItem menuItem2 = (MenuItem) uqaVar.get(wkbVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        s57 s57Var = new s57((Context) this.a, wkbVar);
        ((uqa) this.b).put(wkbVar, s57Var);
        return s57Var;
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
        zj zjVar = (zj) this.a;
        if (zjVar == null) {
            zjVar = new zj(this, (byte) 1);
            this.a = zjVar;
        }
        ((ap) this.b).e.registerReceiver(zjVar, d);
    }

    public xo(Context context) {
        this.a = context;
    }

    public xo(ap apVar) {
        this.b = apVar;
    }
}
