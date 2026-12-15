// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y6b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final c7b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final x6b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, x6b] */
    public y6b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: x6b
            public final /* synthetic */ y6b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                y6b y6bVar = this.b;
                switch (b3) {
                    case 0:
                        y6bVar.a();
                        break;
                    default:
                        if (!y6bVar.n && !y6bVar.o && y6bVar.m) {
                            y6bVar.n = true;
                            va vaVar = y6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(y6bVar.k);
                            }
                            if (y6bVar.e != null) {
                                y6bVar.c.b();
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
        Context q = d7b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(R.raw.stars_topup, 32, 32, null);
        c7b c7bVar = new c7b(q, eVar.getResourceProvider());
        this.f = c7bVar;
        c7bVar.b = 3000L;
        int i = cyb.pj;
        yxb resourceProvider = eVar.getResourceProvider();
        jja jjaVar = new jja((byte) 15);
        jja jjaVar2 = new jja((byte) 16);
        int P = ezb.P(i, -1, 0, 0.0f, resourceProvider);
        jjaVar2.e(P, c7bVar);
        yyb w = ezb.w(101, c7bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = jjaVar;
        w.o = jjaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(hi6.M0(2131744583, null));
        c41Var.b = new Runnable(this) { // from class: x6b
            public final /* synthetic */ y6b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                y6b y6bVar = this.b;
                switch (b3) {
                    case 0:
                        y6bVar.a();
                        break;
                    default:
                        if (!y6bVar.n && !y6bVar.o && y6bVar.m) {
                            y6bVar.n = true;
                            va vaVar = y6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(y6bVar.k);
                            }
                            if (y6bVar.e != null) {
                                y6bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        c41Var.addView(c7bVar, h3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b3 = m41.b0(eVar).b(y31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: x6b
            public final /* synthetic */ y6b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                y6b y6bVar = this.b;
                switch (b32) {
                    case 0:
                        y6bVar.a();
                        break;
                    default:
                        if (!y6bVar.n && !y6bVar.o && y6bVar.m) {
                            y6bVar.n = true;
                            va vaVar = y6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(y6bVar.k);
                            }
                            if (y6bVar.e != null) {
                                y6bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        bm.r(r2);
        bm.g3(r2, 3000L);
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
