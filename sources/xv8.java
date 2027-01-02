// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xv8 extends FrameLayout implements fq7 {
    public static final HashMap d0 = new HashMap();
    public byte H;
    public final LinearLayout I;
    public final TextView J;
    public final cg2 K;
    public final FrameLayout L;
    public int M;
    public uv5 N;
    public SpannableStringBuilder O;
    public int P;
    public int Q;
    public int R;
    public n15 S;
    public boolean T;
    public int U;
    public final bv8 V;
    public ArrayList W;
    public final e a;
    public final wn0 a0;
    public final int b;
    public int b0;
    public final long c;
    public int c0;
    public final eva d;
    public final dva e;
    public final ave f;
    public final es0 h;
    public final rrf n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final e61 x;
    public final eg8 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xv8(e eVar, Context context, int i, long j, ave aveVar, bn0 bn0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.M = -1;
        cfa cfaVar = (cfa) this;
        this.V = new bv8(cfaVar, (byte) 0);
        this.a0 = new wn0(0, new ev8(cfaVar), q33.h, 380L, true);
        this.c0 = pm.q.y;
        this.a = eVar;
        this.b = i;
        if (pth.B(j2)) {
            eub c1 = rd7.w1(i).c1(Integer.valueOf((int) (4294967295L & j2)));
            if (c1 != null) {
                j2 = c1.user_id;
                this.c = j2;
            } else {
                this.c = j2;
            }
        } else {
            this.c = j2;
        }
        long j3 = j2;
        nva.v(i, false).M(j3);
        eva D = nva.v(i, false).D(j3, true);
        this.d = D;
        dva C = nva.v(i, false).C(j3, true);
        this.e = C;
        C.g = D;
        D.o = true;
        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).y1) {
            D.g = 4;
            D.e = true;
            D.k(true);
        } else if (!D.e || D.g != 783) {
            D.g = 783;
            D.e = true;
            D.k(true);
        }
        D.a();
        this.f = aveVar;
        es0 es0Var = new es0(cfaVar, context, aveVar, eVar, (byte) 1);
        this.h = es0Var;
        es0Var.setAllowDisallowInterceptTouch(true);
        es0Var.setAdapter(new iv8(cfaVar, i, aveVar));
        addView(es0Var, f2i.e(-1, -1, jq7.D1));
        rrf m = es0Var.m(10, true);
        this.n = m;
        m.i(eve.pi, eve.A6, eve.ni, eve.qi, eve.m8);
        m.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        m.setClipToPadding(false);
        m.r = 12;
        m.setPreTabClick(new ev8(cfaVar));
        m.setOnTabLongClick(new zh(cfaVar, eVar, i, context, aveVar));
        addView(m, f2i.e(-1, 42, 48));
        eg8 eg8Var = new eg8(context);
        this.y = eg8Var;
        zm0 c = bn0Var.c(eg8Var, new sm0(eve.X5, aveVar), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        eg8Var.setBackground(c);
        bai.b(eg8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = f2i.e(-1, 60, 87);
        e.bottomMargin += pm.n;
        addView(frameLayout, e);
        frameLayout.addView(eg8Var, f2i.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = eve.c6;
        km9 W = eve.W(eve.u0(i3, aveVar), 24, 24);
        bwe M = fwe.M(i3);
        linearLayout.setBackground(W);
        fwe.j(linearLayout, W, null, M, aveVar);
        cg2 cg2Var = new cg2(24, aveVar, context);
        this.K = cg2Var;
        cg2Var.b(eve.b7, eve.d7, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(false, false);
        cg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(cg2Var, f2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.J = textView;
        fwe.X(textView, eve.d5, aveVar);
        s98.l(14.0f, 1, 2131750135, textView, null);
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        eg8Var.addView(linearLayout, f2i.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        bai.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ag((Object) cfaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            cg2Var.a(bool.booleanValue(), false);
        }
        w8d b2 = rd7.w1(i).b2(Long.valueOf(j3));
        boolean z = j3 < 0 || !(b2 == null || hif.D(b2) || hif.v(b2));
        if (!z) {
            str = null;
            i2 = 2131746199;
        } else {
            if (j3 >= 0) {
                str2 = md6.a0(null, null, 2131746197, pth.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new jm2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(md6.M0(2131746206, null)));
                spannableStringBuilder2.setSpan(new jm2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                e61 e61Var = new e61(aveVar, context, true);
                this.x = e61Var;
                e61Var.setUseWrapContent(true);
                e61Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                e61Var.setRoundRadius(pm.M(19.0f));
                e61Var.i(spannableStringBuilder, false, true);
                e61Var.setStateListAnimator(null);
                eg8Var.addView(e61Var, f2i.e(-2, -1, 17));
                eg8Var.setOnClickListener(new gv8(cfaVar, z, i, (byte) 0));
                e61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
                this.H = (byte) 60;
                addView(frameLayout2, f2i.e(-1, jq7.d3, 87));
                p();
                r();
            }
            i2 = 2131746198;
            str = null;
        }
        str2 = md6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new jm2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(md6.M0(2131746206, null)));
        spannableStringBuilder22.setSpan(new jm2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        e61 e61Var2 = new e61(aveVar, context, true);
        this.x = e61Var2;
        e61Var2.setUseWrapContent(true);
        e61Var2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        e61Var2.setRoundRadius(pm.M(19.0f));
        e61Var2.i(spannableStringBuilder3, false, true);
        e61Var2.setStateListAnimator(null);
        eg8Var.addView(e61Var2, f2i.e(-2, -1, 17));
        eg8Var.setOnClickListener(new gv8(cfaVar, z, i, (byte) 0));
        e61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(d() ? (byte) 0 : (byte) 8);
        this.H = (byte) 60;
        addView(frameLayout2, f2i.e(-1, jq7.d3, 87));
        p();
        r();
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((hxc) obj).collection_id));
        }
        return arrayList;
    }

    public static void l(c8 c8Var, final eva evaVar, final Runnable runnable, final int i) {
        c8Var.setOnClickListener(new View.OnClickListener() { // from class: cv8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                eva evaVar2 = eva.this;
                evaVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(evaVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = evaVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    evaVar2.g = i4;
                    evaVar2.k(true);
                }
                runnable.run();
            }
        });
        c8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: dv8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                eva.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        eva evaVar;
        uv8 currentPage = getCurrentPage();
        if (currentPage == null || (evaVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = evaVar.d;
        new s1a(this.a, this.c, i, new j71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        dva dvaVar = this.e;
        return dvaVar.h() && dvaVar.d().size() < rd7.w1(this.b).r4.G.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == yhf.h(i).e() : lc2.w(5, rd7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.M3;
        LinearLayout linearLayout = this.I;
        e61 e61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                e61Var.setVisibility(d() ? 8 : 0);
                linearLayout.setVisibility(d() ? 0 : 8);
                this.H = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.K.a(bool.booleanValue(), true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.N3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                r();
                return;
            }
            return;
        }
        if (i == 2) {
            e61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.H = (byte) 60;
            setVisibleHeight(this.c0);
        }
    }

    public final void e() {
        hxc hxcVar;
        if (this.U > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    hxcVar = null;
                    break;
                } else {
                    if (((hxc) d.get(i)).collection_id == this.U) {
                        hxcVar = (hxc) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || hxcVar == null) {
                return;
            }
            this.U = 0;
            this.n.f(hxcVar.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        es0 es0Var = this.h;
        if (es0Var == null || this.n == null) {
            return;
        }
        es0Var.n(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        eva evaVar;
        uv8 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (evaVar = currentPage.e) == null || !evaVar.l(currentPage.L)) {
            return (!this.T || (arrayList = this.W) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - tm6.B(this.H, Math.max(pm.M(240.0f), this.c0) + (-r0.getTop()), 1);
        if (this.c0 < pm.M(240.0f)) {
            translationY += Math.min(pm.M(240.0f) - this.c0, pm.M(this.H));
        }
        return (int) (pm.M(this.H) - translationY);
    }

    public eva getCurrentList() {
        uv8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public a89 getCurrentListView() {
        uv8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public uv8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (uv8) currentView;
    }

    public int getGiftsCount() {
        int i;
        eva evaVar;
        int i2;
        uv8 currentPage = getCurrentPage();
        eva evaVar2 = this.d;
        if (currentPage == null || (evaVar = currentPage.e) == evaVar2) {
            if (evaVar2 != null && (i = evaVar2.n) > 0) {
                return i;
            }
        } else if (evaVar != null && (i2 = evaVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            x8d c2 = rd7.w1(i3).c2(j);
            if (c2 != null) {
                return c2.stargifts_count;
            }
            return 0;
        }
        nlb P0 = rd7.w1(i3).P0(-j);
        if (P0 != null) {
            return P0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        eva evaVar = this.d;
        if (evaVar != null && !evaVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < evaVar.l.size(); i2++) {
                dsb b = vci.b(((btc) evaVar.l.get(i2)).gift);
                if (b != null && hashSet.add(Long.valueOf(b.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(b.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        es0 es0Var = this.h;
        float f = 0.0f;
        if (es0Var.getViewPages() != null) {
            for (View view : es0Var.getViewPages()) {
                if (view instanceof uv8) {
                    f = (((uv8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        rrf rrfVar = this.n;
        if (rrfVar != null) {
            return rrfVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.T) {
            return true;
        }
        uv8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(xjf xjfVar, String str) {
        nv5 nv5Var;
        uv5 uv5Var = this.N;
        if (uv5Var != null && (nv5Var = uv5Var.m) != null) {
            nv5Var.setSoftInputMode(48);
        }
        sk.O(getContext(), this.a, md6.M0(str != null ? 2131750093 : 2131749973, null), str != null ? null : md6.M0(2131749974, null), md6.M0(2131749975, null), str, 12, md6.M0(str != null ? 2131751258 : 2131751676, null), this.f, new b62(xjfVar, (byte) 2));
    }

    public final void j() {
        uv8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void k(bn0 bn0Var, en0 en0Var) {
        eg8 eg8Var = this.y;
        if (eg8Var == null) {
            return;
        }
        zm0 c = bn0Var.c(eg8Var, en0Var, false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        eg8Var.setBackground(c);
    }

    public final void m(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.T != z) {
            rrf rrfVar = this.n;
            if (z) {
                this.W = getCollectionIds();
            } else if (!z2 && (arrayList = this.W) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.W;
                dva dvaVar = this.e;
                dvaVar.l(arrayList3);
                f(false);
                uv8 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? dvaVar.f(currentPage.e.d) + 1 : 0;
                    rrfVar.g(0.0f, f, f);
                }
            }
            this.T = z;
            boolean h = h();
            yga ygaVar = ((cfa) this).e0;
            ygaVar.setReorderSaveShown(h);
            ygaVar.M1(true);
            ygaVar.X0();
            rrfVar.setReordering(z);
            if (z) {
                return;
            }
            bv8 bv8Var = this.V;
            pm.r(bv8Var);
            if (z2 && ((arrayList2 = this.W) == null || !arrayList2.equals(getCollectionIds()))) {
                pm.h3(bv8Var);
            }
            this.W = null;
        }
    }

    public final boolean n(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            dva dvaVar = this.e;
            if (i2 < dvaVar.d().size()) {
                eva e = (i2 < 0 || i2 >= dvaVar.d().size()) ? null : dvaVar.e(((hxc) dvaVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void o() {
        float nextPositionAlpha;
        c31 c31Var;
        es0 es0Var = this.h;
        if (es0Var != null) {
            if (es0Var.getCurrentPosition() == es0Var.getNextPosition()) {
                nextPositionAlpha = n(es0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (es0Var.getNextPositionAlpha() * (n(es0Var.getNextPosition()) ? 1.0f : 0.0f)) + (es0Var.getCurrentPositionAlpha() * (n(es0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float B = tm6.B(this.H, (-frameLayout.getTop()) + this.c0, 1);
            float M = ((pm.M(68.0f) + 2) * nextPositionAlpha) + B;
            boolean z = this.c0 > pm.M(184.0f);
            wn0 wn0Var = this.a0;
            wn0Var.a(z, true);
            float f = wn0Var.e;
            float V1 = pm.V1(pm.M(60.0f) + B, (pm.M(16.0f) * nextPositionAlpha) + B, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.L.setTranslationY(pm.V1(pm.M(60.0f) + M, M, f) - pm.M(200.0f));
            frameLayout.setTranslationY(V1 - this.b0);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || es0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            w31 w31Var = w31.x;
            if (w31Var == null || (c31Var = w31Var.e) == null) {
                return;
            }
            c31Var.updatePosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        jq7.f(i).b(this, jq7.M3);
        jq7.f(i).b(this, jq7.N3);
        jq7.f(i).b(this, 2);
        uv8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        r();
        eva evaVar = this.d;
        if (evaVar != null) {
            evaVar.o = true;
            evaVar.a();
        }
        dva dvaVar = this.e;
        if (dvaVar != null) {
            dvaVar.j = true;
            dvaVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        uv8 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        jq7.f(i).n(this, jq7.M3);
        jq7.f(i).n(this, jq7.N3);
        jq7.f(i).n(this, 2);
        eva evaVar = this.d;
        if (evaVar != null) {
            evaVar.o = false;
        }
        dva dvaVar = this.e;
        if (dvaVar != null) {
            dvaVar.j = false;
        }
    }

    public final void p() {
        e61 e61Var = this.x;
        e61Var.updateColors();
        int i = eve.xi;
        ave aveVar = this.f;
        int j1 = ((cfa) this).e0.j1(eve.u0(i, aveVar));
        if (!(e61Var.getBackground() instanceof ShapeDrawable)) {
            e61Var.setBackground(eve.Z(pm.M(19.0f), j1));
        } else if (((ShapeDrawable) e61Var.getBackground()).getPaint().getColor() != j1) {
            eve.B1(j1, e61Var.getBackground());
            e61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    uv8 uv8Var = (uv8) view;
                    ave aveVar2 = uv8Var.c;
                    if (uv8Var.r != null) {
                        uv8Var.w.setTextColor(eve.u0(eve.A6, aveVar2));
                        uv8Var.x.setTextColor(eve.u0(eve.xi, aveVar2));
                    } else {
                        uv8Var.I.setTextColor(eve.u0(eve.A6, aveVar2));
                        uv8Var.J.setTextColor(eve.u0(eve.s6, aveVar2));
                        uv8Var.K.updateColors();
                    }
                }
            }
        }
        this.J.setTextColor(eve.u0(eve.d5, aveVar));
    }

    public final void q() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof uv8) {
                uv8 uv8Var = (uv8) view;
                za zaVar = uv8Var.f;
                int paddingTop = zaVar.getPaddingTop();
                uv8Var.h();
                int paddingTop2 = paddingTop - zaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pm.K(zaVar, new hv8(uv8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void r() {
        boolean z = !this.e.d().isEmpty() || b();
        es0 es0Var = this.h;
        if (es0Var.getViewPages() != null) {
            for (View view : es0Var.getViewPages()) {
                if (view instanceof uv8) {
                    ((uv8) view).setHasTabs(z);
                }
            }
        }
    }

    public final void s() {
        float f;
        rrf rrfVar = this.n;
        if (rrfVar == null) {
            return;
        }
        float min = Math.min(this.P, getTabsHeight() - pm.M(42.0f));
        float l = Utilities.l(pm.B1(min - this.P, -pm.M(42.0f), 0.0f));
        float V1 = pm.V1(0.9f, 1.0f, l);
        rrfVar.setTranslationY(min);
        rrfVar.setScaleX(V1);
        rrfVar.setScaleY(V1);
        es0 es0Var = this.h;
        if (es0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : es0Var.getViewPages()) {
                if (view instanceof uv8) {
                    f += ((uv8) view).M ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        rrfVar.setAlpha(s3i.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.b0 != i) {
            this.b0 = i;
            o();
        }
    }

    public void setGlassEngine(n15 n15Var) {
        this.S = n15Var;
        es0 es0Var = this.h;
        n15Var.c(es0Var);
        for (View view : es0Var.getViewPages()) {
            if (view instanceof uv8) {
                n15Var.b(((uv8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.P != i) {
            this.P = i;
            q();
            s();
            o();
        }
    }

    public void setReordering(boolean z) {
        uv8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        m(z, true);
    }

    public void setVisibleHeight(int i) {
        this.c0 = i;
        o();
        es0 es0Var = this.h;
        if (es0Var != null) {
            for (View view : es0Var.getViewPages()) {
                if (view instanceof uv8) {
                    ((uv8) view).setVisibleHeight(this.c0);
                }
            }
        }
    }
}
