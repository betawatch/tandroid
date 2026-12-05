// default package

import android.app.Activity;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class w09 extends FrameLayout implements nt7 {
    public static final HashMap W = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final di2 G;
    public final FrameLayout H;
    public int I;
    public ny5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public n25 O;
    public boolean P;
    public int Q;
    public final xz8 R;
    public ArrayList S;
    public final dn0 T;
    public int U;
    public int V;
    public final e a;
    public final int b;
    public final long c;
    public final f4b d;
    public final e4b e;
    public final hvb f;
    public final sr0 h;
    public final lqc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final b61 x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w09(e eVar, Context context, int i, long j, hvb hvbVar, jm0 jm0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        ana anaVar = (ana) this;
        this.R = new xz8(anaVar, (byte) 0);
        this.T = new dn0(0, new a09(anaVar), j63.h, 380L, true);
        this.V = pl.q.y;
        this.a = eVar;
        this.b = i;
        if (uh3.B(j2)) {
            TLRPC.EncryptedChat a1 = kh7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
            if (a1 != null) {
                j2 = a1.user_id;
                this.c = j2;
            } else {
                this.c = j2;
            }
        } else {
            this.c = j2;
        }
        long j3 = j2;
        o4b.v(i, false).M(j3);
        byte b = 1;
        f4b D = o4b.v(i, false).D(j3, true);
        this.d = D;
        e4b C = o4b.v(i, false).C(j3, true);
        this.e = C;
        C.g = D;
        D.o = true;
        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
            D.g = 4;
            D.e = true;
            D.k(true);
        } else if (!D.e || D.g != 783) {
            D.g = 783;
            D.e = true;
            D.k(true);
        }
        D.a();
        this.f = hvbVar;
        sr0 sr0Var = new sr0(anaVar, context, eVar, b);
        this.h = sr0Var;
        sr0Var.setAllowDisallowInterceptTouch(true);
        sr0Var.setAdapter(new e09(anaVar, i, hvbVar));
        addView(sr0Var, j0f.e(-1, -1, rt7.D1));
        lqc k = sr0Var.k(10, true);
        this.n = k;
        k.h(lvb.xi, lvb.G6, lvb.vi, lvb.yi, lvb.s8);
        k.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new a09(anaVar));
        k.setOnTabLongClick(new mg(anaVar, eVar, i, context, hvbVar));
        addView(k, j0f.e(-1, 42, 48));
        yx8 yx8Var = new yx8(context);
        hm0 c = jm0Var.c(yx8Var, new am0(lvb.d6, hvbVar), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        yx8Var.setBackground(c);
        x6f.b(yx8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = j0f.e(-1, 60, 87);
        e.bottomMargin += pl.n;
        addView(frameLayout, e);
        frameLayout.addView(yx8Var, j0f.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = lvb.i6;
        fg0 Y = lvb.Y(lvb.v0(i3, hvbVar), 24, 24);
        fwb M = jwb.M(i3);
        linearLayout.setBackground(Y);
        jwb.j(linearLayout, Y, null, M, hvbVar);
        di2 di2Var = new di2(24, hvbVar, context);
        this.G = di2Var;
        di2Var.b(lvb.h7, lvb.j7, lvb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, j0f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        jwb.X(textView, lvb.j5, hvbVar);
        zt2.q(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, j0f.t(-2, -2, 16, 9, 0, 0, 0));
        yx8Var.addView(linearLayout, j0f.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        x6f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new ie((Object) anaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            di2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || bjc.D(X1) || bjc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746342;
        } else {
            if (j3 >= 0) {
                str2 = ag6.a0(null, null, 2131746340, uh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new no2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(ag6.M0(2131746349, null)));
                spannableStringBuilder2.setSpan(new no2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                b61 b61Var = new b61(hvbVar, context, true);
                this.x = b61Var;
                b61Var.setUseWrapContent(true);
                b61Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                b61Var.setRoundRadius(pl.M(19.0f));
                b61Var.i(spannableStringBuilder, false, true);
                b61Var.setStateListAnimator(null);
                yx8Var.addView(b61Var, j0f.e(-2, -1, 17));
                yx8Var.setOnClickListener(new c09(anaVar, z, i, (byte) 0));
                b61Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, j0f.e(-1, rt7.d3, 87));
                o();
                q();
            }
            i2 = 2131746341;
            str = null;
        }
        str2 = ag6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new no2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(ag6.M0(2131746349, null)));
        spannableStringBuilder22.setSpan(new no2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        b61 b61Var2 = new b61(hvbVar, context, true);
        this.x = b61Var2;
        b61Var2.setUseWrapContent(true);
        b61Var2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        b61Var2.setRoundRadius(pl.M(19.0f));
        b61Var2.i(spannableStringBuilder3, false, true);
        b61Var2.setStateListAnimator(null);
        yx8Var.addView(b61Var2, j0f.e(-2, -1, 17));
        yx8Var.setOnClickListener(new c09(anaVar, z, i, (byte) 0));
        b61Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, j0f.e(-1, rt7.d3, 87));
        o();
        q();
    }

    private ArrayList<Integer> getCollectionIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList d = this.e.d();
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            arrayList.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
        }
        return arrayList;
    }

    public static void k(b8 b8Var, final f4b f4bVar, final Runnable runnable, final int i) {
        b8Var.setOnClickListener(new View.OnClickListener() { // from class: yz8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f4b f4bVar2 = f4b.this;
                f4bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(f4bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = f4bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    f4bVar2.g = i4;
                    f4bVar2.k(true);
                }
                runnable.run();
            }
        });
        b8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: zz8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                f4b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        f4b f4bVar;
        s09 currentPage = getCurrentPage();
        if (currentPage == null || (f4bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = f4bVar.d;
        new z8a(this.a, this.c, i, new h71((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        e4b e4bVar = this.e;
        return e4bVar.h() && e4bVar.d().size() < kh7.s1(this.b).n4.B.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == nic.h(i).e() : ne2.w(5, kh7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.J3;
        LinearLayout linearLayout = this.E;
        b61 b61Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                b61Var.setVisibility(d() ? 8 : 0);
                linearLayout.setVisibility(d() ? 0 : 8);
                this.y = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.G.a(bool.booleanValue(), true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.K3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                q();
                return;
            }
            return;
        }
        if (i == 2) {
            b61Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.y = (byte) 60;
            setVisibleHeight(this.V);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.Q > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i >= d.size()) {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                } else {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.Q) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i < 0 || tL_starGiftCollection == null) {
                return;
            }
            this.Q = 0;
            this.n.e(tL_starGiftCollection.collection_id, i + 1);
        }
    }

    public final void f(boolean z) {
        sr0 sr0Var = this.h;
        if (sr0Var == null || this.n == null) {
            return;
        }
        sr0Var.l(z);
        e();
    }

    public final boolean g() {
        ArrayList arrayList;
        f4b f4bVar;
        s09 currentPage = getCurrentPage();
        if (currentPage == null || !currentPage.h || (f4bVar = currentPage.e) == null || !f4bVar.l(currentPage.I)) {
            return (!this.P || (arrayList = this.S) == null || arrayList.equals(getCollectionIds())) ? false : true;
        }
        return true;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - wx6.y(this.y, Math.max(pl.M(240.0f), this.V) + (-r0.getTop()), 1);
        if (this.V < pl.M(240.0f)) {
            translationY += Math.min(pl.M(240.0f) - this.V, pl.M(this.y));
        }
        return (int) (pl.M(this.y) - translationY);
    }

    public f4b getCurrentList() {
        s09 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public td9 getCurrentListView() {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public s09 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (s09) currentView;
    }

    public int getGiftsCount() {
        int i;
        f4b f4bVar;
        int i2;
        s09 currentPage = getCurrentPage();
        f4b f4bVar2 = this.d;
        if (currentPage == null || (f4bVar = currentPage.e) == f4bVar2) {
            if (f4bVar2 != null && (i = f4bVar2.n) > 0) {
                return i;
            }
        } else if (f4bVar != null && (i2 = f4bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = kh7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = kh7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        f4b f4bVar = this.d;
        if (f4bVar != null && !f4bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < f4bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) f4bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        sr0 sr0Var = this.h;
        float f = 0.0f;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    f = (((s09) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        lqc lqcVar = this.n;
        if (lqcVar != null) {
            return lqcVar.getAlpha();
        }
        return 0.0f;
    }

    public final boolean h() {
        if (this.P) {
            return true;
        }
        s09 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public final void i(fkc fkcVar, String str) {
        gy5 gy5Var;
        Context context = getContext();
        Activity X = pl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        qd[] qdVarArr = new qd[1];
        hvb hvbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        qd qdVar = alertDialog$Builder.a;
        if (str != null) {
            qdVar.S = ag6.M0(2131750166, null);
        } else {
            qdVar.S = ag6.M0(2131750046, null);
            qdVar.U = ag6.M0(2131750047, null);
        }
        h09 h09Var = new h09(this, context, hvbVar);
        h09Var.s0 = true;
        h09Var.setOnEditorActionListener(new gw0(h09Var, fkcVar, qdVarArr, currentFocus, (byte) 1));
        sw6.d0(this.b).O(pl.G0(), true);
        h09Var.setTextSize(1, 18.0f);
        jwb.X(h09Var, lvb.j5, hvbVar);
        jwb.l(h09Var, 34, lvb.Oi, hvbVar);
        h09Var.setHintText(ag6.M0(2131750048, null));
        h09Var.setFocusable(true);
        h09Var.setInputType(147457);
        jwb.F(h09Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        h09Var.setImeOptions(6);
        h09Var.setBackgroundDrawable(null);
        h09Var.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        h09Var.addTextChangedListener(new yy1((View) h09Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        h09Var.setText(str);
        linearLayout.addView(h09Var, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        qdVar.a = pl.M(292.0f);
        alertDialog$Builder.j(ag6.M0(str != null ? 2131751292 : 2131751710, null), new ue8((Object) h09Var, (Object) fkcVar, (byte) 14));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new ab8((byte) 12));
        qdVarArr[0] = qdVar;
        ny5 ny5Var = this.J;
        if (ny5Var != null && (gy5Var = ny5Var.m) != null) {
            gy5Var.setSoftInputMode(48);
        }
        pl.W2(X, this.a.getClassGuid());
        qdVarArr[0].setOnDismissListener(new lf(this, h09Var, X, (byte) 7));
        qdVarArr[0].setOnShowListener(new qg(h09Var, (byte) 5));
        qdVarArr[0].show();
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        qdVar2.c(-1);
        h09Var.setSelection(h09Var.getText().length());
    }

    public final void j() {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f();
        }
        setReorderingCollections(false);
    }

    public final void l(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (this.P != z) {
            lqc lqcVar = this.n;
            if (z) {
                this.S = getCollectionIds();
            } else if (!z2 && (arrayList = this.S) != null && !arrayList.equals(getCollectionIds())) {
                ArrayList arrayList3 = this.S;
                e4b e4bVar = this.e;
                e4bVar.l(arrayList3);
                f(false);
                s09 currentPage = getCurrentPage();
                if (currentPage != null) {
                    int f = currentPage.d ? e4bVar.f(currentPage.e.d) + 1 : 0;
                    lqcVar.f(0.0f, f, f);
                }
            }
            this.P = z;
            boolean h = h();
            bqa bqaVar = ((ana) this).a0;
            bqaVar.setReorderSaveShown(h);
            bqaVar.L1(true);
            bqaVar.U0();
            lqcVar.setReordering(z);
            if (z) {
                return;
            }
            xz8 xz8Var = this.R;
            pl.r(xz8Var);
            if (z2 && ((arrayList2 = this.S) == null || !arrayList2.equals(getCollectionIds()))) {
                pl.e3(xz8Var);
            }
            this.S = null;
        }
    }

    public final boolean m(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            e4b e4bVar = this.e;
            if (i2 < e4bVar.d().size()) {
                f4b e = (i2 < 0 || i2 >= e4bVar.d().size()) ? null : e4bVar.e(((TL_stars.TL_starGiftCollection) e4bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void n() {
        float nextPositionAlpha;
        y21 y21Var;
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            if (sr0Var.getCurrentPosition() == sr0Var.getNextPosition()) {
                nextPositionAlpha = m(sr0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (sr0Var.getNextPositionAlpha() * (m(sr0Var.getNextPosition()) ? 1.0f : 0.0f)) + (sr0Var.getCurrentPositionAlpha() * (m(sr0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float y = wx6.y(this.y, (-frameLayout.getTop()) + this.V, 1);
            float M = ((pl.M(68.0f) + 2) * nextPositionAlpha) + y;
            boolean z = this.V > pl.M(184.0f);
            dn0 dn0Var = this.T;
            dn0Var.a(z, true);
            float f = dn0Var.e;
            float T1 = pl.T1(pl.M(60.0f) + y, (pl.M(16.0f) * nextPositionAlpha) + y, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(pl.T1(pl.M(60.0f) + M, M, f) - pl.M(200.0f));
            frameLayout.setTranslationY(T1 - this.U);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || sr0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            u31 u31Var = u31.x;
            if (u31Var == null || (y21Var = u31Var.e) == null) {
                return;
            }
            y21Var.updatePosition();
        }
    }

    public final void o() {
        b61 b61Var = this.x;
        b61Var.updateColors();
        int i = lvb.Fi;
        hvb hvbVar = this.f;
        int g1 = ((ana) this).a0.g1(lvb.v0(i, hvbVar));
        if (!(b61Var.getBackground() instanceof ShapeDrawable)) {
            b61Var.setBackground(lvb.b0(pl.M(19.0f), g1));
        } else if (((ShapeDrawable) b61Var.getBackground()).getPaint().getColor() != g1) {
            lvb.A1(g1, b61Var.getBackground());
            b61Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    s09 s09Var = (s09) view;
                    hvb hvbVar2 = s09Var.c;
                    if (s09Var.r != null) {
                        s09Var.w.setTextColor(lvb.v0(lvb.G6, hvbVar2));
                        s09Var.x.setTextColor(lvb.v0(lvb.Fi, hvbVar2));
                    } else {
                        s09Var.F.setTextColor(lvb.v0(lvb.G6, hvbVar2));
                        s09Var.G.setTextColor(lvb.v0(lvb.y6, hvbVar2));
                        s09Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(lvb.v0(lvb.j5, hvbVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        rt7.f(i).b(this, rt7.J3);
        rt7.f(i).b(this, rt7.K3);
        rt7.f(i).b(this, 2);
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.g(false);
        }
        f(false);
        q();
        f4b f4bVar = this.d;
        if (f4bVar != null) {
            f4bVar.o = true;
            f4bVar.a();
        }
        e4b e4bVar = this.e;
        if (e4bVar != null) {
            e4bVar.j = true;
            e4bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        s09 currentPage = getCurrentPage();
        j();
        if (currentPage != null) {
            currentPage.f();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        rt7.f(i).n(this, rt7.J3);
        rt7.f(i).n(this, rt7.K3);
        rt7.f(i).n(this, 2);
        f4b f4bVar = this.d;
        if (f4bVar != null) {
            f4bVar.o = false;
        }
        e4b e4bVar = this.e;
        if (e4bVar != null) {
            e4bVar.j = false;
        }
    }

    public final void p() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof s09) {
                s09 s09Var = (s09) view;
                wa waVar = s09Var.f;
                int paddingTop = waVar.getPaddingTop();
                s09Var.h();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    pl.K(waVar, new d09(s09Var, paddingTop2, b));
                }
            }
        }
    }

    public final void q() {
        boolean z = !this.e.d().isEmpty() || b();
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    ((s09) view).setHasTabs(z);
                }
            }
        }
    }

    public final void r() {
        float f;
        lqc lqcVar = this.n;
        if (lqcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - pl.M(42.0f));
        float l = Utilities.l(pl.z1(min - this.L, -pl.M(42.0f), 0.0f));
        float T1 = pl.T1(0.9f, 1.0f, l);
        lqcVar.setTranslationY(min);
        lqcVar.setScaleX(T1);
        lqcVar.setScaleY(T1);
        sr0 sr0Var = this.h;
        if (sr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    f += ((s09) view).J ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        lqcVar.setAlpha(p1f.a(f, 0.0f, 1.0f) * l);
    }

    public void setButtonOffset(int i) {
        if (this.U != i) {
            this.U = i;
            n();
        }
    }

    public void setGlassEngine(n25 n25Var) {
        this.O = n25Var;
        sr0 sr0Var = this.h;
        n25Var.c(sr0Var);
        for (View view : sr0Var.getViewPages()) {
            if (view instanceof s09) {
                n25Var.b(((s09) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            p();
            r();
            n();
        }
    }

    public void setReordering(boolean z) {
        s09 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        l(z, true);
    }

    public void setVisibleHeight(int i) {
        this.V = i;
        n();
        sr0 sr0Var = this.h;
        if (sr0Var != null) {
            for (View view : sr0Var.getViewPages()) {
                if (view instanceof s09) {
                    ((s09) view).setVisibleHeight(this.V);
                }
            }
        }
    }
}
