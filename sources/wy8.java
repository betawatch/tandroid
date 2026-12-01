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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class wy8 extends FrameLayout implements jr7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final qh2 G;
    public final FrameLayout H;
    public int I;
    public ix5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public k15 O;
    public boolean P;
    public int Q;
    public final xx8 R;
    public final qm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final z1b d;
    public final x1b e;
    public final ysb f;
    public final fr0 h;
    public final wnc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final o51 x;
    public byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wy8(e eVar, Context context, int i, long j, ysb ysbVar, wl0 wl0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        bla blaVar = (bla) this;
        this.R = new xx8(blaVar, (byte) 0);
        this.S = new qm0(0, new ay8(blaVar), q53.h, 380L, true);
        this.U = gl.q.y;
        this.a = eVar;
        this.b = i;
        if (bh3.B(j2)) {
            TLRPC.EncryptedChat a1 = fg7.s1(i).a1(Integer.valueOf((int) (4294967295L & j2)));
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
        i2b.v(i, false).M(j3);
        byte b = 1;
        z1b D = i2b.v(i, false).D(j3, true);
        this.d = D;
        x1b C = i2b.v(i, false).C(j3, true);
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
        this.f = ysbVar;
        fr0 fr0Var = new fr0(blaVar, context, eVar, b);
        this.h = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        fr0Var.setAdapter(new ey8(blaVar, i, ysbVar));
        addView(fr0Var, uxe.e(-1, -1, nr7.D1));
        wnc k = fr0Var.k(10, true);
        this.n = k;
        k.h(ctb.xi, ctb.G6, ctb.vi, ctb.yi, ctb.s8);
        k.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new ay8(blaVar));
        k.setOnTabLongClick(new dg(blaVar, eVar, i, context, ysbVar));
        addView(k, uxe.e(-1, 42, 48));
        aw8 aw8Var = new aw8(context);
        ul0 c = wl0Var.c(aw8Var, new nl0(ctb.d6, ysbVar), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        aw8Var.setBackground(c);
        f4f.b(aw8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = uxe.e(-1, 60, 87);
        e.bottomMargin += gl.n;
        addView(frameLayout, e);
        frameLayout.addView(aw8Var, uxe.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = ctb.i6;
        rf0 Y = ctb.Y(ctb.v0(i3, ysbVar), 24, 24);
        wtb M = aub.M(i3);
        linearLayout.setBackground(Y);
        aub.j(linearLayout, Y, null, M, ysbVar);
        qh2 qh2Var = new qh2(24, ysbVar, context);
        this.G = qh2Var;
        qh2Var.b(ctb.h7, ctb.j7, ctb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(qh2Var, uxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        aub.X(textView, ctb.j5, ysbVar);
        et2.q(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, uxe.t(-2, -2, 16, 9, 0, 0, 0));
        aw8Var.addView(linearLayout, uxe.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        f4f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new zd((Object) blaVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            qh2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || ogc.D(X1) || ogc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746387;
        } else {
            if (j3 >= 0) {
                str2 = ve6.a0(null, null, 2131746385, bh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new zn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(ve6.M0(2131746394, null)));
                spannableStringBuilder2.setSpan(new zn2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                o51 o51Var = new o51(ysbVar, context, true);
                this.x = o51Var;
                o51Var.setUseWrapContent(true);
                o51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                o51Var.setRoundRadius(gl.M(19.0f));
                o51Var.i(spannableStringBuilder, false, true);
                o51Var.setStateListAnimator(null);
                aw8Var.addView(o51Var, uxe.e(-2, -1, 17));
                aw8Var.setOnClickListener(new cy8(blaVar, z, i, (byte) 0));
                o51Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, uxe.e(-1, nr7.d3, 87));
                m();
                o();
            }
            i2 = 2131746386;
            str = null;
        }
        str2 = ve6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new zn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(ve6.M0(2131746394, null)));
        spannableStringBuilder22.setSpan(new zn2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        o51 o51Var2 = new o51(ysbVar, context, true);
        this.x = o51Var2;
        o51Var2.setUseWrapContent(true);
        o51Var2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        o51Var2.setRoundRadius(gl.M(19.0f));
        o51Var2.i(spannableStringBuilder3, false, true);
        o51Var2.setStateListAnimator(null);
        aw8Var.addView(o51Var2, uxe.e(-2, -1, 17));
        aw8Var.setOnClickListener(new cy8(blaVar, z, i, (byte) 0));
        o51Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, uxe.e(-1, nr7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final z1b z1bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: yx8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z1b z1bVar2 = z1b.this;
                z1bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(z1bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = z1bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    z1bVar2.g = i4;
                    z1bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: zx8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                z1b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        z1b z1bVar;
        sy8 currentPage = getCurrentPage();
        if (currentPage == null || (z1bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = z1bVar.d;
        new c7a(this.a, this.c, i, new u61((Object) this, i, (Object) currentPage, (byte) 3)).show();
    }

    public final boolean b() {
        x1b x1bVar = this.e;
        return x1bVar.h() && x1bVar.d().size() < fg7.s1(this.b).l4.z.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == bgc.h(i).e() : ae2.w(5, fg7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.H3;
        LinearLayout linearLayout = this.E;
        o51 o51Var = this.x;
        long j = this.c;
        if (i == i3) {
            if (((Long) objArr[0]).longValue() == j) {
                o51Var.setVisibility(d() ? 8 : 0);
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
        if (i == nr7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                o();
                return;
            }
            return;
        }
        if (i == 2) {
            o51Var.setVisibility(d() ? 8 : 0);
            linearLayout.setVisibility(d() ? 0 : 8);
            this.y = (byte) 60;
            setVisibleHeight(this.U);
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
        fr0 fr0Var = this.h;
        if (fr0Var == null || this.n == null) {
            return;
        }
        fr0Var.l(z);
        e();
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        sy8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - sw6.y(this.y, Math.max(gl.M(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < gl.M(240.0f)) {
            translationY += Math.min(gl.M(240.0f) - this.U, gl.M(this.y));
        }
        return (int) (gl.M(this.y) - translationY);
    }

    public z1b getCurrentList() {
        sy8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public tb9 getCurrentListView() {
        sy8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public sy8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (sy8) currentView;
    }

    public int getGiftsCount() {
        int i;
        z1b z1bVar;
        int i2;
        sy8 currentPage = getCurrentPage();
        z1b z1bVar2 = this.d;
        if (currentPage == null || (z1bVar = currentPage.e) == z1bVar2) {
            if (z1bVar2 != null && (i = z1bVar2.n) > 0) {
                return i;
            }
        } else if (z1bVar != null && (i2 = z1bVar.n) > 0) {
            return i2;
        }
        long j = this.c;
        int i3 = this.b;
        if (j >= 0) {
            TLRPC.UserFull Y1 = fg7.s1(i3).Y1(j);
            if (Y1 != null) {
                return Y1.stargifts_count;
            }
            return 0;
        }
        TLRPC.ChatFull N0 = fg7.s1(i3).N0(-j);
        if (N0 != null) {
            return N0.stargifts_count;
        }
        return 0;
    }

    public long getLastEmojisHash() {
        long j = 0;
        z1b z1bVar = this.d;
        if (z1bVar != null && !z1bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < z1bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) z1bVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        fr0 fr0Var = this.h;
        float f = 0.0f;
        if (fr0Var.getViewPages() != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof sy8) {
                    f = (((sy8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        wnc wncVar = this.n;
        if (wncVar != null) {
            return wncVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(shc shcVar, String str) {
        cx5 cx5Var;
        Context context = getContext();
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        hd[] hdVarArr = new hd[1];
        ysb ysbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        hd hdVar = alertDialog$Builder.a;
        if (str != null) {
            hdVar.S = ve6.M0(2131750166, null);
        } else {
            hdVar.S = ve6.M0(2131750046, null);
            hdVar.U = ve6.M0(2131750047, null);
        }
        hy8 hy8Var = new hy8(this, context, ysbVar);
        hy8Var.s0 = true;
        hy8Var.setOnEditorActionListener(new tv0(hy8Var, shcVar, hdVarArr, currentFocus, (byte) 1));
        ov6.d0(this.b).O(gl.G0(), true);
        hy8Var.setTextSize(1, 18.0f);
        aub.X(hy8Var, ctb.j5, ysbVar);
        aub.l(hy8Var, 34, ctb.Oi, ysbVar);
        hy8Var.setHintText(ve6.M0(2131750048, null));
        hy8Var.setFocusable(true);
        hy8Var.setInputType(147457);
        aub.F(hy8Var, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        hy8Var.setImeOptions(6);
        hy8Var.setBackgroundDrawable(null);
        hy8Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        hy8Var.addTextChangedListener(new ly1((View) hy8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        hy8Var.setText(str);
        linearLayout.addView(hy8Var, uxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder.j(ve6.M0(str != null ? 2131751292 : 2131751710, null), new vc8((Object) hy8Var, (Object) shcVar, (byte) 14));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new ze8((byte) 8));
        hdVarArr[0] = hdVar;
        ix5 ix5Var = this.J;
        if (ix5Var != null && (cx5Var = ix5Var.m) != null) {
            cx5Var.setSoftInputMode(48);
        }
        gl.V2(X, this.a.getClassGuid());
        hdVarArr[0].setOnDismissListener(new bf(this, hy8Var, X, (byte) 7));
        hdVarArr[0].setOnShowListener(new hg(hy8Var, (byte) 5));
        hdVarArr[0].show();
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.c(-1);
        hy8Var.setSelection(hy8Var.getText().length());
    }

    public final void i() {
        sy8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            x1b x1bVar = this.e;
            if (i2 < x1bVar.d().size()) {
                z1b e = (i2 < 0 || i2 >= x1bVar.d().size()) ? null : x1bVar.e(((TL_stars.TL_starGiftCollection) x1bVar.d().get(i2)).collection_id);
                if (e != null) {
                    return e.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void l() {
        float nextPositionAlpha;
        l21 l21Var;
        fr0 fr0Var = this.h;
        if (fr0Var != null) {
            if (fr0Var.getCurrentPosition() == fr0Var.getNextPosition()) {
                nextPositionAlpha = k(fr0Var.getCurrentPosition()) ? 1.0f : 0.0f;
            } else {
                nextPositionAlpha = (fr0Var.getNextPositionAlpha() * (k(fr0Var.getNextPosition()) ? 1.0f : 0.0f)) + (fr0Var.getCurrentPositionAlpha() * (k(fr0Var.getCurrentPosition()) ? 1.0f : 0.0f));
            }
            FrameLayout frameLayout = this.r;
            float y = sw6.y(this.y, (-frameLayout.getTop()) + this.U, 1);
            float M = ((gl.M(68.0f) + 2) * nextPositionAlpha) + y;
            boolean z = this.U > gl.M(184.0f);
            qm0 qm0Var = this.S;
            qm0Var.a(z, true);
            float f = qm0Var.e;
            float S1 = gl.S1(gl.M(60.0f) + y, (gl.M(16.0f) * nextPositionAlpha) + y, f);
            float f2 = (1.0f - nextPositionAlpha) * f;
            this.H.setTranslationY(gl.S1(gl.M(60.0f) + M, M, f) - gl.M(200.0f));
            frameLayout.setTranslationY(S1 - this.T);
            frameLayout.setAlpha(f2);
            frameLayout.setVisibility(f2 <= 0.0f ? 4 : 0);
            this.x.i((!this.e.h() || fr0Var.getPositionAnimated() < 0.5f) ? this.s : this.w, true, true);
            h31 h31Var = h31.x;
            if (h31Var == null || (l21Var = h31Var.e) == null) {
                return;
            }
            l21Var.updatePosition();
        }
    }

    public final void m() {
        o51 o51Var = this.x;
        o51Var.updateColors();
        int i = ctb.Fi;
        ysb ysbVar = this.f;
        int c1 = ((bla) this).W.c1(ctb.v0(i, ysbVar));
        if (!(o51Var.getBackground() instanceof ShapeDrawable)) {
            o51Var.setBackground(ctb.b0(gl.M(19.0f), c1));
        } else if (((ShapeDrawable) o51Var.getBackground()).getPaint().getColor() != c1) {
            ctb.A1(c1, o51Var.getBackground());
            o51Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    sy8 sy8Var = (sy8) view;
                    ysb ysbVar2 = sy8Var.c;
                    if (sy8Var.r != null) {
                        sy8Var.w.setTextColor(ctb.v0(ctb.G6, ysbVar2));
                        sy8Var.x.setTextColor(ctb.v0(ctb.Fi, ysbVar2));
                    } else {
                        sy8Var.F.setTextColor(ctb.v0(ctb.G6, ysbVar2));
                        sy8Var.G.setTextColor(ctb.v0(ctb.y6, ysbVar2));
                        sy8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(ctb.v0(ctb.j5, ysbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof sy8) {
                sy8 sy8Var = (sy8) view;
                va vaVar = sy8Var.f;
                int paddingTop = vaVar.getPaddingTop();
                sy8Var.g();
                int paddingTop2 = paddingTop - vaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(vaVar, new dy8(sy8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        fr0 fr0Var = this.h;
        if (fr0Var.getViewPages() != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof sy8) {
                    ((sy8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        nr7.f(i).b(this, nr7.H3);
        nr7.f(i).b(this, nr7.I3);
        nr7.f(i).b(this, 2);
        sy8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        z1b z1bVar = this.d;
        if (z1bVar != null) {
            z1bVar.o = true;
            z1bVar.a();
        }
        x1b x1bVar = this.e;
        if (x1bVar != null) {
            x1bVar.j = true;
            x1bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        sy8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        nr7.f(i).n(this, nr7.H3);
        nr7.f(i).n(this, nr7.I3);
        nr7.f(i).n(this, 2);
        z1b z1bVar = this.d;
        if (z1bVar != null) {
            z1bVar.o = false;
        }
        x1b x1bVar = this.e;
        if (x1bVar != null) {
            x1bVar.j = false;
        }
    }

    public final void p() {
        float f;
        wnc wncVar = this.n;
        if (wncVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - gl.M(42.0f));
        float l = Utilities.l(gl.y1(min - this.L, -gl.M(42.0f), 0.0f));
        float S1 = gl.S1(0.9f, 1.0f, l);
        wncVar.setTranslationY(min);
        wncVar.setScaleX(S1);
        wncVar.setScaleY(S1);
        fr0 fr0Var = this.h;
        if (fr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof sy8) {
                    f += ((sy8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        wncVar.setAlpha(aze.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(k15 k15Var) {
        this.O = k15Var;
        fr0 fr0Var = this.h;
        k15Var.c(fr0Var);
        for (View view : fr0Var.getViewPages()) {
            if (view instanceof sy8) {
                k15Var.b(((sy8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            n();
            p();
            l();
        }
    }

    public void setReordering(boolean z) {
        sy8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.setReordering(z);
        }
    }

    public void setReorderingCollections(boolean z) {
        if (this.P != z) {
            this.P = z;
            q(g());
            this.n.setReordering(z);
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new c96(profileActivity, (byte) 28));
                }
            }
            if (z) {
                return;
            }
            xx8 xx8Var = this.R;
            gl.r(xx8Var);
            gl.d3(xx8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        fr0 fr0Var = this.h;
        if (fr0Var != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof sy8) {
                    ((sy8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
