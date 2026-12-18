// default package

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ys9 implements seb {
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final int a;
    public final ArrayList b;
    public String c;
    public final yvc d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public long k;
    public final HashSet l;
    public final HashSet m;
    public final HashSet n;
    public final HashMap o;
    public final HashMap p;
    public final HashMap q;
    public xs9 r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    public ys9(int i, long j, yvc yvcVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.l = new HashSet();
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = xs9.b;
        this.A = false;
        this.B = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = yvcVar;
        j();
        for (int size = it9.U.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = it9.U;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        it9.U.add(new WeakReference(this));
    }

    @Override // seb
    public final void a() {
        q(false);
    }

    @Override // seb
    public final int b(int i) {
        return -1;
    }

    @Override // seb
    public final int c() {
        return this.f;
    }

    @Override // seb
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.y && !n() && ep7.s1(this.a).q4.s.f && ep7.s1(this.a).q4.x0.f;
    }

    public final boolean g() {
        return !"hidden".equals(hs.a(ep7.s1(this.a).q4.u));
    }

    @Override // seb
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(hs.a(ep7.s1(this.a).q4.v));
    }

    public final void i() {
        this.C++;
        if (this.B >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.B, true);
            this.B = -1;
        }
        this.z = false;
    }

    @Override // seb
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        hs hsVar = ep7.s1(this.a).q4;
        this.t = "default".equals(hs.a(hsVar.u));
        this.u = "default".equals(hs.a(hsVar.v)) && h();
        boolean f = f();
        this.v = f;
        if (this.t || this.u || f) {
            return;
        }
        this.t = g();
        this.u = h();
    }

    public final boolean k(long j) {
        return this.b.contains(Long.valueOf(j));
    }

    public final void l(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            HashSet hashSet = this.l;
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.h;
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
        HashSet hashSet2 = this.m;
        if (!hashSet2.isEmpty()) {
            ArrayList arrayList3 = this.i;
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
        HashSet hashSet3 = this.n;
        if (hashSet3.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = this.j;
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
        return m() || !TextUtils.isEmpty(this.c) || this.r == xs9.c;
    }

    public final boolean o() {
        if (!this.t) {
            return false;
        }
        if (this.u && h()) {
            return false;
        }
        return (this.v && f()) ? false : true;
    }

    public final void p() {
        if (n()) {
            if (this.t && g()) {
                return;
            }
            if (this.u && h()) {
                return;
            }
            this.t = g();
            this.u = h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0183, code lost:
    
        if (r16.n.isEmpty() == false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        TL_stars.getResaleStarGifts getresalestargifts;
        if (this.z) {
            return;
        }
        if (z || !this.A) {
            if (!this.y && !this.x && ((!this.t || !g()) && ((!this.u || !h()) && (!this.v || !f())))) {
                boolean z2 = this.A;
                ArrayList arrayList = this.e;
                boolean z3 = (z2 && arrayList.isEmpty() && this.f == 0) ? false : true;
                this.A = true;
                this.s = null;
                arrayList.clear();
                this.f = 0;
                this.g = 0;
                this.w = 0;
                this.o.clear();
                this.p.clear();
                this.q.clear();
                if (!z3 || this.d == null) {
                    return;
                }
                cm.f3(new bb9(this, (byte) 20));
                return;
            }
            this.z = true;
            String str = this.s;
            if (str == null) {
                str = "";
            }
            boolean n = n();
            ArrayList arrayList2 = this.j;
            ArrayList arrayList3 = this.i;
            ArrayList arrayList4 = this.h;
            xs9 xs9Var = xs9.b;
            xs9 xs9Var2 = xs9.e;
            ArrayList arrayList5 = this.b;
            xs9 xs9Var3 = xs9.c;
            if (!n || this.y || this.x) {
                TL_stars.getResaleStarGifts getresalestargifts2 = new TL_stars.getResaleStarGifts();
                getresalestargifts2.gift_id = ((Long) arrayList5.get(0)).longValue();
                getresalestargifts2.offset = str;
                getresalestargifts2.limit = 15;
                getresalestargifts2.for_craft = this.y;
                x(getresalestargifts2);
                xs9 xs9Var4 = this.r;
                getresalestargifts2.sort_by_num = xs9Var4 == xs9Var2;
                getresalestargifts2.sort_by_price = xs9Var4 == xs9Var || xs9Var4 == xs9Var3;
                long j = this.k;
                if (j != 0) {
                    getresalestargifts2.flags |= 1;
                    getresalestargifts2.attributes_hash = j;
                } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    getresalestargifts2.flags |= 1;
                    getresalestargifts2.attributes_hash = 0L;
                }
                if (this.l.isEmpty() && this.m.isEmpty()) {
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
                getresalestargiftsmerged.stars_only = this.t && g();
                getresalestargiftsmerged.ton_only = this.u && h();
                xs9 xs9Var5 = this.r;
                getresalestargiftsmerged.sort_by_num = xs9Var5 == xs9Var2;
                getresalestargiftsmerged.sort_by_price = xs9Var5 == xs9Var || xs9Var5 == xs9Var3;
                getresalestargiftsmerged.sort_desc = xs9Var5 == xs9Var3;
                long j2 = this.k;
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
            this.B = ConnectionsManager.getInstance(this.a).sendRequest(getresalestargifts, new qn7((Object) this, this.C, (Object) str, (byte) 13));
        }
    }

    public final void r() {
        boolean z = this.D;
        this.E = z;
        if (z) {
            return;
        }
        i();
        this.s = null;
        this.e.clear();
        q(true);
        yvc yvcVar = this.d;
        if (yvcVar != null) {
            yvcVar.a(Boolean.TRUE);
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
            yvc yvcVar = this.d;
            if (yvcVar != null) {
                yvcVar.a(Boolean.FALSE);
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
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.k = 0L;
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
                z3 = this.v;
            }
            if (this.t == z5 && this.u == z4 && this.v == z3) {
                return;
            }
            this.t = z5;
            this.u = z4;
            this.v = z3;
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

    public final void w(xs9 xs9Var) {
        if (this.r != xs9Var) {
            this.r = xs9Var;
            p();
            r();
        }
    }

    public final void x(TL_stars.getResaleStarGifts getresalestargifts) {
        if (this.y || this.x) {
            return;
        }
        boolean z = false;
        getresalestargifts.stars_only = this.t && g();
        getresalestargifts.ton_only = this.u && h();
        if (this.v && f()) {
            z = true;
        }
        getresalestargifts.fragment_only = z;
    }

    @Override // seb
    public final void d() {
    }
}
