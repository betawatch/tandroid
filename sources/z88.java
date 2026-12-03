// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z88 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public y88 E;
    public final f98 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public oi9 K;
    public TL_stars.StarGift L;
    public final ArrayList M;
    public final HashMap N;
    public final SpannableStringBuilder O;
    public final String P;
    public final String Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public int V;
    public int W;
    public final e98 a;
    public int a0;
    public final p88 b;
    public int b0;
    public final l95 c;
    public int c0;
    public final s88 d;
    public int d0;
    public final dm4 e;
    public int e0;
    public c98 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public final ArrayList m0;
    public long n;
    public final boolean n0;
    public int o0;
    public w88 p0;
    public final /* synthetic */ g98 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final u88 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z88(g98 g98Var, Context context, final int i) {
        super(context);
        qo5 qo5Var;
        rtb rtbVar;
        rtb rtbVar2;
        rtb rtbVar3;
        int i2;
        rtb rtbVar4;
        this.q0 = g98Var;
        Object[] objArr = 0;
        this.e = new dm4((byte) 15, false);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.L = null;
        this.M = new ArrayList();
        this.N = new HashMap();
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = 0;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = new ArrayList();
        this.n0 = i;
        c();
        Context context2 = getContext();
        rtb resourceProvider = g98Var.getResourceProvider();
        im0 im0Var = g98Var.H;
        p88 p88Var = new p88(this, context2, resourceProvider, i);
        this.b = p88Var;
        p88Var.setClipToPadding(false);
        p88Var.setSections(true);
        ((yd3) p88Var.getItemAnimator()).m = false;
        getContext();
        l95 l95Var = new l95(3);
        this.c = l95Var;
        l95Var.O = new as1(this, (byte) 11);
        p88Var.i(new wr(this, (byte) 8));
        p88Var.setLayoutManager(l95Var);
        s88 s88Var = new s88(this, context, i);
        this.d = s88Var;
        p88Var.setAdapter(s88Var);
        p88Var.setOnItemClickListener(new zb9() { // from class: n88
            @Override // zb9
            public final void c(int i3, View view) {
                e98 e98Var;
                z88 z88Var;
                int i4;
                int i5;
                z88 z88Var2 = z88.this;
                g98 g98Var2 = z88Var2.q0;
                ArrayList arrayList = z88Var2.m0;
                if (view instanceof y88) {
                    y88 y88Var = (y88) view;
                    boolean z = z88Var2.n0;
                    if (z88Var2.p0 == null) {
                        bm bmVar = y88Var.c;
                        n6a[] n6aVarArr = new n6a[1];
                        float M = ol.M(330.0f);
                        Point point = ol.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(ol.M(324.0f), point.x * 0.95f);
                        if (bmVar != null) {
                            bmVar.f();
                            y88Var.c();
                            Rect rect = ol.Q;
                            rect.set(bmVar.getBounds());
                            i5 = z ? (ol.M(12.0f) + (-rect.centerY())) - min : (-(y88Var.getHeight() - rect.centerY())) - ol.M(16.0f);
                            i4 = ol.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        v88 v88Var = new v88(z88Var2, g98Var2, z88Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, g98Var2.getResourceProvider(), z ? 24 : 16, y88Var.a(), y88Var, n6aVarArr);
                        v88Var.h1 = true;
                        long j = z88Var2.n;
                        v88Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        v88Var.setSaveState(3);
                        v88Var.y(bmVar, y88Var);
                        w88 w88Var = new w88(z88Var2, v88Var);
                        z88Var2.p0 = w88Var;
                        n6aVarArr[0] = w88Var;
                        w88Var.showAsDropDown(y88Var, 0, i6, (of6.a0 ? 3 : 5) | 48);
                        n6aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = z88Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    z88Var2.h = -1;
                    z88Var2.n = 0L;
                    z88Var2.r = null;
                    z88Var2.s = null;
                    z88Var2.J = null;
                    z88Var2.i();
                    if (!z2) {
                        g98Var2.h.i();
                    }
                    y88 y88Var2 = z88Var2.E;
                    if (y88Var2 != null) {
                        y88Var2.b(true);
                    }
                    z88Var2.j(true);
                    z88Var2.f(true);
                    z88 z88Var3 = g98Var2.n;
                    if (z88Var3 == null || (e98Var = z88Var3.a) == null || (z88Var = g98Var2.h) == null) {
                        return;
                    }
                    e98Var.a(z88Var.h);
                    return;
                }
                int i8 = z88Var2.c0;
                if (i3 < i8 || i3 >= z88Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (z88Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        z88Var2.n = 0L;
                        z88Var2.h = -1;
                        z88Var2.J = null;
                        z88Var2.r = null;
                        z88Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        z88Var2.n = 0L;
                        z88Var2.h = -1;
                        z88Var2.J = null;
                        z88Var2.r = yg7.p0(tL_starGiftUnique);
                        z88Var2.s = null;
                    }
                    z88Var2.j(true);
                    z88Var2.i();
                    z88Var2.f(true);
                    y88 y88Var3 = z88Var2.E;
                    if (y88Var3 != null) {
                        y88Var3.b(true);
                        return;
                    }
                    return;
                }
                if (z88Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    z88Var2.n = 0L;
                    z88Var2.h = -1;
                    z88Var2.r = null;
                    z88Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    z88Var2.n = 0L;
                    z88Var2.h = -1;
                    z88Var2.r = yg7.p0(tL_starGiftUnique2);
                    z88Var2.s = null;
                }
                z88Var2.J = tL_starGiftUnique2;
                z88Var2.j(true);
                z88Var2.i();
                z88Var2.f(true);
                y88 y88Var4 = z88Var2.E;
                if (y88Var4 != null) {
                    y88Var4.b(true);
                }
            }
        });
        p88Var.j(new t88(this, i));
        addView(p88Var, sye.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new mo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = of6.M0(g98Var.a ? 2131752401 : 2131743396, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = of6.M0(2131743395, null);
        f(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        p88Var.setItemAnimator(yd3Var);
        View view = new View(getContext());
        this.x = view;
        om0 om0Var = new om0(im0Var.c(view, null, false));
        om0Var.b(-ol.M(24.0f), true);
        om0Var.H = ds7.w3;
        view.setBackground(om0Var);
        addView(view, sye.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) g98Var).currentAccount;
            rtbVar4 = ((e) g98Var).resourceProvider;
            this.a = new e98(i2, 0L, rtbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            om0 om0Var2 = new om0(im0Var.c(view2, null, false));
            om0Var2.b(-ol.M(16.0f), false);
            view2.setBackground(om0Var2);
            addView(view2, sye.e(-1, 16, 55));
            Context context4 = getContext();
            qo5Var = ((e) g98Var).parentLayout;
            rtbVar = ((e) g98Var).resourceProvider;
            u88 u88Var = new u88(context4, qo5Var, 3, 0L, rtbVar);
            this.w = u88Var;
            u88Var.setImportantForAccessibility(4);
            u88Var.x = g98Var;
            u88Var.setClipToOutline(true);
            float M = ol.M(16.0f);
            fj fjVar = znc.a;
            u88Var.setOutlineProvider(new xnc(0, M));
            addView(u88Var, sye.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        rtbVar2 = ((e) g98Var).resourceProvider;
        f98 f98Var = new f98(context5, rtbVar2);
        this.F = f98Var;
        gm0 c = g98Var.F.c(f98Var, null, false);
        rtbVar3 = ((e) g98Var).resourceProvider;
        lm0 lm0Var = new lm0(rtbVar3);
        lm0Var.e = new v00((byte) 19);
        lm0Var.f(0, 0);
        lm0Var.e(0, 0);
        lm0Var.d(0, 0);
        c.q(lm0Var);
        c.s(ol.M(18.0f));
        c.S.e = true;
        f98Var.I = c;
        f98Var.H = c;
        f98Var.G = new o88(this, objArr == true ? 1 : 0);
        f98Var.setVisibility(4);
        addView(f98Var, sye.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, sye.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107 A[RETURN] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        g98 g98Var = this.q0;
        boolean z = g98Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = g98Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : lhc.f(f));
                    ?? r2 = this.n == lhc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : lhc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : lhc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean E0 = g98.E0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !E0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = g98Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == ne2.F(M0) && this.n == ne2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : ne2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !g98.E0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        p88 p88Var = this.b;
        if (p88Var != null) {
            for (int i = 0; i < p88Var.getChildCount(); i++) {
                if (p88Var.getChildAt(i) instanceof kn4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = null;
        boolean z = this.n0;
        g98 g98Var = this.q0;
        if (z) {
            TLRPC.User f = g98Var.getUserConfig().f();
            this.h = lhc.f(f);
            this.n = lhc.g(f);
            this.r = null;
            if (f != null) {
                TLRPC.PeerColor peerColor = f.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    this.s = tL_peerColorCollectible;
                }
            }
            tL_peerColorCollectible = null;
            this.s = tL_peerColorCollectible;
        } else {
            TLRPC.User f2 = g98Var.getUserConfig().f();
            this.h = lhc.n(f2);
            this.n = lhc.o(f2);
            if (f2 != null) {
                TLRPC.EmojiStatus emojiStatus = f2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    this.r = tL_emojiStatusCollectible;
                    this.s = null;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = tL_emojiStatusCollectible;
                    tL_peerColorCollectible = null;
                    tL_emojiStatusCollectible2 = tL_emojiStatusCollectible3;
                }
            }
            tL_emojiStatusCollectible = null;
            this.r = tL_emojiStatusCollectible;
            this.s = null;
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible32 = tL_emojiStatusCollectible;
            tL_peerColorCollectible = null;
            tL_emojiStatusCollectible2 = tL_emojiStatusCollectible32;
        }
        if (tL_emojiStatusCollectible2 == null && tL_peerColorCollectible == null) {
            return;
        }
        this.h = -1;
        this.n = 0L;
    }

    public final void d() {
        k();
        this.d.f();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.F || this.I) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.I;
        p88 p88Var = this.b;
        if (z) {
            p88Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        p88Var.post(new o88(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        g98 g98Var = this.q0;
        dm4 dm4Var = this.e;
        if (tL_starGiftUnique != null) {
            vj resellAmount = tL_starGiftUnique.getResellAmount(wj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                dm4Var.b = e5b.t1(e5b.V0(of6.a0(null, null, 2131745860, tL_starGiftUnique.getResellAmount(wj.b).d()), true), true);
                dm4Var.c = e5b.T0(of6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                dm4Var.b = e5b.T0(of6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                dm4Var.c = null;
            }
        } else {
            dm4Var.b = (g98Var.getUserConfig().p() || g98Var.a) ? this.r != null ? this.Q : this.P : this.O;
            dm4Var.c = null;
        }
        if (g98Var.F0() == this) {
            g98Var.S = this;
            g98Var.R.i((CharSequence) dm4Var.b, z, true);
            g98Var.R.g((SpannableStringBuilder) dm4Var.c, z);
        }
    }

    public final void g() {
        a61 a61Var = this.q0.R;
        if (a61Var != null) {
            a61Var.updateColors();
        }
        u88 u88Var = this.w;
        if (u88Var != null) {
            u88Var.invalidate();
        }
        j(true);
        ol.e0(this.b, new km7(this, (byte) 10));
        f98 f98Var = this.F;
        if (f98Var != null) {
            l(f98Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        f98 f98Var = this.F;
        if (f98Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (f98Var != null) {
                f98Var.setVisibility(4);
                boolean z = this.H;
                if (f98Var.J != z) {
                    f98Var.J = z;
                    f98Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        l95 l95Var = this.c;
        this.G = l95Var.m(i);
        p88 p88Var = this.b;
        int paddingTop = p88Var.getPaddingTop() + i2;
        int K0 = l95Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            f98Var.setVisibility(0);
            f98Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + p88Var.getTop()) - f98Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            f98Var.setVisibility(0);
            f98Var.setTranslationY((ol.M(1.0f) + getHeight()) - f98Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            f98Var.setVisibility(0);
            f98Var.setTranslationY((p88Var.getTop() + paddingTop) - f98Var.getTop());
        }
        boolean z3 = this.H;
        if (f98Var.J != z3) {
            f98Var.J = z3;
            f98Var.invalidate();
        }
        view.setTranslationY(this.I ? ol.M(36.0f) + i2 : 0.0f);
        p88Var.invalidate();
        invalidate();
    }

    public final void i() {
        s87 messageObject;
        u88 u88Var = this.w;
        if (u88Var != null) {
            ld2[] cells = u88Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                ld2 ld2Var = cells[i];
                if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    c98 c98Var = this.f;
                    if (c98Var != null) {
                        messageObject.e1 = c98Var.getColorId();
                    }
                    messageObject.f1 = this.n;
                    messageObject.g1 = this.s;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
        }
    }

    public final void j(boolean z) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        g98 g98Var;
        i88 i88Var;
        int i;
        c98 c98Var = this.f;
        if (c98Var != null) {
            c98Var.a(this.h, z);
        }
        e98 e98Var = this.a;
        if (e98Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                e98Var.e(tL_emojiStatusCollectible.document_id, true, z);
                e98Var.c(og7.a(this.r), z);
                e98Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (uh3.z()) {
                    e98Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = yg7.s1(xgc.t0).X1(0L);
                    e98Var.e(X1 != null ? uh3.f(X1.emoji_status) : 0L, uh3.z(), z);
                }
                e98Var.b(this.h, z);
                e98Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (i88Var = (g98Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                i88Var.c(og7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) g98Var).currentAccount;
                i88Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            s88 s88Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    s88Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                s88Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            p88 p88Var = this.b;
            if (i4 >= p88Var.getChildCount()) {
                return;
            }
            View childAt = p88Var.getChildAt(i4);
            if (childAt instanceof m88) {
                m88 m88Var = (m88) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                m88Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == m88Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == m88Var.getGiftId()), true);
            } else if (childAt instanceof a15) {
                a15 a15Var = (a15) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                a15Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == a15Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == a15Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        g98 g98Var = this.q0;
        s2b s2bVar = g98Var.b;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.d0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.g0 = 0;
        ArrayList arrayList = this.m0;
        arrayList.clear();
        this.R = 0;
        byte b = 1;
        this.T = 1;
        int i3 = 3;
        this.l0 = 3;
        this.S = 2;
        boolean z = this.n0;
        if (z || (this.h < 0 && this.r == null && this.s == null)) {
            i = 3;
        } else {
            this.W = 3;
            i = 5;
            this.l0 = 5;
            this.a0 = 4;
        }
        s2b s2bVar2 = z ? g98Var.c : s2bVar;
        if ((!z || z) && s2bVar2 != null) {
            ArrayList arrayList2 = s2bVar2.l;
            this.l0 = i + 1;
            this.i0 = i;
            if (this.L == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.l0;
                this.c0 = i5;
                this.l0 = arrayList.size() + i5;
                int size = arrayList.size() + this.g0;
                this.g0 = size;
                int i6 = this.l0;
                this.d0 = i6;
                if (s2bVar.i || !s2bVar.j) {
                    this.e0 = i6;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i7 > 0) {
                        i3 = i7;
                    }
                    int i8 = i6 + i3;
                    this.l0 = i8;
                    this.g0 = size + i3;
                    this.f0 = i8;
                } else if (arrayList.isEmpty()) {
                    int i9 = this.l0;
                    this.k0 = i9;
                    this.l0 = i9 + 2;
                    this.j0 = i9 + 1;
                }
                if (b()) {
                    s2bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) g98Var).currentAccount;
                long e = xgc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (uh3.n(tL_starGiftUnique.owner_id) != e && uh3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.l0;
                this.c0 = i11;
                this.l0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.g0;
                this.g0 = size2;
                int i12 = this.l0;
                this.d0 = i12;
                oi9 oi9Var = this.K;
                if (oi9Var.z || !oi9Var.A) {
                    this.e0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.l0 = i14;
                    this.g0 = size2 + i3;
                    this.f0 = i14;
                }
                if (b()) {
                    this.K.o(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        f98 f98Var = this.F;
        if (f98Var != null) {
            f98Var.post(new o88(this, b));
        }
    }

    public final void l(f98 f98Var) {
        int i = wtb.d6;
        g98 g98Var = this.q0;
        int themedColor = g98Var.getThemedColor(i);
        g98Var.getThemedColor(wtb.a7);
        int themedColor2 = g98Var.getThemedColor(wtb.z6);
        int themedColor3 = g98Var.getThemedColor(wtb.G6);
        f98Var.w.setColor(themedColor);
        f98Var.y = wtb.p1(0.06f, themedColor3);
        f98Var.E = themedColor2;
        f98Var.F = themedColor3;
        ru ruVar = f98Var.a;
        for (int i2 = 0; i2 < ruVar.getChildCount(); i2++) {
            View childAt = ruVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == f98Var.d ? f98Var.F : f98Var.E);
                childAt.invalidate();
            }
        }
        ruVar.invalidate();
        f98Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        p88 p88Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            u88 u88Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + u88Var.getMeasuredHeight() + ol.m;
            ((ViewGroup.MarginLayoutParams) u88Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ol.m;
            ((ViewGroup.MarginLayoutParams) p88Var.getLayoutParams()).topMargin = this.o0 - ol.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - ol.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - ol.M(16.0f);
            p88Var.setPadding(p88Var.getPaddingLeft(), ol.M(16.0f), p88Var.getPaddingRight(), p88Var.getPaddingBottom());
        } else {
            this.o0 = ol.M(230.0f) + ol.m;
            ((ViewGroup.MarginLayoutParams) p88Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - ol.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
