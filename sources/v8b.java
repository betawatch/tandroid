// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class v8b {
    public final e a;
    public final long b;
    public final b41 c;
    public final v31 d;
    public final z31 e;
    public final z8b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final u8b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, u8b] */
    public v8b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: u8b
            public final /* synthetic */ v8b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                v8b v8bVar = this.b;
                switch (b3) {
                    case 0:
                        v8bVar.a();
                        break;
                    default:
                        if (!v8bVar.n && !v8bVar.o && v8bVar.m) {
                            v8bVar.n = true;
                            va vaVar = v8bVar.i;
                            if (vaVar != null) {
                                vaVar.a(v8bVar.k);
                            }
                            if (v8bVar.e != null) {
                                v8bVar.c.b();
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
        Context q = a9b.q(eVar);
        v31 v31Var = new v31(q, eVar.getResourceProvider());
        this.d = v31Var;
        v31Var.a.f(R.raw.stars_topup, 32, 32, null);
        z8b z8bVar = new z8b(q, eVar.getResourceProvider());
        this.f = z8bVar;
        z8bVar.b = 3000L;
        int i = p0c.pj;
        k0c resourceProvider = eVar.getResourceProvider();
        ila ilaVar = new ila((byte) 15);
        ila ilaVar2 = new ila((byte) 16);
        int P = r1c.P(i, -1, 0, 0.0f, resourceProvider);
        ilaVar2.d(P, z8bVar);
        l1c w = r1c.w(101, z8bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = ilaVar;
        w.o = ilaVar2;
        w.m = false;
        w.g = P;
        z31 z31Var = new z31(eVar.getResourceProvider(), q, true, false);
        this.e = z31Var;
        z31Var.e(wi6.M0(2131744504, null));
        z31Var.b = new Runnable(this) { // from class: u8b
            public final /* synthetic */ v8b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                v8b v8bVar = this.b;
                switch (b3) {
                    case 0:
                        v8bVar.a();
                        break;
                    default:
                        if (!v8bVar.n && !v8bVar.o && v8bVar.m) {
                            v8bVar.n = true;
                            va vaVar = v8bVar.i;
                            if (vaVar != null) {
                                vaVar.a(v8bVar.k);
                            }
                            if (v8bVar.e != null) {
                                v8bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        z31Var.addView(z8bVar, n6f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        z31Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        v31Var.setButton(z31Var);
        b41 b3 = j41.b0(eVar).b(v31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: u8b
            public final /* synthetic */ v8b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                v8b v8bVar = this.b;
                switch (b32) {
                    case 0:
                        v8bVar.a();
                        break;
                    default:
                        if (!v8bVar.n && !v8bVar.o && v8bVar.m) {
                            v8bVar.n = true;
                            va vaVar = v8bVar.i;
                            if (vaVar != null) {
                                vaVar.a(v8bVar.k);
                            }
                            if (v8bVar.e != null) {
                                v8bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        bm.r(r2);
        bm.h3(r2, 3000L);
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
