// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zza {
    public final e a;
    public final long b;
    public final v31 c;
    public final p31 d;
    public final t31 e;
    public final d0b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final yza p;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Runnable, yza] */
    public zza(e eVar, long j) {
        final byte b = 1;
        final byte b2 = 0;
        ?? r2 = new Runnable(this) { // from class: yza
            public final /* synthetic */ zza b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                zza zzaVar = this.b;
                switch (b3) {
                    case 0:
                        zzaVar.a();
                        break;
                    default:
                        if (!zzaVar.n && !zzaVar.o && zzaVar.m) {
                            zzaVar.n = true;
                            sa saVar = zzaVar.i;
                            if (saVar != null) {
                                saVar.a(zzaVar.k);
                            }
                            if (zzaVar.e != null) {
                                zzaVar.c.b();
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
        Context q = e0b.q(eVar);
        p31 p31Var = new p31(q, eVar.getResourceProvider());
        this.d = p31Var;
        p31Var.a.f(R.raw.stars_topup, 32, 32, null);
        d0b d0bVar = new d0b(q, eVar.getResourceProvider());
        this.f = d0bVar;
        d0bVar.b = 3000L;
        int i = brb.xj;
        wqb resourceProvider = eVar.getResourceProvider();
        vpa vpaVar = new vpa((byte) 4);
        vpa vpaVar2 = new vpa((byte) 5);
        int P = asb.P(i, -1, 0, 0.0f, resourceProvider);
        vpaVar2.a(P, d0bVar);
        urb w = asb.w(101, d0bVar);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = vpaVar;
        w.o = vpaVar2;
        w.m = false;
        w.g = P;
        t31 t31Var = new t31(eVar.getResourceProvider(), q, true, false);
        this.e = t31Var;
        t31Var.e(nd6.M0(2131744648, null));
        t31Var.b = new Runnable(this) { // from class: yza
            public final /* synthetic */ zza b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                zza zzaVar = this.b;
                switch (b3) {
                    case 0:
                        zzaVar.a();
                        break;
                    default:
                        if (!zzaVar.n && !zzaVar.o && zzaVar.m) {
                            zzaVar.n = true;
                            sa saVar = zzaVar.i;
                            if (saVar != null) {
                                saVar.a(zzaVar.k);
                            }
                            if (zzaVar.e != null) {
                                zzaVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        t31Var.addView(d0bVar, dve.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        t31Var.e.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(30.0f), hm.L(8.0f));
        p31Var.setButton(t31Var);
        v31 b3 = d41.b0(eVar).b(p31Var, -1);
        this.c = b3;
        b3.s = false;
        b3.k(true);
        b3.w = new Runnable(this) { // from class: yza
            public final /* synthetic */ zza b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                zza zzaVar = this.b;
                switch (b32) {
                    case 0:
                        zzaVar.a();
                        break;
                    default:
                        if (!zzaVar.n && !zzaVar.o && zzaVar.m) {
                            zzaVar.n = true;
                            sa saVar = zzaVar.i;
                            if (saVar != null) {
                                saVar.a(zzaVar.k);
                            }
                            if (zzaVar.e != null) {
                                zzaVar.c.b();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        hm.r(r2);
        hm.d3(r2, 3000L);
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
