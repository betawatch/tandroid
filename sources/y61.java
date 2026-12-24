// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getConnectedBots;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y61 {
    public static volatile y61[] g = new y61[4];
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

    public y61(int i) {
        this.a = i;
    }

    public static y61 a(int i) {
        y61 y61Var;
        y61 y61Var2 = g[i];
        if (y61Var2 != null) {
            return y61Var2;
        }
        synchronized (h[i]) {
            y61Var = g[i];
            if (y61Var == null) {
                y61[] y61VarArr = g;
                y61 y61Var3 = new y61(i);
                y61VarArr[i] = y61Var3;
                y61Var = y61Var3;
            }
        }
        return y61Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(kyc kycVar) {
        boolean z;
        if (kycVar != null) {
            this.d.add(kycVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_account_getConnectedBots(), new ug(this, (byte) 8));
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
                j38.f(this.a).k(j38.h4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((kyc) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
