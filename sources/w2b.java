// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w2b {
    public final e a;
    public final long b;
    public final t31 c;
    public final n31 d;
    public final r31 e;
    public final a3b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final v2b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, v2b] */
    public w2b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: v2b
            public final /* synthetic */ w2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                w2b w2bVar = this.b;
                switch (b3) {
                    case 0:
                        w2bVar.a();
                        break;
                    default:
                        if (!w2bVar.n && !w2bVar.o && w2bVar.m) {
                            w2bVar.n = true;
                            sa saVar = w2bVar.i;
                            if (saVar != null) {
                                saVar.a(w2bVar.k);
                            }
                            if (w2bVar.e != null) {
                                w2bVar.c.b();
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
        Context q = b3b.q(eVar);
        n31 n31Var = new n31(q, eVar.getResourceProvider());
        this.d = n31Var;
        n31Var.a.f(R.raw.stars_topup, 32, 32, null);
        a3b a3bVar = new a3b(q, eVar.getResourceProvider());
        this.f = a3bVar;
        a3bVar.b = 3000L;
        int i = wtb.xj;
        rtb resourceProvider = eVar.getResourceProvider();
        bqa bqaVar = new bqa((byte) 8);
        bqa bqaVar2 = new bqa((byte) 9);
        int P = uub.P(i, -1, 0, 0.0f, resourceProvider);
        bqaVar2.a(P, a3bVar);
        oub w = uub.w(101, a3bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = bqaVar;
        w.o = bqaVar2;
        w.m = false;
        w.g = P;
        r31 r31Var = new r31(eVar.getResourceProvider(), q, true, false);
        this.e = r31Var;
        r31Var.e(of6.M0(2131744666, null));
        r31Var.b = new Runnable(this) { // from class: v2b
            public final /* synthetic */ w2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                w2b w2bVar = this.b;
                switch (b3) {
                    case 0:
                        w2bVar.a();
                        break;
                    default:
                        if (!w2bVar.n && !w2bVar.o && w2bVar.m) {
                            w2bVar.n = true;
                            sa saVar = w2bVar.i;
                            if (saVar != null) {
                                saVar.a(w2bVar.k);
                            }
                            if (w2bVar.e != null) {
                                w2bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        r31Var.addView(a3bVar, sye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        r31Var.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
        n31Var.setButton(r31Var);
        t31 b3 = b41.b0(eVar).b(n31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: v2b
            public final /* synthetic */ w2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                w2b w2bVar = this.b;
                switch (b32) {
                    case 0:
                        w2bVar.a();
                        break;
                    default:
                        if (!w2bVar.n && !w2bVar.o && w2bVar.m) {
                            w2bVar.n = true;
                            sa saVar = w2bVar.i;
                            if (saVar != null) {
                                saVar.a(w2bVar.k);
                            }
                            if (w2bVar.e != null) {
                                w2bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ol.r(r2);
        ol.e3(r2, 3000L);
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
