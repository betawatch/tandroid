// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z31 {
    public static volatile z31[] g = new z31[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public TL_account.connectedBots c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public z31(int i) {
        this.a = i;
    }

    public static z31 a(int i) {
        z31 z31Var;
        z31 z31Var2 = g[i];
        if (z31Var2 != null) {
            return z31Var2;
        }
        synchronized (h[i]) {
            z31Var = g[i];
            if (z31Var == null) {
                z31[] z31VarArr = g;
                z31 z31Var3 = new z31(i);
                z31VarArr[i] = z31Var3;
                z31Var = z31Var3;
            }
        }
        return z31Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(ngc ngcVar) {
        boolean z;
        if (ngcVar != null) {
            this.d.add(ngcVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new ye(this, (byte) 8));
        } else if (z) {
            d();
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                arrayList.clear();
                lq7.f(this.a).k(lq7.b4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((ngc) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
