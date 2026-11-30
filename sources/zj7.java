// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zj7 extends oy0 {
    public static zj7 p2;
    public final xj7 S1;
    public final wj7 T1;
    public final sb U1;
    public final vj7 V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public y4a f2;
    public int g2;
    public int h2;
    public float i2;
    public ch2 j2;
    public final int k2;
    public final yj7 l2;
    public final Boolean m2;
    public final Boolean n2;
    public final uj7 o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj7(e eVar, int i, Boolean bool, Boolean bool2, yj7 yj7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        byte b = 0;
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        HashSet hashSet = new HashSet();
        this.Y1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.Z1 = arrayList3;
        this.a2 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.b2 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.c2 = arrayList4;
        this.d2 = new LinkedHashMap();
        this.g2 = gl.M(120.0f);
        this.h2 = -1;
        this.o2 = new uj7(this, (byte) 0);
        this.k2 = i;
        this.m2 = bool;
        this.n2 = bool2;
        this.l2 = yj7Var;
        this.o1.setTitle(K0());
        vj7 vj7Var = new vj7(getContext(), this.J0, b);
        this.V1 = vj7Var;
        vj7Var.setOnCloseClickListener(new rj7(this, (byte) 0));
        vj7Var.setText(K0());
        vj7Var.setCloseImageVisible(false);
        vj7Var.f.c(false, 0.0f);
        this.j2 = new ch2(this, (byte) 2);
        wj7 wj7Var = new wj7(this, getContext(), this.J0, b);
        this.T1 = wj7Var;
        int i2 = pqb.h5;
        nrb.h(i2, this.J0, wj7Var);
        wj7Var.setOnSearchTextChange(new sj7(this, (byte) 0));
        wj7Var.b.r(sc6.M0(2131745556, null), false);
        sb sbVar = new sb((byte) 21, getContext(), this);
        this.U1 = sbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(vj7Var, 0, que.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(wj7Var, que.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(sbVar, que.f(1.0f, -1, 55, i5, 0, i5, 0));
        dr0 dr0Var = new dr0(getContext(), this.J0, (l99) null);
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        nrb.h(i2, this.J0, dr0Var);
        xj7 xj7Var = new xj7(this, getContext(), this.J0, (byte) 0);
        this.S1 = xj7Var;
        xj7Var.setOnClickListener(new tj7(this, (byte) 0));
        dr0Var.addView(xj7Var, que.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.u0;
        viewGroup4.addView(dr0Var, que.f(-2.0f, -1, 87, i6, 0, i6, 0));
        y4a y4aVar = this.f2;
        l99 l99Var = this.n1;
        y4aVar.n = arrayList;
        y4aVar.f = l99Var;
        int i7 = this.u0;
        l99Var.setPadding(i7, 0, i7, gl.M(60.0f));
        this.n1.j(new cp2(this, (byte) 28));
        this.n1.setOnItemClickListener(new vg((Object) this, i, (byte) 15));
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.n1.setItemAnimator(ic3Var);
        this.n1.i(new kr(this, (byte) 7));
        wj7Var.setText("");
        wj7Var.d.b(false);
        wj7Var.b(false, hashSet, new rj7(this, (byte) 1), null);
        vj7Var.setText(K0());
        a1(false);
        arrayList2.addAll(uv2.r(this.a).f0);
        hashMap.putAll(uv2.r(this.a).h0);
        arrayList4.addAll(uv2.r(this.a).i0);
        arrayList3.addAll(ot6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(ot6.d0(this.a).m1);
        }
        c1(false, true);
        J();
    }

    @Override // nx0
    public final void H() {
        super.H();
        p2 = null;
        gl.r(this.o2);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        y4a y4aVar = new y4a(this.J0, getContext(), true);
        this.f2 = y4aVar;
        y4aVar.s = true;
        return y4aVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        Boolean bool = this.m2;
        if (bool == null || !bool.booleanValue()) {
            return sc6.M0(2131752066, null);
        }
        return sc6.M0(this.k2 > 1 ? 2131752093 : 2131752094, null);
    }

    @Override // oy0
    public final void N0(Canvas canvas, int i) {
        float f = gl.m;
        vj7 vj7Var = this.V1;
        vj7Var.setTranslationY(Math.max(i, (((vj7Var.getMeasuredHeight() - gl.m) - gl.M(40.0f)) / 2.0f) + f) + gl.M(8.0f));
        float translationY = vj7Var.getTranslationY() + vj7Var.getMeasuredHeight();
        wj7 wj7Var = this.T1;
        wj7Var.setTranslationY(translationY);
        float translationY2 = wj7Var.getTranslationY() + wj7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.n1.setTranslationY((r2.getMeasuredHeight() + (wj7Var.getMeasuredHeight() + vj7Var.getMeasuredHeight())) - gl.M(8.0f));
    }

    @Override // nx0
    public final void Z(Configuration configuration) {
        b1(false, true);
    }

    public final boolean Z0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.m2;
        if (bool != null && cec.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.n2;
        return bool2 == null || user.premium == bool2.booleanValue();
    }

    public final void a1(boolean z) {
        xj7 xj7Var = this.S1;
        xj7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.Y1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.j2, 0, 1, 33);
            Boolean bool = this.m2;
            if (bool == null || !bool.booleanValue()) {
                spannableStringBuilder.append((CharSequence) sc6.M0(2131752066, null));
            } else {
                spannableStringBuilder.append((CharSequence) sc6.M0(this.k2 > 1 ? 2131752093 : 2131752094, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749442, null));
        }
        xj7Var.c(hashSet.size(), true);
        xj7Var.i(spannableStringBuilder, z, false);
        xj7Var.setEnabled(true);
    }

    public final void b1(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        y4a y4aVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        float f3 = 56.0f;
        HashSet hashSet = this.Y1;
        if (isEmpty) {
            ArrayList arrayList3 = this.Z1;
            if (arrayList3.isEmpty()) {
                f = 32.0f;
                i = 0;
            } else {
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                i = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList3.get(i3);
                    i3++;
                    int i4 = size;
                    TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (!X1.self && !X1.bot && !cec.C(X1.id) && !cec.z(X1) && Z0(X1)) {
                        i += gl.M(56.0f);
                        arrayList4.add(x4a.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size = i4;
                }
                f = 32.0f;
                if (!arrayList4.isEmpty()) {
                    i += gl.M(32.0f);
                    arrayList2.add(x4a.b(sc6.M0(2131749453, null)));
                    arrayList2.addAll(arrayList4);
                }
            }
            long e = pdc.h(this.a).e();
            Boolean bool = this.m2;
            if (bool == null || !bool.booleanValue()) {
                j = e;
            } else {
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = ce7.s1(this.a).y;
                int size2 = arrayList6.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList6.get(i5);
                    i5++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj2;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = ce7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (Z0(X12)) {
                            i += gl.M(56.0f);
                            arrayList5.add(x4a.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList5.isEmpty()) {
                    i += gl.M(f);
                    arrayList2.add(x4a.b(sc6.M0(2131745542, null)));
                    arrayList2.addAll(arrayList5);
                }
            }
            ArrayList arrayList7 = this.c2;
            int size3 = arrayList7.size();
            i2 = i;
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList7.get(i6);
                i6++;
                String str = (String) obj3;
                ArrayList arrayList8 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.b2.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User X13 = ce7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (Z0(X13)) {
                                i2 += gl.M(f4);
                                arrayList8.add(x4a.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList8.isEmpty()) {
                        int M = gl.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        x4a x4aVar = new x4a(7, false);
                        x4aVar.f = upperCase;
                        arrayList2.add(x4aVar);
                        arrayList2.addAll(arrayList8);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        } else {
            ArrayList arrayList9 = this.a2;
            int size4 = arrayList9.size();
            i2 = 0;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList9.get(i7);
                i7++;
                TLRPC.User user = (TLRPC.User) obj4;
                i2 += gl.M(56.0f);
                arrayList2.add(x4a.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x4a(5, false));
            i2 += gl.M(150.0f);
        }
        int max = Math.max(0, ((int) (gl.q.y * 0.6f)) - i2);
        x4a x4aVar2 = new x4a(-1, false);
        x4aVar2.k = max;
        arrayList2.add(x4aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            y4a y4aVar2 = this.f2;
            if (size5 > 0) {
                tj7 tj7Var = new tj7(this, (byte) 1);
                m65 m65Var = y4aVar2.w;
                if (m65Var != null) {
                    m65Var.a(sc6.M0(2131743277, null), tj7Var);
                }
            } else {
                m65 m65Var2 = y4aVar2.w;
                if (m65Var2 != null) {
                    m65Var2.setRightText(null);
                }
            }
        }
        if (!z2 || (y4aVar = this.f2) == null) {
            return;
        }
        if (z) {
            y4aVar.E(arrayList, arrayList2);
        } else {
            y4aVar.f();
        }
    }

    public final void c1(boolean z, boolean z2) {
        int S;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            l99 l99Var = this.n1;
            if (i2 >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i2);
            if ((childAt instanceof p5a) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.X1;
                    if (i4 < arrayList.size()) {
                        p5a p5aVar = (p5a) childAt;
                        p5aVar.c(((x4a) arrayList.get(i4)).j, z);
                        p5aVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.f2.l(0, i);
            y4a y4aVar = this.f2;
            y4aVar.l(i3, y4aVar.b() - i3);
        }
        a1(z);
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        gl.u1(this.T1.getEditText());
        super.dismiss();
    }
}
