// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xm9 implements z6b {
    public static final SparseArray G = new SparseArray();
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public final int a;
    public final ArrayList b;
    public String c;
    public final ubf d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public vm9 k;
    public long l;
    public final HashSet m;
    public final HashSet n;
    public final HashSet o;
    public final HashMap p;
    public final HashMap q;
    public final HashMap r;
    public wm9 s;
    public String t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public xm9(int i, long j, ubf ubfVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashSet();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = new HashMap();
        this.s = wm9.b;
        this.B = false;
        this.C = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = ubfVar;
        j();
        for (int size = hn9.T.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = hn9.T;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        hn9.T.add(new WeakReference(this));
    }

    public static void A(HashSet hashSet, Number number, int i) {
        if (hashSet.remove(number)) {
            return;
        }
        hashSet.add(number);
        if (hashSet.size() >= i) {
            hashSet.clear();
        }
    }

    public static HashMap l(int i) {
        SparseArray sparseArray = G;
        HashMap hashMap = (HashMap) sparseArray.get(i);
        if (hashMap != null) {
            return hashMap;
        }
        HashMap hashMap2 = new HashMap();
        sparseArray.put(i, hashMap2);
        return hashMap2;
    }

    @Override // z6b
    public final void a() {
        r(false);
    }

    @Override // z6b
    public final int b(int i) {
        return -1;
    }

    @Override // z6b
    public final int c() {
        return this.f;
    }

    @Override // z6b
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.z && !o() && mk7.w1(this.a).r4.s.f && mk7.w1(this.a).r4.D0.f;
    }

    public final boolean g() {
        return !"hidden".equals(ss.c(mk7.w1(this.a).r4.u));
    }

    @Override // z6b
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(ss.c(mk7.w1(this.a).r4.v));
    }

    public final void i() {
        this.D++;
        if (this.C >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.C, true);
            this.C = -1;
        }
        this.A = false;
    }

    @Override // z6b
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        ss ssVar = mk7.w1(this.a).r4;
        this.u = "default".equals(ss.c(ssVar.u));
        this.v = "default".equals(ss.c(ssVar.v)) && h();
        boolean f = f();
        this.w = f;
        if (this.u || this.v || f) {
            return;
        }
        this.u = g();
        this.v = h();
    }

    public final void k(ArrayList arrayList, boolean z) {
        if (z) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                bsc bscVar = new bsc();
                bscVar.document_id = longValue;
                arrayList.add(bscVar);
            }
        }
        Iterator it2 = this.n.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            asc ascVar = new asc();
            ascVar.backdrop_id = intValue;
            arrayList.add(ascVar);
        }
        Iterator it3 = this.o.iterator();
        while (it3.hasNext()) {
            long longValue2 = ((Long) it3.next()).longValue();
            csc cscVar = new csc();
            cscVar.document_id = longValue2;
            arrayList.add(cscVar);
        }
    }

    public final long m() {
        ArrayList arrayList = this.b;
        if (arrayList.size() == 1) {
            return ((Long) arrayList.get(0)).longValue();
        }
        return 0L;
    }

    public final boolean n() {
        return this.b.size() != 1;
    }

    public final boolean o() {
        return n() || !TextUtils.isEmpty(this.c) || this.s == wm9.c;
    }

    public final boolean p() {
        if (!this.u) {
            return false;
        }
        if (this.v && h()) {
            return false;
        }
        return (this.w && f()) ? false : true;
    }

    public final void q() {
        if (o()) {
            if (this.u && g()) {
                return;
            }
            if (this.v && h()) {
                return;
            }
            this.u = g();
            this.v = h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0229, code lost:
    
        if (r20.o.isEmpty() == false) goto L125;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int i;
        q8e q8eVar;
        if (this.A) {
            return;
        }
        if (z || !this.B) {
            boolean z2 = this.z;
            ArrayList arrayList = this.e;
            if (!z2 && !this.y && ((!this.u || !g()) && ((!this.v || !h()) && (!this.w || !f())))) {
                boolean z3 = (this.B && arrayList.isEmpty() && this.f == 0) ? false : true;
                this.B = true;
                this.t = null;
                arrayList.clear();
                this.f = 0;
                this.g = 0;
                this.x = 0;
                this.p.clear();
                this.q.clear();
                this.r.clear();
                if (!z3 || this.d == null) {
                    return;
                }
                nm.h3(new um9(this, r5 ? (byte) 1 : (byte) 0));
                return;
            }
            boolean z4 = (!o() || this.z || this.y) ? false : true;
            ArrayList arrayList2 = this.b;
            long longValue = z4 ? 0L : ((Long) arrayList2.get(0)).longValue();
            ArrayList arrayList3 = new ArrayList();
            long[] jArr = {longValue, m()};
            int i2 = 0;
            while (true) {
                i = this.a;
                if (i2 >= 2) {
                    break;
                }
                long j = jArr[i2];
                if (!l(i).containsKey(Long.valueOf(j)) && !arrayList3.contains(Long.valueOf(j))) {
                    arrayList3.add(Long.valueOf(j));
                }
                i2++;
            }
            if (!arrayList3.isEmpty()) {
                this.A = true;
                ga4 ga4Var = new ga4((Object) this, this.D, z, (byte) 3);
                cn7 c0 = cn7.c0(i);
                c0.a.b(new ya6(arrayList3, c0, i, ga4Var));
                return;
            }
            this.A = true;
            String str = this.t;
            if (str == null) {
                str = "";
            }
            z();
            if (z4) {
                long m = m();
                if (m != 0 && l(i).get(Long.valueOf(m)) == null && this.l != m) {
                    this.l = m;
                    q8e q8eVar2 = new q8e();
                    q8eVar2.gift_id = m;
                    q8eVar2.offset = "";
                    q8eVar2.limit = 1;
                    q8eVar2.flags |= 1;
                    y(q8eVar2);
                    ConnectionsManager.getInstance(i).sendRequest(q8eVar2, new ww2(this, m, (byte) 4));
                }
            }
            vm9 vm9Var = (vm9) l(i).get(Long.valueOf(longValue));
            long j2 = vm9Var == null ? 0L : vm9Var.a;
            wm9 wm9Var = wm9.b;
            wm9 wm9Var2 = wm9.e;
            int i3 = 15;
            wm9 wm9Var3 = wm9.c;
            if (z4) {
                r8e r8eVar = new r8e();
                r8eVar.gift_ids = new ArrayList<>();
                r8eVar.attributes = new ArrayList<>();
                r8eVar.gift_ids.addAll(arrayList2);
                r8eVar.query = this.c;
                r8eVar.offset = str;
                if (arrayList.isEmpty() && !TextUtils.isEmpty(str)) {
                    i3 = 60;
                }
                r8eVar.limit = i3;
                r8eVar.stars_only = this.u && g();
                r8eVar.ton_only = this.v && h();
                wm9 wm9Var4 = this.s;
                r8eVar.sort_by_num = wm9Var4 == wm9Var2;
                r8eVar.sort_by_price = wm9Var4 == wm9Var || wm9Var4 == wm9Var3;
                r8eVar.sort_desc = wm9Var4 == wm9Var3;
                r8eVar.flags |= 1;
                r8eVar.attributes_hash = j2;
                k(r8eVar.attributes, !n());
                q8eVar = r8eVar;
            } else {
                q8e q8eVar3 = new q8e();
                q8eVar3.gift_id = ((Long) arrayList2.get(0)).longValue();
                q8eVar3.offset = str;
                q8eVar3.limit = 15;
                q8eVar3.for_craft = this.z;
                y(q8eVar3);
                wm9 wm9Var5 = this.s;
                q8eVar3.sort_by_num = wm9Var5 == wm9Var2;
                q8eVar3.sort_by_price = wm9Var5 == wm9Var || wm9Var5 == wm9Var3;
                q8eVar3.flags |= 1;
                q8eVar3.attributes_hash = j2;
                if (this.m.isEmpty() && this.n.isEmpty()) {
                    q8eVar = q8eVar3;
                }
                q8eVar3.flags |= 8;
                k(q8eVar3.attributes, true);
                q8eVar = q8eVar3;
            }
            this.C = ConnectionsManager.getInstance(i).sendRequest(q8eVar, new yh((Object) this, this.D, (Object) str, longValue, (byte) 6));
        }
    }

    public final void s() {
        boolean z = this.E;
        this.F = z;
        if (z) {
            return;
        }
        i();
        this.t = null;
        this.e.clear();
        r(true);
        ubf ubfVar = this.d;
        if (ubfVar != null) {
            ubfVar.a(Boolean.TRUE);
        }
    }

    public final void t(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList;
        String str;
        if (tL_starGiftUnique != null) {
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i);
                if (tL_starGiftUnique2 == tL_starGiftUnique || ((str = tL_starGiftUnique2.slug) != null && str.equals(tL_starGiftUnique.slug))) {
                    break;
                } else {
                    i++;
                }
            }
            arrayList.remove(i);
            int i2 = this.f;
            if (i2 > 0) {
                this.f = i2 - 1;
            }
            ubf ubfVar = this.d;
            if (ubfVar != null) {
                ubfVar.a(Boolean.FALSE);
            }
        }
    }

    public final void u(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.m.clear();
        this.n.clear();
        this.o.clear();
        z();
        q();
        s();
    }

    public final void v(boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        boolean z5 = z && g();
        if (z2 && h()) {
            z4 = true;
        }
        if (z5 || z4 || (z3 && f())) {
            if (!f()) {
                z3 = this.w;
            }
            if (this.u == z5 && this.v == z4 && this.w == z3) {
                return;
            }
            this.u = z5;
            this.v = z4;
            this.w = z3;
            s();
        }
    }

    public final void w(String str) {
        String trim = str == null ? null : str.trim();
        String str2 = TextUtils.isEmpty(trim) ? null : trim;
        if (TextUtils.equals(this.c, str2)) {
            return;
        }
        this.c = str2;
        q();
        s();
    }

    public final void x(wm9 wm9Var) {
        if (this.s != wm9Var) {
            this.s = wm9Var;
            q();
            s();
        }
    }

    public final void y(q8e q8eVar) {
        if (this.z || this.y) {
            return;
        }
        boolean z = false;
        q8eVar.stars_only = this.u && g();
        q8eVar.ton_only = this.v && h();
        if (this.w && f()) {
            z = true;
        }
        q8eVar.fragment_only = z;
    }

    public final void z() {
        vm9 vm9Var = (vm9) l(this.a).get(Long.valueOf(m()));
        if (this.k != vm9Var) {
            this.k = vm9Var;
            ArrayList arrayList = this.h;
            arrayList.clear();
            ArrayList arrayList2 = this.i;
            arrayList2.clear();
            ArrayList arrayList3 = this.j;
            arrayList3.clear();
            if (vm9Var != null) {
                arrayList.addAll(vm9Var.b);
                arrayList2.addAll(vm9Var.c);
                arrayList3.addAll(vm9Var.d);
            }
        }
    }

    @Override // z6b
    public final void d() {
    }
}
