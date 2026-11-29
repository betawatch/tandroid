// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y41 {
    public static volatile y41[] g = new y41[4];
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

    public y41(int i) {
        this.a = i;
    }

    public static y41 a(int i) {
        y41 y41Var;
        y41 y41Var2 = g[i];
        if (y41Var2 != null) {
            return y41Var2;
        }
        synchronized (h[i]) {
            y41Var = g[i];
            if (y41Var == null) {
                y41[] y41VarArr = g;
                y41 y41Var3 = new y41(i);
                y41VarArr[i] = y41Var3;
                y41Var = y41Var3;
            }
        }
        return y41Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(rfc rfcVar) {
        boolean z;
        if (rfcVar != null) {
            this.d.add(rfcVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new zf(this, (byte) 8));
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
                op7.f(this.a).k(op7.c4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((rfc) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
