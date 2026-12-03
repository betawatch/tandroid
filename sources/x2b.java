// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x2b {
    public final e a;
    public final long b;
    public final t31 c;
    public final n31 d;
    public final r31 e;
    public final b3b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final w2b p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, w2b] */
    public x2b(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: w2b
            public final /* synthetic */ x2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                x2b x2bVar = this.b;
                switch (b3) {
                    case 0:
                        x2bVar.a();
                        break;
                    default:
                        if (!x2bVar.n && !x2bVar.o && x2bVar.m) {
                            x2bVar.n = true;
                            sa saVar = x2bVar.i;
                            if (saVar != null) {
                                saVar.a(x2bVar.k);
                            }
                            if (x2bVar.e != null) {
                                x2bVar.c.b();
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
        Context q = c3b.q(eVar);
        n31 n31Var = new n31(q, eVar.getResourceProvider());
        this.d = n31Var;
        n31Var.a.f(R.raw.stars_topup, 32, 32, null);
        b3b b3bVar = new b3b(q, eVar.getResourceProvider());
        this.f = b3bVar;
        b3bVar.b = 3000L;
        int i = xtb.xj;
        stb resourceProvider = eVar.getResourceProvider();
        cqa cqaVar = new cqa((byte) 8);
        cqa cqaVar2 = new cqa((byte) 9);
        int P = vub.P(i, -1, 0, 0.0f, resourceProvider);
        cqaVar2.a(P, b3bVar);
        pub w = vub.w(101, b3bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = cqaVar;
        w.o = cqaVar2;
        w.m = false;
        w.g = P;
        r31 r31Var = new r31(eVar.getResourceProvider(), q, true, false);
        this.e = r31Var;
        r31Var.e(pf6.M0(2131744666, null));
        r31Var.b = new Runnable(this) { // from class: w2b
            public final /* synthetic */ x2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                x2b x2bVar = this.b;
                switch (b3) {
                    case 0:
                        x2bVar.a();
                        break;
                    default:
                        if (!x2bVar.n && !x2bVar.o && x2bVar.m) {
                            x2bVar.n = true;
                            sa saVar = x2bVar.i;
                            if (saVar != null) {
                                saVar.a(x2bVar.k);
                            }
                            if (x2bVar.e != null) {
                                x2bVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        r31Var.addView(b3bVar, tye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        r31Var.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
        n31Var.setButton(r31Var);
        t31 b3 = b41.b0(eVar).b(n31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: w2b
            public final /* synthetic */ x2b b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                x2b x2bVar = this.b;
                switch (b32) {
                    case 0:
                        x2bVar.a();
                        break;
                    default:
                        if (!x2bVar.n && !x2bVar.o && x2bVar.m) {
                            x2bVar.n = true;
                            sa saVar = x2bVar.i;
                            if (saVar != null) {
                                saVar.a(x2bVar.k);
                            }
                            if (x2bVar.e != null) {
                                x2bVar.c.b();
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
