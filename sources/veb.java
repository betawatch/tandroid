// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class veb {
    public final e a;
    public final long b;
    public final w41 c;
    public final q41 d;
    public final u41 e;
    public final zeb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final ueb p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, ueb] */
    public veb(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: ueb
            public final /* synthetic */ veb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                veb vebVar = this.b;
                switch (b3) {
                    case 0:
                        vebVar.a();
                        break;
                    default:
                        if (!vebVar.n && !vebVar.o && vebVar.m) {
                            vebVar.n = true;
                            va vaVar = vebVar.i;
                            if (vaVar != null) {
                                vaVar.a(vebVar.k);
                            }
                            if (vebVar.e != null) {
                                vebVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.p = r2;
        this.a = eVar;
        this.b = j;
        Context q = afb.q(eVar);
        q41 q41Var = new q41(q, eVar.getResourceProvider());
        this.d = q41Var;
        q41Var.a.f(R.raw.stars_topup, 32, 32, null);
        zeb zebVar = new zeb(q, eVar.getResourceProvider());
        this.f = zebVar;
        zebVar.b = 3000L;
        int i = j6c.pj;
        f6c resourceProvider = eVar.getResourceProvider();
        ffa ffaVar = new ffa((byte) 20);
        ffa ffaVar2 = new ffa((byte) 21);
        int P = m7c.P(i, -1, 0, 0.0f, resourceProvider);
        ffaVar2.d(P, zebVar);
        g7c w = m7c.w(101, zebVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = ffaVar;
        w.o = ffaVar2;
        w.m = false;
        w.g = P;
        u41 u41Var = new u41(eVar.getResourceProvider(), q, true, false);
        this.e = u41Var;
        u41Var.e(on6.M0(2131744547, null));
        u41Var.b = new Runnable(this) { // from class: ueb
            public final /* synthetic */ veb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                veb vebVar = this.b;
                switch (b3) {
                    case 0:
                        vebVar.a();
                        break;
                    default:
                        if (!vebVar.n && !vebVar.o && vebVar.m) {
                            vebVar.n = true;
                            va vaVar = vebVar.i;
                            if (vaVar != null) {
                                vaVar.a(vebVar.k);
                            }
                            if (vebVar.e != null) {
                                vebVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        u41Var.addView(zebVar, zdf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u41Var.e.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(30.0f), cm.M(8.0f));
        q41Var.setButton(u41Var);
        w41 b3 = d51.b0(eVar).b(q41Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: ueb
            public final /* synthetic */ veb b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                veb vebVar = this.b;
                switch (b32) {
                    case 0:
                        vebVar.a();
                        break;
                    default:
                        if (!vebVar.n && !vebVar.o && vebVar.m) {
                            vebVar.n = true;
                            va vaVar = vebVar.i;
                            if (vaVar != null) {
                                vaVar.a(vebVar.k);
                            }
                            if (vebVar.e != null) {
                                vebVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        cm.r(r2);
        cm.g3(r2, 3000L);
    }

    public final void a() {
        if (this.n || this.o) {
            return;
        }
        this.o = true;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        if (this.e != null) {
            this.c.b();
        }
    }
}
