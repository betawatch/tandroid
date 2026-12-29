// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x6b {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public y6b g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public x6b(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        y6b e = e(i);
        byte b = 1;
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            ex7.f(i3).k(ex7.M3, Long.valueOf(j), e);
            o(i);
        }
        aae aaeVar = new aae();
        aaeVar.peer = mk7.w1(i3).n1(j);
        aaeVar.collection_id = i;
        aaeVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            voc vocVar = (voc) obj;
            m(vocVar, i, true);
            if (vocVar.msg_id > 0) {
                z9c z9cVar = new z9c();
                z9cVar.msg_id = vocVar.msg_id;
                aaeVar.add_stargift.add(z9cVar);
            } else if (vocVar.saved_id != 0) {
                x9c x9cVar = new x9c();
                x9cVar.peer = mk7.w1(i3).n1(j);
                x9cVar.saved_id = vocVar.saved_id;
                aaeVar.add_stargift.add(x9cVar);
            } else {
                ug4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(aaeVar, new v6b(this, b));
    }

    public final void b(ubf ubfVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        atc atcVar = new atc();
        atcVar.collection_id = -1;
        atcVar.title = str;
        this.e.add(atcVar);
        j();
        int i = this.a;
        long j = this.b;
        y6b y6bVar = new y6b(i, j, false);
        y6bVar.c = true;
        y6bVar.d = -1;
        y6bVar.n = 0;
        y6bVar.j = true;
        this.h.put(-1, y6bVar);
        z7e z7eVar = new z7e();
        z7eVar.stargift = new ArrayList<>();
        z7eVar.peer = mk7.w1(i).n1(j);
        z7eVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(z7eVar, new rv0((Object) this, (Object) atcVar, (Object) y6bVar, (Object) ubfVar, (byte) 24));
    }

    public final atc c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return null;
            }
            atc atcVar = (atc) arrayList.get(i2);
            if (i == atcVar.collection_id) {
                return atcVar;
            }
            i2++;
        }
    }

    public final ArrayList d() {
        return h() ? this.e : this.f;
    }

    public final y6b e(int i) {
        return (y6b) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((atc) arrayList.get(i2)).collection_id) {
                return i2;
            }
            i2++;
        }
    }

    public final void g() {
        if (this.i != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        this.c = false;
        this.d = false;
        if (this.j) {
            i();
        }
    }

    public final boolean h() {
        long j = this.b;
        int i = this.a;
        return j >= 0 ? j == 0 || j == t9f.h(i).e() : qe2.w(5, mk7.w1(i).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        x8e x8eVar = new x8e();
        int i = this.a;
        x8eVar.peer = mk7.w1(i).n1(this.b);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        byte b = 0;
        long j = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j = zz6.s(j, ((atc) obj).hash);
        }
        x8eVar.hash = j;
        this.i = ConnectionsManager.getInstance(i).sendRequest(x8eVar, new v6b(this, b));
    }

    public final void j() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            atc atcVar = (atc) arrayList2.get(i);
            if (atcVar.gifts_count > 0) {
                arrayList.add(atcVar);
            }
            i++;
        }
    }

    public final void k(int i, voc vocVar) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vocVar);
        if (arrayList.isEmpty()) {
            return;
        }
        y6b e = e(i);
        boolean z3 = true;
        boolean z4 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    voc vocVar2 = (voc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        if (h7b.h(vocVar2, (voc) arrayList.get(i3))) {
                            arrayList2.remove(i2);
                            e.n = Math.max(0, e.n - 1);
                            i2--;
                            break;
                        }
                        i3++;
                    }
                    i2++;
                }
            }
        }
        o(i);
        aae aaeVar = new aae();
        int i4 = this.a;
        mk7 w1 = mk7.w1(i4);
        long j = this.b;
        aaeVar.peer = w1.n1(j);
        aaeVar.collection_id = i;
        byte b = 2;
        aaeVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            voc vocVar3 = (voc) obj;
            m(vocVar3, i, z4);
            if (vocVar3.msg_id > 0) {
                z9c z9cVar = new z9c();
                z9cVar.msg_id = vocVar3.msg_id;
                aaeVar.delete_stargift.add(z9cVar);
                z = z3;
                z2 = z4;
            } else if (vocVar3.saved_id != 0) {
                x9c x9cVar = new x9c();
                x9cVar.peer = mk7.w1(i4).n1(j);
                z = z3;
                z2 = z4;
                x9cVar.saved_id = vocVar3.saved_id;
                aaeVar.delete_stargift.add(x9cVar);
            } else {
                z = z3;
                z2 = z4;
                ug4.l("can't convert gift to inputgift to add into the collection");
            }
            z3 = z;
            z4 = z2;
        }
        aaeVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(aaeVar, new v6b(this, b));
        ex7 f = ex7.f(i4);
        Object[] objArr = new Object[2];
        objArr[z4 ? 1 : 0] = Long.valueOf(j);
        objArr[z3 ? 1 : 0] = e;
        f.k(ex7.M3, objArr);
    }

    public final void l(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            atc atcVar = (atc) obj;
            hashMap.put(Integer.valueOf(atcVar.collection_id), atcVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            atc atcVar2 = (atc) hashMap.get(num);
            if (atcVar2 != null) {
                arrayList3.add(atcVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(voc vocVar, int i, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((y6b) it.next()).s(vocVar, i, z);
        }
        y6b y6bVar = this.g;
        if (y6bVar != null) {
            y6bVar.s(vocVar, i, z);
        }
    }

    public final void n(voc vocVar, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((y6b) it.next()).t(vocVar, z);
        }
        y6b y6bVar = this.g;
        if (y6bVar != null) {
            y6bVar.t(vocVar, z);
        }
    }

    public final void o(int i) {
        y6b e = e(i);
        atc c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                voc vocVar = arrayList.isEmpty() ? null : (voc) arrayList.get(0);
                int i2 = c.flags;
                if (vocVar == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = vocVar.gift.getDocument();
                }
                ex7.f(this.a).k(ex7.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
