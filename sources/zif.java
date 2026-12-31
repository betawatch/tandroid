// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zif {
    public final Activity a;
    public final int b;
    public final jt4 c;
    public final String d;
    public final gjd e;
    public final wue f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final s8d k;
    public boolean l;
    public uif m;
    public nif n;
    public j41 o;
    public boolean p;

    public zif(Activity activity, int i, jt4 jt4Var, String str, gjd gjdVar, wue wueVar) {
        this.a = activity;
        this.b = i;
        this.c = jt4Var;
        this.d = str;
        this.e = gjdVar;
        this.f = wueVar;
        bnc bncVar = gjdVar.assigned_to;
        this.j = bncVar == null ? 0L : nth.n(bncVar);
        gg7 w1 = gg7.w1(i);
        ArrayList arrayList = w1.y;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qub qubVar = (qub) obj;
            if (nth.y(qubVar.id)) {
                b(w1.O0(Long.valueOf(-qubVar.id)));
            }
        }
        long j = this.j;
        if (j < 0) {
            iqb O0 = w1.O0(Long.valueOf(-j));
            if (O0 == null || this.g.contains(O0) || this.h.contains(O0)) {
                return;
            }
            (gd2.V(O0) ? this.g : this.h).add(0, O0);
            return;
        }
        if (j <= 0 || j == zhf.h(i).e()) {
            return;
        }
        s8d b2 = w1.b2(Long.valueOf(this.j));
        if (b2 == null || !b2.bot) {
            this.k = b2;
        } else {
            this.i.add(b2);
        }
    }

    public final void a(sca scaVar) {
        ArrayList arrayList = (ArrayList) scaVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(gg7.w1(this.b).O0(Long.valueOf(((iqb) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) scaVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            s8d s8dVar = (s8d) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                z |= ((s8d) obj3).id == s8dVar.id;
            }
            if (!z) {
                arrayList3.add(s8dVar);
            }
        }
    }

    public final void b(iqb iqbVar) {
        if (iqbVar == null || !gd2.T(iqbVar) || gd2.r0(iqbVar) || !gd2.t0(iqbVar) || gd2.p0(iqbVar)) {
            return;
        }
        if (iqbVar.creator || iqbVar.admin_rights != null) {
            ArrayList arrayList = gd2.V(iqbVar) ? this.g : this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((iqb) obj).id == iqbVar.id) {
                    return;
                }
            }
            arrayList.add(iqbVar);
        }
    }
}
