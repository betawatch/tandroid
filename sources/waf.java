// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class waf {
    public final Activity a;
    public final int b;
    public final xv4 c;
    public final String d;
    public final dbd e;
    public final ule f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final k2d k;
    public boolean l;
    public raf m;
    public jaf n;
    public v41 o;
    public boolean p;

    public waf(Activity activity, int i, xv4 xv4Var, String str, dbd dbdVar, ule uleVar) {
        this.a = activity;
        this.b = i;
        this.c = xv4Var;
        this.d = str;
        this.e = dbdVar;
        this.f = uleVar;
        ukc ukcVar = dbdVar.assigned_to;
        this.j = ukcVar == null ? 0L : gj3.n(ukcVar);
        mk7 w1 = mk7.w1(i);
        ArrayList arrayList = w1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            g0c g0cVar = (g0c) obj;
            if (gj3.y(g0cVar.id)) {
                b(w1.O0(Long.valueOf(-g0cVar.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            bxb O0 = w1.O0(Long.valueOf(-j));
            if (O0 == null || this.g.contains(O0) || this.h.contains(O0)) {
                return;
            }
            (qe2.V(O0) ? this.g : this.h).add(0, O0);
            return;
        }
        if (j <= 0 || j == t9f.h(i).e()) {
            return;
        }
        k2d b2 = w1.b2(Long.valueOf(this.j));
        if (b2 == null || !b2.bot) {
            this.k = b2;
        } else {
            this.i.add(b2);
        }
    }

    public final void a(zzf zzfVar) {
        ArrayList arrayList = (ArrayList) zzfVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(mk7.w1(this.b).O0(Long.valueOf(((bxb) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) zzfVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            k2d k2dVar = (k2d) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                z |= ((k2d) obj3).id == k2dVar.id;
            }
            if (!z) {
                arrayList3.add(k2dVar);
            }
        }
    }

    public final void b(bxb bxbVar) {
        if (bxbVar == null || !qe2.T(bxbVar) || qe2.r0(bxbVar) || !qe2.t0(bxbVar) || qe2.p0(bxbVar)) {
            return;
        }
        if (bxbVar.creator || bxbVar.admin_rights != null) {
            ArrayList arrayList = qe2.V(bxbVar) ? this.g : this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((bxb) obj).id == bxbVar.id) {
                    return;
                }
            }
            arrayList.add(bxbVar);
        }
    }
}
