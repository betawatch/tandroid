// default package

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xl9 implements v6b {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public final int a;
    public final ArrayList b;
    public String c;
    public final xmc d;
    public final ArrayList e;
    public int f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public long j;
    public final HashSet k;
    public final HashSet l;
    public final HashSet m;
    public final HashMap n;
    public final HashMap o;
    public final HashMap p;
    public wl9 q;
    public String r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public xl9(int i, long j, xmc xmcVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new HashSet();
        this.l = new HashSet();
        this.m = new HashSet();
        this.n = new HashMap();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = wl9.b;
        this.z = false;
        this.A = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = xmcVar;
        j();
        for (int size = hm9.Q.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = hm9.Q;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        hm9.Q.add(new WeakReference(this));
    }

    @Override // v6b
    public final void a() {
        q(false);
    }

    @Override // v6b
    public final int b(int i) {
        return -1;
    }

    @Override // v6b
    public final int c() {
        return this.f;
    }

    @Override // v6b
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.x && !n() && lj7.s1(this.a).n4.s.f && lj7.s1(this.a).n4.w0.f;
    }

    public final boolean g() {
        return !"hidden".equals(gs.a(lj7.s1(this.a).n4.u));
    }

    @Override // v6b
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(gs.a(lj7.s1(this.a).n4.v));
    }

    public final void i() {
        this.B++;
        if (this.A >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.A, true);
            this.A = -1;
        }
        this.y = false;
    }

    @Override // v6b
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        gs gsVar = lj7.s1(this.a).n4;
        this.s = "default".equals(gs.a(gsVar.u));
        this.t = "default".equals(gs.a(gsVar.v)) && h();
        boolean f = f();
        this.u = f;
        if (this.s || this.t || f) {
            return;
        }
        this.s = g();
        this.t = h();
    }

    public final boolean k(long j) {
        return this.b.contains(Long.valueOf(j));
    }

    public final void l(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            HashSet hashSet = this.k;
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.g;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    if (!hashSet.contains(Long.valueOf(stargiftattributemodel.document.id))) {
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = stargiftattributemodel.document.id;
                        arrayList.add(stargiftattributeidmodel);
                    }
                }
            }
        }
        HashSet hashSet2 = this.l;
        if (!hashSet2.isEmpty()) {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                if (!hashSet2.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    TL_stars.starGiftAttributeIdBackdrop stargiftattributeidbackdrop = new TL_stars.starGiftAttributeIdBackdrop();
                    stargiftattributeidbackdrop.backdrop_id = stargiftattributebackdrop.backdrop_id;
                    arrayList.add(stargiftattributeidbackdrop);
                }
            }
        }
        HashSet hashSet3 = this.m;
        if (hashSet3.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = this.i;
        int size3 = arrayList4.size();
        while (i < size3) {
            Object obj3 = arrayList4.get(i);
            i++;
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
            if (!hashSet3.contains(Long.valueOf(stargiftattributepattern.document.id))) {
                TL_stars.starGiftAttributeIdPattern stargiftattributeidpattern = new TL_stars.starGiftAttributeIdPattern();
                stargiftattributeidpattern.document_id = stargiftattributepattern.document.id;
                arrayList.add(stargiftattributeidpattern);
            }
        }
    }

    public final boolean m() {
        return this.b.size() != 1;
    }

    public final boolean n() {
        return m() || !TextUtils.isEmpty(this.c) || this.q == wl9.c;
    }

    public final boolean o() {
        if (!this.s) {
            return false;
        }
        if (this.t && h()) {
            return false;
        }
        return (this.u && f()) ? false : true;
    }

    public final void p() {
        if (n()) {
            if (this.s && g()) {
                return;
            }
            if (this.t && h()) {
                return;
            }
            this.s = g();
            this.t = h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0181, code lost:
    
        if (r16.m.isEmpty() == false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        TL_stars.getResaleStarGifts getresalestargifts;
        if (this.y) {
            return;
        }
        if (z || !this.z) {
            if (!this.x && !this.w && ((!this.s || !g()) && ((!this.t || !h()) && (!this.u || !f())))) {
                boolean z2 = this.z;
                ArrayList arrayList = this.e;
                boolean z3 = (z2 && arrayList.isEmpty() && this.f == 0) ? false : true;
                this.z = true;
                this.r = null;
                arrayList.clear();
                this.f = 0;
                this.v = 0;
                this.n.clear();
                this.o.clear();
                this.p.clear();
                if (!z3 || this.d == null) {
                    return;
                }
                bm.f3(new i49(this, (byte) 18));
                return;
            }
            this.y = true;
            String str = this.r;
            if (str == null) {
                str = "";
            }
            boolean n = n();
            ArrayList arrayList2 = this.i;
            ArrayList arrayList3 = this.h;
            ArrayList arrayList4 = this.g;
            wl9 wl9Var = wl9.b;
            wl9 wl9Var2 = wl9.e;
            ArrayList arrayList5 = this.b;
            wl9 wl9Var3 = wl9.c;
            if (!n || this.x || this.w) {
                TL_stars.getResaleStarGifts getresalestargifts2 = new TL_stars.getResaleStarGifts();
                getresalestargifts2.gift_id = ((Long) arrayList5.get(0)).longValue();
                getresalestargifts2.offset = str;
                getresalestargifts2.limit = 15;
                getresalestargifts2.for_craft = this.x;
                x(getresalestargifts2);
                wl9 wl9Var4 = this.q;
                getresalestargifts2.sort_by_num = wl9Var4 == wl9Var2;
                getresalestargifts2.sort_by_price = wl9Var4 == wl9Var || wl9Var4 == wl9Var3;
                long j = this.j;
                if (j != 0) {
                    getresalestargifts2.flags |= 1;
                    getresalestargifts2.attributes_hash = j;
                } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    getresalestargifts2.flags |= 1;
                    getresalestargifts2.attributes_hash = 0L;
                }
                if (this.k.isEmpty() && this.l.isEmpty()) {
                    getresalestargifts = getresalestargifts2;
                }
                getresalestargifts2.flags |= 8;
                l(getresalestargifts2.attributes, true);
                getresalestargifts = getresalestargifts2;
            } else {
                TL_stars.getResaleStarGiftsMerged getresalestargiftsmerged = new TL_stars.getResaleStarGiftsMerged();
                getresalestargiftsmerged.gift_ids.addAll(arrayList5);
                getresalestargiftsmerged.query = this.c;
                getresalestargiftsmerged.offset = str;
                getresalestargiftsmerged.limit = 15;
                getresalestargiftsmerged.stars_only = this.s && g();
                getresalestargiftsmerged.ton_only = this.t && h();
                wl9 wl9Var5 = this.q;
                getresalestargiftsmerged.sort_by_num = wl9Var5 == wl9Var2;
                getresalestargiftsmerged.sort_by_price = wl9Var5 == wl9Var || wl9Var5 == wl9Var3;
                getresalestargiftsmerged.sort_desc = wl9Var5 == wl9Var3;
                long j2 = this.j;
                if (j2 != 0) {
                    getresalestargiftsmerged.flags |= 1;
                    getresalestargiftsmerged.attributes_hash = j2;
                } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    getresalestargiftsmerged.flags |= 1;
                    getresalestargiftsmerged.attributes_hash = 0L;
                }
                l(getresalestargiftsmerged.attributes, !m());
                getresalestargifts = getresalestargiftsmerged;
            }
            this.A = ConnectionsManager.getInstance(this.a).sendRequest(getresalestargifts, new wh7((Object) this, this.B, (Object) str, (byte) 13));
        }
    }

    public final void r() {
        boolean z = this.C;
        this.D = z;
        if (z) {
            return;
        }
        i();
        this.r = null;
        this.e.clear();
        q(true);
        xmc xmcVar = this.d;
        if (xmcVar != null) {
            xmcVar.a(Boolean.TRUE);
        }
    }

    public final void s(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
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
            xmc xmcVar = this.d;
            if (xmcVar != null) {
                xmcVar.a(Boolean.FALSE);
            }
        }
    }

    public final void t(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.g.clear();
        this.h.clear();
        this.i.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.j = 0L;
        p();
        r();
    }

    public final void u(boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        boolean z5 = z && g();
        if (z2 && h()) {
            z4 = true;
        }
        if (z5 || z4 || (z3 && f())) {
            if (!f()) {
                z3 = this.u;
            }
            if (this.s == z5 && this.t == z4 && this.u == z3) {
                return;
            }
            this.s = z5;
            this.t = z4;
            this.u = z3;
            r();
        }
    }

    public final void v(String str) {
        String trim = str == null ? null : str.trim();
        String str2 = TextUtils.isEmpty(trim) ? null : trim;
        if (TextUtils.equals(this.c, str2)) {
            return;
        }
        this.c = str2;
        p();
        r();
    }

    public final void w(wl9 wl9Var) {
        if (this.q != wl9Var) {
            this.q = wl9Var;
            p();
            r();
        }
    }

    public final void x(TL_stars.getResaleStarGifts getresalestargifts) {
        if (this.x || this.w) {
            return;
        }
        boolean z = false;
        getresalestargifts.stars_only = this.s && g();
        getresalestargifts.ton_only = this.t && h();
        if (this.u && f()) {
            z = true;
        }
        getresalestargifts.fragment_only = z;
    }

    @Override // v6b
    public final void d() {
    }
}
