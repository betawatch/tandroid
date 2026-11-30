// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z0b {
    public final e a;
    public final long b;
    public final w21 c;
    public final q21 d;
    public final u21 e;
    public final d1b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final y0b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, y0b] */
    public z0b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: y0b
            public final /* synthetic */ z0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                z0b z0bVar = this.b;
                switch (b3) {
                    case 0:
                        z0bVar.a();
                        break;
                    default:
                        if (!z0bVar.n && !z0bVar.o && z0bVar.m) {
                            z0bVar.n = true;
                            sa saVar = z0bVar.i;
                            if (saVar != null) {
                                saVar.a(z0bVar.k);
                            }
                            if (z0bVar.e != null) {
                                z0bVar.c.b();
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
        Context q = e1b.q(eVar);
        q21 q21Var = new q21(q, eVar.getResourceProvider());
        this.d = q21Var;
        q21Var.a.f(R.raw.stars_topup, 32, 32, null);
        d1b d1bVar = new d1b(q, eVar.getResourceProvider());
        this.f = d1bVar;
        d1bVar.b = 3000L;
        int i = xrb.xj;
        trb resourceProvider = eVar.getResourceProvider();
        qja qjaVar = new qja((byte) 9);
        qja qjaVar2 = new qja((byte) 10);
        int P = vsb.P(i, -1, 0, 0.0f, resourceProvider);
        qjaVar2.a(P, d1bVar);
        psb w = vsb.w(101, d1bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = qjaVar;
        w.o = qjaVar2;
        w.m = false;
        w.g = P;
        u21 u21Var = new u21(eVar.getResourceProvider(), q, true, false);
        this.e = u21Var;
        u21Var.e(xd6.M0(2131744672, null));
        u21Var.b = new Runnable(this) { // from class: y0b
            public final /* synthetic */ z0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                z0b z0bVar = this.b;
                switch (b3) {
                    case 0:
                        z0bVar.a();
                        break;
                    default:
                        if (!z0bVar.n && !z0bVar.o && z0bVar.m) {
                            z0bVar.n = true;
                            sa saVar = z0bVar.i;
                            if (saVar != null) {
                                saVar.a(z0bVar.k);
                            }
                            if (z0bVar.e != null) {
                                z0bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        u21Var.addView(d1bVar, rwe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u21Var.e.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(30.0f), hl.M(8.0f));
        q21Var.setButton(u21Var);
        w21 b3 = e31.b0(eVar).b(q21Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: y0b
            public final /* synthetic */ z0b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                z0b z0bVar = this.b;
                switch (b32) {
                    case 0:
                        z0bVar.a();
                        break;
                    default:
                        if (!z0bVar.n && !z0bVar.o && z0bVar.m) {
                            z0bVar.n = true;
                            sa saVar = z0bVar.i;
                            if (saVar != null) {
                                saVar.a(z0bVar.k);
                            }
                            if (z0bVar.e != null) {
                                z0bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        hl.r(r2);
        hl.e3(r2, 3000L);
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
