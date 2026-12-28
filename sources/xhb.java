// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xhb extends FrameLayout implements View.OnClickListener, uv7 {
    public final id5 H;
    public final v78 I;
    public boolean J;
    public ze K;
    public long L;
    public String M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public float S;
    public ValueAnimator T;
    public boolean U;
    public int V;
    public boolean W;
    public int a;
    public int a0;
    public final xo6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ cib d0;
    public final FrameLayout e;
    public final kf9 f;
    public final tb6 h;
    public final thb n;
    public final vhb r;
    public final View s;
    public final v61 w;
    public final v61 x;
    public final rhb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xhb(cib cibVar, Context context) {
        super(context);
        this.d0 = cibVar;
        this.b = new xo6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = cib.W1;
        id5 id5Var = new id5(context, cibVar.K0);
        this.H = id5Var;
        rhb rhbVar = new rhb(this, context, cibVar.K0, new ohb(this, (byte) 4));
        this.y = rhbVar;
        int i2 = aje.b5;
        cke.h(i2, cibVar.K0, rhbVar);
        rhbVar.setOnSearchTextChange(new phb(this, (byte) 3));
        v78 v78Var = new v78(context, cibVar.K0);
        this.I = v78Var;
        v78Var.h = new ohb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, nm.M(56.0f) + nm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, nqh.e(-1, -1, yv7.D1));
        kf9 kf9Var = new kf9(context, cibVar.K0);
        this.f = kf9Var;
        kf9Var.setClipToPadding(false);
        kf9Var.setTranslateSelector(true);
        byte b = 2;
        thb thbVar = new thb(this, context, cibVar.K0, rhbVar, new pe8(cibVar, b));
        this.n = thbVar;
        kf9Var.setAdapter(thbVar);
        thbVar.h = kf9Var;
        tb6 tb6Var = new tb6();
        this.h = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setOnScrollListener(new x62(this, b));
        kf9Var.setOnItemClickListener(new dx9((Object) this, (Object) context, (byte) 11));
        frameLayout.addView(kf9Var, nqh.c(-1.0f, -1));
        shb shbVar = new shb(this);
        shbVar.n(350L);
        shbVar.o(h63.h);
        shbVar.C = false;
        shbVar.m = false;
        kf9Var.setItemAnimator(shbVar);
        frameLayout.addView(rhbVar, nqh.e(-1, -2, 55));
        frameLayout.addView(id5Var, nqh.e(-1, 32, 55));
        addView(v78Var, nqh.e(-1, -2, 55));
        vhb vhbVar = new vhb(this, context);
        this.r = vhbVar;
        vhbVar.setClickable(true);
        vhbVar.setOrientation(1);
        vhbVar.setPadding(nm.M(10.0f) + cibVar.v0, nm.M(10.0f), nm.M(10.0f) + cibVar.v0, nm.M(10.0f));
        cke.h(i2, cibVar.K0, vhbVar);
        v61 v61Var = new v61(cibVar.K0, context, true);
        this.w = v61Var;
        v61Var.setOnClickListener(new qhb(this, (byte) 1));
        v61Var.f();
        vhbVar.addView(v61Var, nqh.r(-1, 48, 87));
        v61 v61Var2 = new v61(cibVar.K0, context, false);
        this.x = v61Var2;
        v61Var2.setOnClickListener(new qhb(this, b));
        v61Var2.f();
        vhbVar.addView(v61Var2, nqh.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        cke.h(i2, cibVar.K0, view);
        addView(view, nqh.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(vhbVar, nqh.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            String lowerCase = nm.N3(n6f.r(qzcVar)).toLowerCase();
            if (lowerCase.startsWith(str) || g59.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = nm.N3(n6f.p(qzcVar)).toLowerCase();
            if (lowerCase2.startsWith(str) || g59.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<g1d> arrayList = qzcVar.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    g1d g1dVar = arrayList.get(i);
                    if (g1dVar.active && nm.N3(g1dVar.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            String lowerCase3 = nm.N3(tubVar.title).toLowerCase();
            if (lowerCase3.startsWith(str) || g59.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = nm.N3(pe2.K(tubVar, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || g59.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<g1d> arrayList2 = tubVar.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    g1d g1dVar2 = arrayList2.get(i2);
                    if (g1dVar2.active && nm.N3(g1dVar2.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = cib.W1;
            arrayList.addAll(gj7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                xo6 xo6Var = this.b;
                if (i2 >= xo6Var.m()) {
                    break;
                }
                long j = xo6Var.j(i2);
                if (!((Boolean) xo6Var.n(i2)).booleanValue()) {
                    arrayList.remove(Long.valueOf(j));
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        cib cibVar = this.d0;
        if (i == 4) {
            arrayList.addAll(cibVar.m1);
            hashMap.putAll(cibVar.n1);
        } else if (i == 5) {
            arrayList.addAll(cibVar.C1);
        } else if (i == 1) {
            int i2 = cib.W1;
            ArrayList D0 = cibVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = fhg.f(i3, 1, ((qzc) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(cibVar.p1);
        } else if (i == 3) {
            arrayList.addAll(cibVar.q1);
            hashMap.putAll(cibVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        rhb rhbVar = this.y;
        rhbVar.setText("");
        rhbVar.setVisibility(i == 0 ? 8 : 0);
        rhbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        kf9 kf9Var = this.f;
        if (i4 != 0) {
            kf9Var.B0(0);
        }
        kf9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -h50.d(150.0f, Math.min(nm.M(150.0f), this.y.O), 0);
        while (true) {
            kf9 kf9Var = this.f;
            if (i >= kf9Var.getChildCount()) {
                return f;
            }
            View childAt = kf9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vub vubVar;
        ze zeVar;
        if (i != yv7.V || (vubVar = (vub) objArr[0]) == null || (zeVar = this.K) == null || this.L != vubVar.id) {
            return;
        }
        zeVar.b(350L);
        this.K = null;
        this.L = -1L;
        e(vubVar.id, vubVar.participants);
    }

    public final void e(long j, lwb lwbVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        cib cibVar = this.d0;
        if (lwbVar != null && lwbVar.participants != null) {
            for (int i3 = 0; i3 < lwbVar.participants.size(); i3++) {
                long j2 = lwbVar.participants.get(i3).user_id;
                int i4 = cib.W1;
                qzc b2 = gj7.w1(cibVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !n6f.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
                    if (!z || b2.contact) {
                        arrayList.add(Long.valueOf(j2));
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            this.d.put(Long.valueOf(j), arrayList);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                this.b.k(((Long) obj).longValue(), Boolean.TRUE);
            }
            j(true);
            f(true);
            g(true);
            this.y.P = true;
            return;
        }
        if (arrayList.isEmpty()) {
            Context context = getContext();
            int i5 = cib.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cibVar.K0, context);
            alertDialog$Builder.a.X = ki6.M0(2131743988, null);
            vs8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = cib.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, cibVar.K0, context2);
        alertDialog$Builder2.a.X = ki6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(ki6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hu0((Object) this, j, (Object) arrayList, (byte) 10));
        vs8.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        cib cibVar = this.d0;
        v61 v61Var = this.x;
        int i2 = 0;
        v61 v61Var2 = this.w;
        if (i == 0) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            v61Var2.c(0, z);
            if (cibVar.E1) {
                v61Var2.i(ki6.M0(2131744004, null), z, true);
            } else if (cibVar.S1) {
                v61Var2.i(ki6.M0(2131744004, null), z, true);
            } else {
                int i3 = cibVar.B1;
                if (i3 == 1) {
                    v61Var2.i(ki6.M0(cibVar.D1 ? 2131744069 : 2131744008, null), z, true);
                } else {
                    v61Var2.i(ki6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            v61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            v61Var2.i(ki6.M0(2131744003, null), z, true);
            v61Var2.c(arrayList.size(), z);
            v61Var.setVisibility(8);
            return;
        }
        vhb vhbVar = this.r;
        if (i == 3) {
            int size = cib.I0(arrayList, this.d).size();
            cibVar.s1 = size;
            v61Var2.i(ki6.M0(2131744004, null), z, true);
            v61Var2.setShowZero(false);
            vhbVar.a(size <= 0, z);
            v61Var2.c(size, z);
            v61Var2.setEnabled(size > 0);
            v61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                v61Var2.i(ki6.M0(2131744004, null), z, true);
                v61Var2.c(0, z);
            } else {
                v61Var2.i(ki6.M0(2131744009, null), z, true);
                v61Var2.c(arrayList.size(), z);
            }
            v61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            v61Var2.setShowZero(true);
            v61Var2.setEnabled(!arrayList.isEmpty());
            v61Var2.c(arrayList.size(), z);
            v61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = cib.I0(cibVar.m1, cibVar.n1).size();
                cibVar.o1 = size2;
                v61Var2.i(ki6.M0(2131744004, null), z, true);
                v61Var2.setShowZero(false);
                vhbVar.a(false, z);
                v61Var2.c(size2, z);
                v61Var2.setEnabled(true);
                v61Var.setVisibility(8);
                return;
            }
            return;
        }
        v61Var2.setShowZero(false);
        v61Var2.setEnabled(true);
        v61Var2.i(ki6.M0(2131744003, null), z, true);
        int i4 = cib.W1;
        deb S1 = gj7.w1(cibVar.a).S1();
        if (!S1.O) {
            while (true) {
                xo6 xo6Var = this.b;
                if (i2 >= xo6Var.m()) {
                    break;
                }
                long j = xo6Var.j(i2);
                ((Boolean) xo6Var.n(i2)).getClass();
                S1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            v61Var2.c(arrayList.size(), z);
        }
        v61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        cib cibVar = this.d0;
        ArrayList arrayList2 = cibVar.C1;
        HashMap hashMap = cibVar.r1;
        ArrayList arrayList3 = cibVar.q1;
        ArrayList arrayList4 = cibVar.p1;
        HashMap hashMap2 = cibVar.n1;
        ArrayList arrayList5 = cibVar.m1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (cibVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    cibVar.G1 = i2;
                }
            } else {
                this.V = cibVar.G1;
                cibVar.G1 = 3;
            }
        }
        HashSet I0 = cib.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            nhb nhbVar = (nhb) arrayList.get(i3);
            if (nhbVar != null) {
                byte b = nhbVar.i;
                if (b > 0) {
                    nhbVar.k = cibVar.G1 == b;
                    nhbVar.l = false;
                } else {
                    qzc qzcVar = nhbVar.g;
                    if (qzcVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(qzcVar.id));
                        nhbVar.k = contains;
                        nhbVar.l = !contains && I0.contains(Long.valueOf(nhbVar.g.id));
                    } else {
                        tub tubVar = nhbVar.h;
                        if (tubVar != null) {
                            nhbVar.k = hashMap3.containsKey(Long.valueOf(tubVar.id));
                            nhbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            kf9 kf9Var = this.f;
            if (i4 >= kf9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = kf9Var.getChildAt(i4);
            if ((childAt instanceof bib) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                nhb nhbVar2 = (nhb) arrayList.get(U);
                bib bibVar = (bib) childAt;
                bibVar.c(nhbVar2.k || nhbVar2.l, z);
                tub tubVar2 = nhbVar2.h;
                if (tubVar2 != null) {
                    bibVar.b(z, cibVar.F0(tubVar2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (nhbVar2.l && !nhbVar2.k) {
                        r8 = 0.5f;
                    }
                    bibVar.b(z, r8);
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        float M;
        float M2;
        thb thbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        qzc b2;
        tub O0;
        int i;
        ArrayList arrayList2;
        int i2;
        tub O02;
        boolean z4;
        boolean z5;
        String G;
        float f2;
        boolean z6;
        boolean z7;
        boolean z8;
        String G2;
        String G3;
        ArrayList arrayList3 = this.O;
        arrayList3.clear();
        ArrayList arrayList4 = this.P;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        id5 id5Var = this.H;
        cib cibVar = this.d0;
        if (i3 != 0) {
            v78 v78Var = this.I;
            if (i3 == 1) {
                v78Var.e(ki6.M0(2131744023, null));
                v78Var.d(true);
                ((ff0) v78Var.e).c(false, 0.0f);
                arrayList4.add(nhb.d());
                arrayList4.add(nhb.c());
                arrayList4.size();
                arrayList4.add(nhb.e());
                arrayList4.add(nhb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                id5Var.setText(ki6.M0(2131744024, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                v78Var.e(ki6.M0(2131744018, null));
                v78Var.d(true);
                ((ff0) v78Var.e).c(false, 0.0f);
                arrayList4.add(nhb.d());
                arrayList4.add(nhb.c());
                arrayList4.size();
                arrayList4.add(nhb.e());
                arrayList4.add(nhb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                id5Var.setText(ki6.M0(2131744019, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                v78Var.e(ki6.M0(2131744016, null));
                v78Var.d(true);
                ((ff0) v78Var.e).c(false, 0.0f);
                arrayList4.add(nhb.d());
                arrayList4.add(nhb.c());
                arrayList4.size();
                arrayList4.add(nhb.e());
                arrayList4.add(nhb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                id5Var.setText(ki6.M0(2131744017, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                v78Var.e(ki6.M0(2131744027, null));
                v78Var.d(cibVar.H1);
                ((ff0) v78Var.e).c(false, 0.0f);
                arrayList4.add(nhb.d());
                arrayList4.add(nhb.c());
                arrayList4.size();
                arrayList4.add(nhb.e());
                arrayList4.add(nhb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                id5Var.setText(ki6.M0(2131744028, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                v78Var.e(ki6.M0(2131744025, null));
                v78Var.d(true);
                ((ff0) v78Var.e).c(false, 0.0f);
                arrayList4.add(nhb.d());
                arrayList4.add(nhb.c());
                arrayList4.size();
                arrayList4.add(nhb.e());
                arrayList4.add(nhb.f());
                M2 = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                id5Var.setText(ki6.M0(2131744026, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                v78Var.e(ki6.M0(2131744020, null));
                v78Var.d(true);
                ((ff0) v78Var.e).c(false, 0.0f);
                arrayList4.add(nhb.d());
                arrayList4.add(nhb.c());
                arrayList4.size();
                arrayList4.add(nhb.e());
                arrayList4.add(nhb.f());
                M = nm.M(56.0f) + 0.0f + nm.M(150.0f) + nm.M(32.0f);
                id5Var.setText(ki6.M0(2131744021, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = nm.N3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = cib.W1;
                        arrayList = new ArrayList();
                        gj7 w1 = gj7.w1(cibVar.a);
                        ArrayList arrayList5 = w1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            yxb yxbVar = (yxb) arrayList5.get(i6);
                            if (w1.x(yxbVar)) {
                                boolean D = fj3.D(yxbVar.id);
                                long j = yxbVar.id;
                                if (D) {
                                    qzc b22 = w1.b2(Long.valueOf(j));
                                    if (b22 != null && !b22.bot && b22.id != 777000 && !n6f.D(b22)) {
                                        arrayList.add(b22);
                                    }
                                } else if (fj3.y(j) && (O02 = w1.O0(Long.valueOf(-yxbVar.id))) != null && !pe2.c0(O02)) {
                                    arrayList.add(O02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = cibVar.R1 && (i4 == 3 || i4 == 6);
                        gj7 w12 = gj7.w1(cibVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = w12.y;
                        ConcurrentHashMap concurrentHashMap = hx2.r(cibVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (cibVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                hx2.r(cibVar.a).A(0L, false);
                            }
                            cibVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            yxb yxbVar2 = (yxb) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (fj3.D(yxbVar2.id)) {
                                qzc b23 = w12.b2(Long.valueOf(yxbVar2.id));
                                if (b23 != null && !b23.bot && b23.id != 777000 && !n6f.D(b23) && !b23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(b23.id)) != null))) {
                                    hashMap.put(Long.valueOf(b23.id), Boolean.TRUE);
                                    arrayList6.add(b23);
                                }
                            } else if (z3 && fj3.y(yxbVar2.id) && (O0 = w12.O0(Long.valueOf(-yxbVar2.id))) != null && !pe2.V(O0)) {
                                hashMap.put(Long.valueOf(-O0.id), Boolean.TRUE);
                                arrayList6.add(O0);
                            }
                            i7++;
                            z9 = z11;
                        }
                        if (concurrentHashMap != null) {
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Long l = (Long) ((Map.Entry) it.next()).getKey();
                                l.getClass();
                                if (!hashMap.containsKey(l) && (b2 = w12.b2(l)) != null && !b2.bot && b2.id != 777000 && !n6f.D(b2)) {
                                    arrayList6.add(b2);
                                    hashMap.put(Long.valueOf(b2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = cib.I0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.N;
                    if (z2) {
                        if (!z) {
                            arrayList9.clear();
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                TLObject tLObject = (TLObject) arrayList.get(i8);
                                if (tLObject instanceof qzc ? arrayList8.contains(Long.valueOf(((qzc) tLObject).id)) : tLObject instanceof tub ? hashMap2.containsKey(Long.valueOf(((tub) tLObject).id)) : false) {
                                    arrayList9.add(tLObject);
                                }
                            }
                        }
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < arrayList9.size()) {
                            TLObject tLObject2 = (TLObject) arrayList9.get(i9);
                            if (tLObject2 instanceof qzc) {
                                qzc qzcVar = (qzc) tLObject2;
                                boolean contains = arrayList8.contains(Long.valueOf(qzcVar.id));
                                int i11 = i9;
                                int i12 = i10;
                                nhb i13 = nhb.i(qzcVar, contains, !contains && I0.contains(Long.valueOf(qzcVar.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += nm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof tub) {
                                    tub tubVar = (tub) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(tubVar.id));
                                    i2 = i15;
                                    nhb nhbVar = new nhb(3, true);
                                    nhbVar.h = tubVar;
                                    nhbVar.k = containsKey;
                                    int i17 = this.a;
                                    nhbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(nhbVar);
                                    f += nm.M(56.0f);
                                    i10 = i16 + 1;
                                } else {
                                    i2 = i15;
                                    i10 = i16;
                                }
                            }
                            i9 = i2 + 1;
                        }
                        i = i10;
                    } else {
                        i = 0;
                    }
                    int i18 = 0;
                    while (i18 < arrayList.size()) {
                        TLObject tLObject3 = (TLObject) arrayList.get(i18);
                        if ((!z2 || !arrayList9.contains(tLObject3)) && d(lowerCase, tLObject3)) {
                            if (tLObject3 instanceof qzc) {
                                qzc qzcVar2 = (qzc) tLObject3;
                                boolean contains2 = arrayList8.contains(Long.valueOf(qzcVar2.id));
                                nhb i19 = nhb.i(qzcVar2, contains2, !contains2 && I0.contains(Long.valueOf(qzcVar2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += nm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof tub) {
                                tub tubVar2 = (tub) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(tubVar2.id));
                                arrayList2 = arrayList8;
                                nhb nhbVar2 = new nhb(3, true);
                                nhbVar2.h = tubVar2;
                                nhbVar2.k = containsKey2;
                                int i21 = this.a;
                                nhbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(nhbVar2);
                                f += nm.M(56.0f);
                                i++;
                                i18++;
                                arrayList8 = arrayList2;
                            }
                        }
                        arrayList2 = arrayList8;
                        i18++;
                        arrayList8 = arrayList2;
                    }
                    if (!z2) {
                        if (i == 0) {
                            arrayList4.add(new nhb(5, false));
                            f += nm.M(150.0f);
                        }
                        kf9 kf9Var = this.f;
                        float measuredHeight = (kf9Var != null ? ((kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop()) - kf9Var.getPaddingBottom()) + (cibVar.d ? this.a0 : 0) : ((nm.q.y - nm.M(56.0f)) - nm.n) - nm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            nhb nhbVar3 = new nhb(-1, false);
                            nhbVar3.p = (int) measuredHeight;
                            arrayList4.add(nhbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                thbVar = this.n;
                if (thbVar != null) {
                    if (!z || cibVar.G1 == 0) {
                        thbVar.f();
                    } else {
                        thbVar.E(arrayList3, arrayList4);
                    }
                }
                this.e.invalidate();
            }
            M = M2;
            boolean isEmpty2 = TextUtils.isEmpty(this.M);
            if (this.a != 0) {
            }
            if (this.h.t) {
            }
            thbVar = this.n;
            if (thbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        id5Var.setVisibility(8);
        int i22 = cib.W1;
        int i23 = cibVar.a;
        ArrayList arrayList10 = cibVar.q1;
        ArrayList arrayList11 = cibVar.m1;
        HashSet hashSet = cibVar.t1;
        ArrayList arrayList12 = cibVar.p1;
        ArrayList arrayList13 = gj7.w1(i23).S1().T;
        nhb nhbVar4 = new nhb(-1, false);
        nhbVar4.o = 24;
        arrayList4.add(nhbVar4);
        if (cibVar.E1) {
            String M0 = ki6.M0(2131748428, null);
            nhb nhbVar5 = new nhb(11, false);
            nhbVar5.e = M0;
            arrayList4.add(nhbVar5);
            nhbVar4.o = nm.M(72.0f) + nhbVar4.o;
        } else if (cibVar.y1 && (cibVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = cibVar.S1 ? ki6.M0(2131744022, null) : ki6.M0(cibVar.D1 ? 2131744070 : 2131744011, null);
            if (cibVar.D1) {
                G = ki6.M0(2131744071, null);
            } else {
                int i24 = cibVar.J1;
                G = i24 != Integer.MAX_VALUE ? ki6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : ki6.M0(2131744014, null);
            }
            nhb nhbVar6 = new nhb(4, false);
            nhbVar6.e = M02;
            nhbVar6.f = G;
            arrayList4.add(nhbVar6);
            nhbVar4.o = nm.M(72.0f) + nhbVar4.o;
        } else {
            String M03 = ki6.M0(cibVar.D1 ? 2131744068 : 2131743968, null);
            nhb nhbVar7 = new nhb(8, false);
            nhbVar7.e = M03;
            arrayList4.add(nhbVar7);
            nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
            p5c p5cVar = cibVar.l1;
            if (p5cVar == null || (p5cVar instanceof y5c)) {
                nhb i25 = nhb.i(b6f.h(cibVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                nhbVar4.o = nm.M(62.0f) + nhbVar4.o;
            } else if (p5cVar instanceof z5c) {
                nhb i26 = nhb.i(gj7.w1(cibVar.a).b2(Long.valueOf(cibVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                nhbVar4.o = nm.M(62.0f) + nhbVar4.o;
            } else {
                if (p5cVar instanceof r5c) {
                    tub O03 = gj7.w1(cibVar.a).O0(Long.valueOf(cibVar.l1.channel_id));
                    nhb nhbVar8 = new nhb(3, true);
                    nhbVar8.h = O03;
                    nhbVar8.k = false;
                    nhbVar8.n = true;
                    arrayList4.add(nhbVar8);
                    z5 = pe2.V(O03);
                    nhbVar4.o = nm.M(104.0f) + nhbVar4.o;
                    z4 = false;
                } else if (p5cVar instanceof v5c) {
                    tub O04 = gj7.w1(cibVar.a).O0(Long.valueOf(cibVar.l1.chat_id));
                    nhb nhbVar9 = new nhb(3, true);
                    nhbVar9.h = O04;
                    nhbVar9.k = false;
                    nhbVar9.n = true;
                    arrayList4.add(nhbVar9);
                    nhbVar4.o = nm.M(104.0f) + nhbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                nhb g = nhb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                nhbVar4.o = nm.M(12.0f) + nhbVar4.o;
                if (z4) {
                    String M04 = ki6.M0(cibVar.D1 ? 2131744067 : 2131743963, null);
                    nhb nhbVar10 = new nhb(8, false);
                    nhbVar10.e = M04;
                    arrayList4.add(nhbVar10);
                    nhbVar4.o = nm.M(40.0f) + nhbVar4.o;
                }
                if (z4 || cibVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    nhb h = nhb.h(4, cibVar.o1, cibVar.G1 == 4);
                    arrayList4.add(h);
                    nhbVar4.o = nm.M(56.0f) + nhbVar4.o;
                    if (cibVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = cibVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = gj7.w1(cibVar.a).b2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = gj7.w1(cibVar.a).b2((Long) arrayList11.get(0));
                        }
                    }
                    nhb h2 = nhb.h(2, arrayList12.size(), cibVar.G1 == 2);
                    arrayList4.add(h2);
                    nhbVar4.o = nm.M(56.0f) + nhbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = gj7.w1(cibVar.a).b2((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = cibVar.D0();
                    nhb h3 = nhb.h(1, D0.size(), cibVar.G1 == 1);
                    arrayList4.add(h3);
                    nhbVar4.o = nm.M(56.0f) + nhbVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof qzc)) {
                        h3.g = (qzc) D0.get(0);
                    }
                    nhb h4 = nhb.h(3, cibVar.s1, cibVar.G1 == 3);
                    arrayList4.add(h4);
                    nhbVar4.o = nm.M(56.0f) + nhbVar4.o;
                    if (cibVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = cibVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = gj7.w1(cibVar.a).b2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = gj7.w1(cibVar.a).b2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = gj7.w1(cibVar.a).S1().N;
                    boolean z12 = cibVar.D1;
                    arrayList4.add(nhb.g(nm.S2(i27 <= 0 ? ki6.M0(z12 ? 2131744078 : 2131744169, null) : ki6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), aje.Rc, 0, new ohb(this, (byte) 3), cibVar.K0)));
                    nhbVar4.o = nm.M(80.0f) + nhbVar4.o;
                }
                if (!cibVar.S1) {
                    if (cibVar.D1 && !cibVar.E1) {
                        if (cibVar.z1) {
                            arrayList4.add(nhb.b(ki6.M0(2131748436, null), "", 5));
                            nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                            arrayList4.add(nhb.b(ki6.M0(2131748442, null), "", 6));
                            nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                            arrayList4.add(nhb.g(null));
                            nhbVar4.o = nm.M(12.0f) + nhbVar4.o;
                        } else {
                            arrayList4.add(nhb.b(ki6.M0(2131748441, null), "", 5));
                            nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                            arrayList4.add(nhb.g(ki6.M0(2131748440, null)));
                            nhbVar4.o = nm.M(30.0f) + nhbVar4.o;
                        }
                    }
                    if (cibVar.D1) {
                        String M05 = ki6.M0(2131744080, null);
                        boolean z13 = cibVar.u1;
                        nhb nhbVar11 = new nhb(7, false);
                        nhbVar11.c = (byte) 2;
                        nhbVar11.e = M05;
                        nhbVar11.k = z13;
                        arrayList4.add(nhbVar11);
                        nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                    }
                    if (!cibVar.E1) {
                        String M06 = ki6.M0(2131744182, null);
                        boolean z14 = cibVar.v1;
                        nhb nhbVar12 = new nhb(7, false);
                        nhbVar12.c = (byte) 0;
                        nhbVar12.e = M06;
                        nhbVar12.k = z14;
                        arrayList4.add(nhbVar12);
                        nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                    }
                    if (!cibVar.D1 && !cibVar.E1) {
                        String M07 = ki6.M0(z4 ? 2131744108 : z5 ? 2131744107 : 2131744102, null);
                        boolean z15 = cibVar.w1;
                        nhb nhbVar13 = new nhb(7, false);
                        nhbVar13.c = (byte) 1;
                        nhbVar13.e = M07;
                        nhbVar13.k = z15;
                        arrayList4.add(nhbVar13);
                        nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                    }
                }
                z6 = cibVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || cibVar.E1) {
                    arrayList4.add(nhb.g(null));
                    nhbVar4.o = nm.M(12.0f) + nhbVar4.o;
                } else if (!cibVar.S1 && cibVar.x1 && cibVar.V1 != null) {
                    if (z6) {
                        G3 = ki6.M0(z4 ? 2131744073 : z5 ? 2131744075 : 2131744074, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = cibVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = ki6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(nhb.g(G3));
                    nhbVar4.o = nm.M(f2) + nhbVar4.o;
                }
                if (cibVar.w1 || cibVar.D1 || cibVar.E1) {
                    z7 = z5;
                } else {
                    p5c p5cVar2 = cibVar.l1;
                    long m = p5cVar2 != null ? fj3.m(p5cVar2) : b6f.h(cibVar.a).e();
                    gj7.w1(cibVar.a).S1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(ki6.M0(2131744239, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                xdb b = gj7.w1(cibVar.a).S1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(ki6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(nhb.b(ki6.M0(2131744261, null), sb, 1));
                    nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                }
                if (!cibVar.S1 && ((!cibVar.x1 || cibVar.V1 == null) && !(z8 = cibVar.D1) && !cibVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = cibVar.J1;
                        G2 = ki6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = ki6.M0(z4 ? 2131744073 : z7 ? 2131744075 : 2131744074, null);
                    }
                    arrayList4.add(nhb.g(G2));
                    nhbVar4.o = nm.M(f2) + nhbVar4.o;
                }
                if (cibVar.w1 && cibVar.x1 && cibVar.V1 != null) {
                    String M08 = ki6.M0(2131744126, null);
                    BitmapDrawable bitmapDrawable = cibVar.U1;
                    nhb nhbVar14 = new nhb(9, false);
                    nhbVar14.e = M08;
                    nhbVar14.d = bitmapDrawable;
                    nhbVar14.q = (byte) 0;
                    arrayList4.add(nhbVar14);
                    nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                    arrayList4.add(nhb.g(ki6.M0(2131744125, null)));
                    nhbVar4.o = nm.M(72.0f) + nhbVar4.o;
                }
                if (cibVar.E1) {
                    arrayList4.add(nhb.b(ki6.M0(2131748436, null), "", 5));
                    nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                    arrayList4.add(nhb.g(null));
                    nhbVar4.o = nm.M(52.0f) + nhbVar4.o;
                }
                if (cibVar.D1 && cibVar.u1) {
                    String M09 = ki6.M0(2131748445, null);
                    nhb nhbVar15 = new nhb(8, false);
                    nhbVar15.e = M09;
                    arrayList4.add(nhbVar15);
                    nhbVar4.o = nm.M(40.0f) + nhbVar4.o;
                    nhb nhbVar16 = new nhb(10, false);
                    nhbVar16.q = (byte) 8;
                    arrayList4.add(nhbVar16);
                    nhbVar4.o = nm.M(75.0f) + nhbVar4.o;
                    arrayList4.add(nhb.g(ki6.M0(2131748443, null)));
                    nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            nhb g2 = nhb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            nhbVar4.o = nm.M(12.0f) + nhbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!cibVar.S1) {
            }
            z6 = cibVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(nhb.g(null));
            nhbVar4.o = nm.M(12.0f) + nhbVar4.o;
            if (cibVar.w1) {
            }
            z7 = z5;
            if (!cibVar.S1) {
                if (z8) {
                }
                arrayList4.add(nhb.g(G2));
                nhbVar4.o = nm.M(f2) + nhbVar4.o;
            }
            if (cibVar.w1) {
                String M082 = ki6.M0(2131744126, null);
                BitmapDrawable bitmapDrawable2 = cibVar.U1;
                nhb nhbVar142 = new nhb(9, false);
                nhbVar142.e = M082;
                nhbVar142.d = bitmapDrawable2;
                nhbVar142.q = (byte) 0;
                arrayList4.add(nhbVar142);
                nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
                arrayList4.add(nhb.g(ki6.M0(2131744125, null)));
                nhbVar4.o = nm.M(72.0f) + nhbVar4.o;
            }
            if (cibVar.E1) {
            }
            if (cibVar.D1) {
                String M092 = ki6.M0(2131748445, null);
                nhb nhbVar152 = new nhb(8, false);
                nhbVar152.e = M092;
                arrayList4.add(nhbVar152);
                nhbVar4.o = nm.M(40.0f) + nhbVar4.o;
                nhb nhbVar162 = new nhb(10, false);
                nhbVar162.q = (byte) 8;
                arrayList4.add(nhbVar162);
                nhbVar4.o = nm.M(75.0f) + nhbVar4.o;
                arrayList4.add(nhb.g(ki6.M0(2131748443, null)));
                nhbVar4.o = nm.M(50.0f) + nhbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!cibVar.S1) {
        }
        z6 = cibVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(nhb.g(null));
        nhbVar4.o = nm.M(12.0f) + nhbVar4.o;
        if (cibVar.w1) {
        }
        z7 = z5;
        if (!cibVar.S1) {
        }
        if (cibVar.w1) {
        }
        if (cibVar.E1) {
        }
        if (cibVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        thbVar = this.n;
        if (thbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        id5 id5Var = this.H;
        if (id5Var == null) {
            return;
        }
        byte b = 0;
        if (cib.I0(this.c, this.d).size() > 0) {
            id5Var.a(ki6.M0(2131743079, null), new qhb(this, b));
            return;
        }
        if (z) {
            id5Var.setRightText(null);
            return;
        }
        ck ckVar = id5Var.b;
        ckVar.c(null, false, true);
        ckVar.setOnClickListener(null);
        ckVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        rhb rhbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = cib.I0(this.c, this.d);
        int i = this.a;
        cib cibVar = this.d0;
        if (i == 3) {
            cibVar.s1 = I0.size();
        } else if (i == 4) {
            cibVar.o1 = I0.size();
        }
        gj7 w1 = gj7.w1(cibVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            rhbVar = this.y;
            ArrayList arrayList4 = rhbVar.e;
            arrayList = rhbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            pj5 pj5Var = (pj5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(pj5Var.getUid()))) {
                arrayList2.add(pj5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object b2 = longValue >= 0 ? w1.b2(l) : w1.O0(l);
                    if (b2 != null) {
                        pj5 pj5Var2 = new pj5(getContext(), b2, null, true, cibVar.K0);
                        pj5Var2.setOnClickListener(this);
                        arrayList3.add(pj5Var2);
                    }
                } else if (((pj5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        dba dbaVar = rhbVar.d;
        ArrayList arrayList5 = dbaVar.e;
        ArrayList arrayList6 = dbaVar.d;
        ArrayList arrayList7 = dbaVar.f;
        zhb zhbVar = (zhb) dbaVar.n;
        zhbVar.L = true;
        ArrayList arrayList8 = zhbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = dbaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((pj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        dbaVar.c();
        if (z) {
            dbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            dbaVar.b = animatorSet;
            animatorSet.addListener(new yhb(dbaVar, arrayList2, objArr == true ? 1 : 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                pj5 pj5Var3 = (pj5) arrayList2.get(i5);
                arrayList5.add(pj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var3, (Property<pj5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var3, (Property<pj5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var3, (Property<pj5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                pj5 pj5Var4 = (pj5) arrayList3.get(i6);
                arrayList6.add(pj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var4, (Property<pj5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var4, (Property<pj5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var4, (Property<pj5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                dbaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            dbaVar.b = null;
            dbaVar.c = false;
            zhbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            dbaVar.addView((View) arrayList3.get(i8));
        }
        dbaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        rhb rhbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            rhbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = rhbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new ogb(this, (byte) 2));
            this.T.addListener(new jxa(this, (byte) 10));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        v78 v78Var = this.I;
        if (!z3) {
            v78Var.setVisibility(8);
            return;
        }
        v78Var.setVisibility(0);
        float f = -v78Var.getHeight();
        int i = 0;
        while (true) {
            kf9 kf9Var = this.f;
            if (i >= kf9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((ff0) v78Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        v78Var.setTranslationY(Math.max(nm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = cib.W1;
        yv7.f(this.d0.a).b(this, yv7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rhb rhbVar = this.y;
        if (!rhbVar.e.contains(view)) {
            return;
        }
        pj5 pj5Var = (pj5) view;
        if (!pj5Var.H) {
            pj5 pj5Var2 = rhbVar.f;
            if (pj5Var2 != null) {
                pj5Var2.a();
                rhbVar.f = null;
            }
            rhbVar.f = pj5Var;
            pj5Var.b();
            return;
        }
        rhbVar.f = null;
        dba dbaVar = rhbVar.d;
        zhb zhbVar = (zhb) dbaVar.n;
        zhbVar.L = true;
        zhbVar.e.remove(pj5Var);
        pj5Var.setOnClickListener(null);
        dbaVar.c();
        dbaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        dbaVar.b = animatorSet;
        animatorSet.addListener(new e98((Object) dbaVar, (Object) pj5Var, (byte) 21));
        ArrayList arrayList = dbaVar.h;
        arrayList.clear();
        arrayList.add(pj5Var);
        ArrayList arrayList2 = dbaVar.d;
        arrayList2.clear();
        dbaVar.e.clear();
        arrayList2.add(pj5Var);
        ArrayList arrayList3 = dbaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(pj5Var, (Property<pj5, Float>) View.ALPHA, 1.0f, 0.0f));
        dbaVar.requestLayout();
        long uid = pj5Var.getUid();
        Iterator it = this.d.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ArrayList arrayList4 = this.c;
            if (!hasNext) {
                arrayList4.remove(Long.valueOf(uid));
                g(true);
                f(true);
                return;
            } else {
                Map.Entry entry = (Map.Entry) it.next();
                if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                    it.remove();
                    arrayList4.addAll((Collection) entry.getValue());
                    arrayList4.remove(Long.valueOf(uid));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = cib.W1;
        yv7.f(this.d0.a).n(this, yv7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = cib.W1;
        cib cibVar = this.d0;
        int i4 = cibVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, nm.m + (this.a == 0 ? 0 : nm.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = cibVar.d;
        vhb vhbVar = this.r;
        kf9 kf9Var = this.f;
        if (z != z2) {
            float c = c();
            if (cibVar.d && c + Math.min(nm.M(150.0f), this.y.O) > kf9Var.getPaddingTop()) {
                vb6 vb6Var = new vb6(getContext(), 2, 0.7f);
                vb6Var.a = 1;
                vb6Var.p = -nm.M(56.0f);
                this.h.v0(vb6Var);
            }
            int i5 = this.a;
            boolean z3 = cibVar.d;
            View view = this.s;
            if (i5 == 0) {
                vhbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(cibVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = vhbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vhbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                vhbVar.d = ofFloat;
                ofFloat.addUpdateListener(new uhb(vhbVar, (byte) 1));
                vhbVar.d.addListener(new jxa(vhbVar, (byte) 11));
                vhbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = vhbVar.d;
                h63 h63Var = ib.w;
                valueAnimator2.setInterpolator(h63Var);
                vhbVar.d.start();
                view.setTranslationY(cibVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(h63Var).withEndAction(new ohb(this, b)).start();
            }
            this.c0 = cibVar.d;
        }
        kf9Var.setPadding(0, 0, 0, vhbVar.getMeasuredHeight());
    }
}
