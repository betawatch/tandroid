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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class xy8 extends FrameLayout implements kr7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final qh2 G;
    public final FrameLayout H;
    public int I;
    public hx5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public j15 O;
    public boolean P;
    public int Q;
    public final yx8 R;
    public final qm0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final a2b d;
    public final z1b e;
    public final atb f;
    public final fr0 h;
    public final aoc n;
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
    public xy8(e eVar, Context context, int i, long j, atb atbVar, wl0 wl0Var) {
        super(context);
        String str;
        int i2;
        String str2;
        long j2 = j;
        this.I = -1;
        cla claVar = (cla) this;
        this.R = new yx8(claVar, (byte) 0);
        this.S = new qm0(0, new by8(claVar), q53.h, 380L, true);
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
        j2b.v(i, false).M(j3);
        byte b = 1;
        a2b D = j2b.v(i, false).D(j3, true);
        this.d = D;
        z1b C = j2b.v(i, false).C(j3, true);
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
        this.f = atbVar;
        fr0 fr0Var = new fr0(claVar, context, eVar, b);
        this.h = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        fr0Var.setAdapter(new fy8(claVar, i, atbVar));
        addView(fr0Var, vxe.e(-1, -1, or7.D1));
        aoc k = fr0Var.k(10, true);
        this.n = k;
        k.h(etb.xi, etb.G6, etb.vi, etb.yi, etb.s8);
        k.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        k.setClipToPadding(false);
        k.r = 12;
        k.setPreTabClick(new by8(claVar));
        k.setOnTabLongClick(new dg(claVar, eVar, i, context, atbVar));
        addView(k, vxe.e(-1, 42, 48));
        bw8 bw8Var = new bw8(context);
        ul0 c = wl0Var.c(bw8Var, new nl0(etb.d6, atbVar), false);
        c.r(gl.M(8.0f));
        c.s(gl.M(22.0f));
        bw8Var.setBackground(c);
        g4f.b(bw8Var, 0.02f, 1.2f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        FrameLayout.LayoutParams e = vxe.e(-1, 60, 87);
        e.bottomMargin += gl.n;
        addView(frameLayout, e);
        frameLayout.addView(bw8Var, vxe.e(-2, 60, 1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.H = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = etb.i6;
        rf0 Y = etb.Y(etb.v0(i3, atbVar), 24, 24);
        ytb M = cub.M(i3);
        linearLayout.setBackground(Y);
        cub.j(linearLayout, Y, null, M, atbVar);
        qh2 qh2Var = new qh2(24, atbVar, context);
        this.G = qh2Var;
        qh2Var.b(etb.h7, etb.j7, etb.k7);
        qh2Var.setDrawUnchecked(true);
        qh2Var.a(false, false);
        qh2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(qh2Var, vxe.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.F = textView;
        cub.X(textView, etb.j5, atbVar);
        et2.q(14.0f, 1, 2131750208, textView, null);
        linearLayout.addView(textView, vxe.t(-2, -2, 16, 9, 0, 0, 0));
        bw8Var.addView(linearLayout, vxe.d(-2, 38.0f, 17, 0.0f, 6.0f, 0.0f, 6.0f));
        g4f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new zd((Object) claVar, (Object) eVar, i, (byte) 13));
        Boolean bool = D.h;
        if (bool != null) {
            qh2Var.a(bool.booleanValue(), false);
        }
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j3));
        boolean z = j3 < 0 || !(X1 == null || rgc.D(X1) || rgc.v(X1));
        if (!z) {
            str = null;
            i2 = 2131746385;
        } else {
            if (j3 >= 0) {
                str2 = ue6.a0(null, null, 2131746383, bh3.s(j3));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ".concat(str2));
                spannableStringBuilder.setSpan(new zn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
                this.s = spannableStringBuilder;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ".concat(ue6.M0(2131746392, null)));
                spannableStringBuilder2.setSpan(new zn2(R.drawable.filled_add_album, 0), 0, 1, 33);
                this.w = spannableStringBuilder2;
                o51 o51Var = new o51(atbVar, context, true);
                this.x = o51Var;
                o51Var.setUseWrapContent(true);
                o51Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
                o51Var.setRoundRadius(gl.M(19.0f));
                o51Var.i(spannableStringBuilder, false, true);
                o51Var.setStateListAnimator(null);
                bw8Var.addView(o51Var, vxe.e(-2, -1, 17));
                bw8Var.setOnClickListener(new dy8(claVar, z, i, (byte) 0));
                o51Var.setVisibility(!d() ? 8 : 0);
                linearLayout.setVisibility(!d() ? 0 : 8);
                this.y = (byte) 60;
                addView(frameLayout2, vxe.e(-1, or7.d3, 87));
                m();
                o();
            }
            i2 = 2131746384;
            str = null;
        }
        str2 = ue6.M0(i2, str);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("G ".concat(str2));
        spannableStringBuilder3.setSpan(new zn2(R.drawable.filled_gift_simple, 0), 0, 1, 33);
        this.s = spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ".concat(ue6.M0(2131746392, null)));
        spannableStringBuilder22.setSpan(new zn2(R.drawable.filled_add_album, 0), 0, 1, 33);
        this.w = spannableStringBuilder22;
        o51 o51Var2 = new o51(atbVar, context, true);
        this.x = o51Var2;
        o51Var2.setUseWrapContent(true);
        o51Var2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        o51Var2.setRoundRadius(gl.M(19.0f));
        o51Var2.i(spannableStringBuilder3, false, true);
        o51Var2.setStateListAnimator(null);
        bw8Var.addView(o51Var2, vxe.e(-2, -1, 17));
        bw8Var.setOnClickListener(new dy8(claVar, z, i, (byte) 0));
        o51Var2.setVisibility(!d() ? 8 : 0);
        linearLayout.setVisibility(!d() ? 0 : 8);
        this.y = (byte) 60;
        addView(frameLayout2, vxe.e(-1, or7.d3, 87));
        m();
        o();
    }

    public static void j(a8 a8Var, final a2b a2bVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() { // from class: zx8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a2b a2bVar2 = a2b.this;
                a2bVar2.getClass();
                short s = i;
                int i2 = (s & 15) != 0 ? 15 : (s & 768) != 0 ? 768 : 0;
                int flag = TLObject.setFlag(a2bVar2.g & i2, s, !TLObject.hasFlag(r2, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i3 = a2bVar2.g;
                int i4 = ((~i2) & i3) | flag;
                if (i3 != i4) {
                    a2bVar2.g = i4;
                    a2bVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: ay8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                a2b.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        a2b a2bVar;
        ty8 currentPage = getCurrentPage();
        if (currentPage == null || (a2bVar = currentPage.e) == null || !currentPage.d) {
            return;
        }
        int i = a2bVar.d;
        new d7a(this.a, this.c, i, new u61((Object) this, i, (Object) currentPage, (byte) 4)).show();
    }

    public final boolean b() {
        z1b z1bVar = this.e;
        return z1bVar.h() && z1bVar.d().size() < fg7.s1(this.b).l4.z.f();
    }

    public final boolean c() {
        long j = this.c;
        int i = this.b;
        return j >= 0 ? j == 0 || j == dgc.h(i).e() : ae2.w(5, fg7.s1(i).M0(Long.valueOf(-j)));
    }

    public final boolean d() {
        return this.c < 0 && this.d.h != null;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.H3;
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
        if (i == or7.I3) {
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
        ty8 currentPage = getCurrentPage();
        return currentPage != null && currentPage.h;
    }

    public int getBottomOffset() {
        float translationY = this.r.getTranslationY() - rw6.y(this.y, Math.max(gl.M(240.0f), this.U) + (-r0.getTop()), 1);
        if (this.U < gl.M(240.0f)) {
            translationY += Math.min(gl.M(240.0f) - this.U, gl.M(this.y));
        }
        return (int) (gl.M(this.y) - translationY);
    }

    public a2b getCurrentList() {
        ty8 currentPage = getCurrentPage();
        return currentPage != null ? currentPage.e : this.d;
    }

    public ub9 getCurrentListView() {
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public ty8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (ty8) currentView;
    }

    public int getGiftsCount() {
        int i;
        a2b a2bVar;
        int i2;
        ty8 currentPage = getCurrentPage();
        a2b a2bVar2 = this.d;
        if (currentPage == null || (a2bVar = currentPage.e) == a2bVar2) {
            if (a2bVar2 != null && (i = a2bVar2.n) > 0) {
                return i;
            }
        } else if (a2bVar != null && (i2 = a2bVar.n) > 0) {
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
        a2b a2bVar = this.d;
        if (a2bVar != null && !a2bVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < a2bVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) a2bVar.l.get(i2)).gift.getDocument();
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
                if (view instanceof ty8) {
                    f = (((ty8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        aoc aocVar = this.n;
        if (aocVar != null) {
            return aocVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(vhc vhcVar, String str) {
        bx5 bx5Var;
        Context context = getContext();
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        hd[] hdVarArr = new hd[1];
        atb atbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        hd hdVar = alertDialog$Builder.a;
        if (str != null) {
            hdVar.S = ue6.M0(2131750166, null);
        } else {
            hdVar.S = ue6.M0(2131750046, null);
            hdVar.U = ue6.M0(2131750047, null);
        }
        iy8 iy8Var = new iy8(this, context, atbVar);
        iy8Var.s0 = true;
        iy8Var.setOnEditorActionListener(new tv0(iy8Var, vhcVar, hdVarArr, currentFocus, (byte) 1));
        nv6.d0(this.b).O(gl.G0(), true);
        iy8Var.setTextSize(1, 18.0f);
        cub.X(iy8Var, etb.j5, atbVar);
        cub.l(iy8Var, 34, etb.Oi, atbVar);
        iy8Var.setHintText(ue6.M0(2131750048, null));
        iy8Var.setFocusable(true);
        iy8Var.setInputType(147457);
        cub.F(iy8Var, etb.k6, etb.l6, etb.p7, atbVar);
        iy8Var.setImeOptions(6);
        iy8Var.setBackgroundDrawable(null);
        iy8Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        iy8Var.addTextChangedListener(new ly1((View) iy8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        iy8Var.setText(str);
        linearLayout.addView(iy8Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder.j(ue6.M0(str != null ? 2131751292 : 2131751710, null), new wc8((Object) iy8Var, (Object) vhcVar, (byte) 14));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new af8((byte) 8));
        hdVarArr[0] = hdVar;
        hx5 hx5Var = this.J;
        if (hx5Var != null && (bx5Var = hx5Var.m) != null) {
            bx5Var.setSoftInputMode(48);
        }
        gl.V2(X, this.a.getClassGuid());
        hdVarArr[0].setOnDismissListener(new bf(this, iy8Var, X, (byte) 7));
        hdVarArr[0].setOnShowListener(new hg(iy8Var, (byte) 5));
        hdVarArr[0].show();
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        hdVar2.c(-1);
        iy8Var.setSelection(iy8Var.getText().length());
    }

    public final void i() {
        ty8 currentPage = getCurrentPage();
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
            z1b z1bVar = this.e;
            if (i2 < z1bVar.d().size()) {
                a2b e = (i2 < 0 || i2 >= z1bVar.d().size()) ? null : z1bVar.e(((TL_stars.TL_starGiftCollection) z1bVar.d().get(i2)).collection_id);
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
            float y = rw6.y(this.y, (-frameLayout.getTop()) + this.U, 1);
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
        int i = etb.Fi;
        atb atbVar = this.f;
        int c1 = ((cla) this).W.c1(etb.v0(i, atbVar));
        if (!(o51Var.getBackground() instanceof ShapeDrawable)) {
            o51Var.setBackground(etb.b0(gl.M(19.0f), c1));
        } else if (((ShapeDrawable) o51Var.getBackground()).getPaint().getColor() != c1) {
            etb.A1(c1, o51Var.getBackground());
            o51Var.invalidate();
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    ty8 ty8Var = (ty8) view;
                    atb atbVar2 = ty8Var.c;
                    if (ty8Var.r != null) {
                        ty8Var.w.setTextColor(etb.v0(etb.G6, atbVar2));
                        ty8Var.x.setTextColor(etb.v0(etb.Fi, atbVar2));
                    } else {
                        ty8Var.F.setTextColor(etb.v0(etb.G6, atbVar2));
                        ty8Var.G.setTextColor(etb.v0(etb.y6, atbVar2));
                        ty8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(etb.v0(etb.j5, atbVar));
    }

    public final void n() {
        byte b = 0;
        for (View view : this.h.getViewPages()) {
            if (view instanceof ty8) {
                ty8 ty8Var = (ty8) view;
                va vaVar = ty8Var.f;
                int paddingTop = vaVar.getPaddingTop();
                ty8Var.g();
                int paddingTop2 = paddingTop - vaVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    gl.K(vaVar, new ey8(ty8Var, paddingTop2, b));
                }
            }
        }
    }

    public final void o() {
        boolean z = !this.e.d().isEmpty() || b();
        fr0 fr0Var = this.h;
        if (fr0Var.getViewPages() != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    ((ty8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        or7.f(i).b(this, or7.H3);
        or7.f(i).b(this, or7.I3);
        or7.f(i).b(this, 2);
        ty8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        a2b a2bVar = this.d;
        if (a2bVar != null) {
            a2bVar.o = true;
            a2bVar.a();
        }
        z1b z1bVar = this.e;
        if (z1bVar != null) {
            z1bVar.j = true;
            z1bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ty8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        or7.f(i).n(this, or7.H3);
        or7.f(i).n(this, or7.I3);
        or7.f(i).n(this, 2);
        a2b a2bVar = this.d;
        if (a2bVar != null) {
            a2bVar.o = false;
        }
        z1b z1bVar = this.e;
        if (z1bVar != null) {
            z1bVar.j = false;
        }
    }

    public final void p() {
        float f;
        aoc aocVar = this.n;
        if (aocVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - gl.M(42.0f));
        float l = Utilities.l(gl.y1(min - this.L, -gl.M(42.0f), 0.0f));
        float S1 = gl.S1(0.9f, 1.0f, l);
        aocVar.setTranslationY(min);
        aocVar.setScaleX(S1);
        aocVar.setScaleY(S1);
        fr0 fr0Var = this.h;
        if (fr0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    f += ((ty8) view).I ? 1.0f : 0.0f;
                }
            }
        } else {
            f = 0.0f;
        }
        aocVar.setAlpha(bze.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(j15 j15Var) {
        this.O = j15Var;
        fr0 fr0Var = this.h;
        j15Var.c(fr0Var);
        for (View view : fr0Var.getViewPages()) {
            if (view instanceof ty8) {
                j15Var.b(((ty8) view).f);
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
        ty8 currentPage = getCurrentPage();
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
                    profileActivity.k3(false);
                    gl.d3(new b96(profileActivity, (byte) 28));
                }
            }
            if (z) {
                return;
            }
            yx8 yx8Var = this.R;
            gl.r(yx8Var);
            gl.d3(yx8Var);
        }
    }

    public void setVisibleHeight(int i) {
        this.U = i;
        l();
        fr0 fr0Var = this.h;
        if (fr0Var != null) {
            for (View view : fr0Var.getViewPages()) {
                if (view instanceof ty8) {
                    ((ty8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
