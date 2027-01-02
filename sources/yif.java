// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yif {
    public final Activity a;
    public final int b;
    public final pr4 c;
    public final String d;
    public final kjd e;
    public final ave f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final w8d k;
    public boolean l;
    public tif m;
    public mif n;
    public d41 o;
    public boolean p;

    public yif(Activity activity, int i, pr4 pr4Var, String str, kjd kjdVar, ave aveVar) {
        this.a = activity;
        this.b = i;
        this.c = pr4Var;
        this.d = str;
        this.e = kjdVar;
        this.f = aveVar;
        ylc ylcVar = kjdVar.assigned_to;
        this.j = ylcVar == null ? 0L : pth.n(ylcVar);
        rd7 w1 = rd7.w1(i);
        ArrayList arrayList = w1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            krb krbVar = (krb) obj;
            if (pth.y(krbVar.id)) {
                b(w1.O0(Long.valueOf(-krbVar.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            jlb O0 = w1.O0(Long.valueOf(-j));
            if (O0 == null || this.g.contains(O0) || this.h.contains(O0)) {
                return;
            }
            (lc2.V(O0) ? this.g : this.h).add(0, O0);
            return;
        }
        if (j <= 0 || j == yhf.h(i).e()) {
            return;
        }
        w8d b2 = w1.b2(Long.valueOf(this.j));
        if (b2 == null || !b2.bot) {
            this.k = b2;
        } else {
            this.i.add(b2);
        }
    }

    public final void a(m7g m7gVar) {
        ArrayList arrayList = (ArrayList) m7gVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(rd7.w1(this.b).O0(Long.valueOf(((jlb) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) m7gVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            w8d w8dVar = (w8d) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                z |= ((w8d) obj3).id == w8dVar.id;
            }
            if (!z) {
                arrayList3.add(w8dVar);
            }
        }
    }

    public final void b(jlb jlbVar) {
        if (jlbVar == null || !lc2.T(jlbVar) || lc2.r0(jlbVar) || !lc2.t0(jlbVar) || lc2.p0(jlbVar)) {
            return;
        }
        if (jlbVar.creator || jlbVar.admin_rights != null) {
            ArrayList arrayList = lc2.V(jlbVar) ? this.g : this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((jlb) obj).id == jlbVar.id) {
                    return;
                }
            }
            arrayList.add(jlbVar);
        }
    }
}
