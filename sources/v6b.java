// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v6b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final z6b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final u6b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, u6b] */
    public v6b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: u6b
            public final /* synthetic */ v6b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                v6b v6bVar = this.b;
                switch (b3) {
                    case 0:
                        v6bVar.a();
                        break;
                    default:
                        if (!v6bVar.n && !v6bVar.o && v6bVar.m) {
                            v6bVar.n = true;
                            va vaVar = v6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(v6bVar.k);
                            }
                            if (v6bVar.e != null) {
                                v6bVar.c.b();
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
        Context q = a7b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(R.raw.stars_topup, 32, 32, null);
        z6b z6bVar = new z6b(q, eVar.getResourceProvider());
        this.f = z6bVar;
        z6bVar.b = 3000L;
        int i = vxb.pj;
        rxb resourceProvider = eVar.getResourceProvider();
        gja gjaVar = new gja((byte) 15);
        gja gjaVar2 = new gja((byte) 16);
        int P = xyb.P(i, -1, 0, 0.0f, resourceProvider);
        gjaVar2.e(P, z6bVar);
        ryb w = xyb.w(101, z6bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = gjaVar;
        w.o = gjaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(fi6.M0(2131744583, null));
        c41Var.b = new Runnable(this) { // from class: u6b
            public final /* synthetic */ v6b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                v6b v6bVar = this.b;
                switch (b3) {
                    case 0:
                        v6bVar.a();
                        break;
                    default:
                        if (!v6bVar.n && !v6bVar.o && v6bVar.m) {
                            v6bVar.n = true;
                            va vaVar = v6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(v6bVar.k);
                            }
                            if (v6bVar.e != null) {
                                v6bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        c41Var.addView(z6bVar, x2f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b3 = m41.b0(eVar).b(y31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: u6b
            public final /* synthetic */ v6b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                v6b v6bVar = this.b;
                switch (b32) {
                    case 0:
                        v6bVar.a();
                        break;
                    default:
                        if (!v6bVar.n && !v6bVar.o && v6bVar.m) {
                            v6bVar.n = true;
                            va vaVar = v6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(v6bVar.k);
                            }
                            if (v6bVar.e != null) {
                                v6bVar.c.b();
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
