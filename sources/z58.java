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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z58 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public y58 E;
    public final f68 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public of9 K;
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
    public final e68 a;
    public int a0;
    public final p58 b;
    public int b0;
    public final r65 c;
    public int c0;
    public final s58 d;
    public int d0;
    public final vn4 e;
    public int e0;
    public c68 f;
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
    public w58 p0;
    public final /* synthetic */ g68 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final u58 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z58(g68 g68Var, Context context, final int i) {
        super(context);
        vl5 vl5Var;
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        int i2;
        kqb kqbVar4;
        this.q0 = g68Var;
        Object[] objArr = 0;
        this.e = new vn4((byte) 13, false);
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
        kqb resourceProvider = g68Var.getResourceProvider();
        ll0 ll0Var = g68Var.H;
        p58 p58Var = new p58(this, context2, resourceProvider, i);
        this.b = p58Var;
        p58Var.setClipToPadding(false);
        p58Var.setSections(true);
        ((ic3) p58Var.getItemAnimator()).m = false;
        getContext();
        r65 r65Var = new r65(3);
        this.c = r65Var;
        r65Var.O = new cr1(this, (byte) 11);
        p58Var.i(new kr(this, (byte) 8));
        p58Var.setLayoutManager(r65Var);
        s58 s58Var = new s58(this, context, i);
        this.d = s58Var;
        p58Var.setAdapter(s58Var);
        p58Var.setOnItemClickListener(new z89() { // from class: n58
            @Override // z89
            public final void e(int i3, View view) {
                e68 e68Var;
                z58 z58Var;
                int i4;
                int i5;
                z58 z58Var2 = z58.this;
                g68 g68Var2 = z58Var2.q0;
                ArrayList arrayList = z58Var2.m0;
                if (view instanceof y58) {
                    y58 y58Var = (y58) view;
                    boolean z = z58Var2.n0;
                    if (z58Var2.p0 == null) {
                        tl tlVar = y58Var.c;
                        o3a[] o3aVarArr = new o3a[1];
                        float M = gl.M(330.0f);
                        Point point = gl.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(gl.M(324.0f), point.x * 0.95f);
                        if (tlVar != null) {
                            tlVar.f();
                            y58Var.c();
                            Rect rect = gl.Q;
                            rect.set(tlVar.getBounds());
                            i5 = z ? (gl.M(12.0f) + (-rect.centerY())) - min : (-(y58Var.getHeight() - rect.centerY())) - gl.M(16.0f);
                            i4 = gl.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        v58 v58Var = new v58(z58Var2, g68Var2, z58Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, g68Var2.getResourceProvider(), z ? 24 : 16, y58Var.a(), y58Var, o3aVarArr);
                        v58Var.h1 = true;
                        long j = z58Var2.n;
                        v58Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        v58Var.setSaveState(3);
                        v58Var.y(tlVar, y58Var);
                        w58 w58Var = new w58(z58Var2, v58Var);
                        z58Var2.p0 = w58Var;
                        o3aVarArr[0] = w58Var;
                        w58Var.showAsDropDown(y58Var, 0, i6, (sc6.a0 ? 3 : 5) | 48);
                        o3aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = z58Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    z58Var2.h = -1;
                    z58Var2.n = 0L;
                    z58Var2.r = null;
                    z58Var2.s = null;
                    z58Var2.J = null;
                    z58Var2.i();
                    if (!z2) {
                        g68Var2.h.i();
                    }
                    y58 y58Var2 = z58Var2.E;
                    if (y58Var2 != null) {
                        y58Var2.b(true);
                    }
                    z58Var2.j(true);
                    z58Var2.f(true);
                    z58 z58Var3 = g68Var2.n;
                    if (z58Var3 == null || (e68Var = z58Var3.a) == null || (z58Var = g68Var2.h) == null) {
                        return;
                    }
                    e68Var.a(z58Var.h);
                    return;
                }
                int i8 = z58Var2.c0;
                if (i3 < i8 || i3 >= z58Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (z58Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        z58Var2.n = 0L;
                        z58Var2.h = -1;
                        z58Var2.J = null;
                        z58Var2.r = null;
                        z58Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        z58Var2.n = 0L;
                        z58Var2.h = -1;
                        z58Var2.J = null;
                        z58Var2.r = ce7.p0(tL_starGiftUnique);
                        z58Var2.s = null;
                    }
                    z58Var2.j(true);
                    z58Var2.i();
                    z58Var2.f(true);
                    y58 y58Var3 = z58Var2.E;
                    if (y58Var3 != null) {
                        y58Var3.b(true);
                        return;
                    }
                    return;
                }
                if (z58Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    z58Var2.n = 0L;
                    z58Var2.h = -1;
                    z58Var2.r = null;
                    z58Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    z58Var2.n = 0L;
                    z58Var2.h = -1;
                    z58Var2.r = ce7.p0(tL_starGiftUnique2);
                    z58Var2.s = null;
                }
                z58Var2.J = tL_starGiftUnique2;
                z58Var2.j(true);
                z58Var2.i();
                z58Var2.f(true);
                y58 y58Var4 = z58Var2.E;
                if (y58Var4 != null) {
                    y58Var4.b(true);
                }
            }
        });
        p58Var.j(new t58(this, i));
        addView(p58Var, que.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new fn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = sc6.M0(g68Var.a ? 2131752401 : 2131743402, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = sc6.M0(2131743401, null);
        f(false);
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        p58Var.setItemAnimator(ic3Var);
        View view = new View(getContext());
        this.x = view;
        rl0 rl0Var = new rl0(ll0Var.c(view, null, false));
        rl0Var.b(-gl.M(24.0f), true);
        rl0Var.H = ep7.w3;
        view.setBackground(rl0Var);
        addView(view, que.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) g68Var).currentAccount;
            kqbVar4 = ((e) g68Var).resourceProvider;
            this.a = new e68(i2, 0L, kqbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            rl0 rl0Var2 = new rl0(ll0Var.c(view2, null, false));
            rl0Var2.b(-gl.M(16.0f), false);
            view2.setBackground(rl0Var2);
            addView(view2, que.e(-1, 16, 55));
            Context context4 = getContext();
            vl5Var = ((e) g68Var).parentLayout;
            kqbVar = ((e) g68Var).resourceProvider;
            u58 u58Var = new u58(context4, vl5Var, 3, 0L, kqbVar);
            this.w = u58Var;
            u58Var.setImportantForAccessibility(4);
            u58Var.x = g68Var;
            u58Var.setClipToOutline(true);
            float M = gl.M(16.0f);
            xi xiVar = pkc.a;
            u58Var.setOutlineProvider(new nkc(0, M));
            addView(u58Var, que.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        kqbVar2 = ((e) g68Var).resourceProvider;
        f68 f68Var = new f68(context5, kqbVar2);
        this.F = f68Var;
        jl0 c = g68Var.F.c(f68Var, null, false);
        kqbVar3 = ((e) g68Var).resourceProvider;
        ol0 ol0Var = new ol0(kqbVar3);
        ol0Var.e = new wz((byte) 19);
        ol0Var.f(0, 0);
        ol0Var.e(0, 0);
        ol0Var.d(0, 0);
        c.q(ol0Var);
        c.s(gl.M(18.0f));
        c.S.e = true;
        f68Var.I = c;
        f68Var.H = c;
        f68Var.G = new o58(this, objArr == true ? 1 : 0);
        f68Var.setVisibility(4);
        addView(f68Var, que.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, que.e(-1, -2, 55));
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
        g68 g68Var = this.q0;
        boolean z = g68Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = g68Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : cec.f(f));
                    ?? r2 = this.n == cec.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : cec.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : cec.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean D0 = g68.D0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !D0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = g68Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == fd2.F(M0) && this.n == fd2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : fd2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !g68.D0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        p58 p58Var = this.b;
        if (p58Var != null) {
            for (int i = 0; i < p58Var.getChildCount(); i++) {
                if (p58Var.getChildAt(i) instanceof pl4) {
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
        g68 g68Var = this.q0;
        if (z) {
            TLRPC.User f = g68Var.getUserConfig().f();
            this.h = cec.f(f);
            this.n = cec.g(f);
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
            TLRPC.User f2 = g68Var.getUserConfig().f();
            this.h = cec.n(f2);
            this.n = cec.o(f2);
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
        p58 p58Var = this.b;
        if (z) {
            p58Var.F0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        p58Var.post(new o58(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        g68 g68Var = this.q0;
        vn4 vn4Var = this.e;
        if (tL_starGiftUnique != null) {
            nj resellAmount = tL_starGiftUnique.getResellAmount(oj.a);
            if (tL_starGiftUnique.resale_ton_only) {
                vn4Var.b = b2b.s1(b2b.U0(sc6.a0(null, null, 2131745865, tL_starGiftUnique.getResellAmount(oj.b).d()), true), true);
                vn4Var.c = b2b.S0(sc6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                vn4Var.b = b2b.S0(sc6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                vn4Var.c = null;
            }
        } else {
            vn4Var.b = (g68Var.getUserConfig().p() || g68Var.a) ? this.r != null ? this.Q : this.P : this.O;
            vn4Var.c = null;
        }
        if (g68Var.E0() == this) {
            g68Var.S = this;
            g68Var.R.i((CharSequence) vn4Var.b, z, true);
            g68Var.R.g((SpannableStringBuilder) vn4Var.c, z);
        }
    }

    public final void g() {
        d51 d51Var = this.q0.R;
        if (d51Var != null) {
            d51Var.updateColors();
        }
        u58 u58Var = this.w;
        if (u58Var != null) {
            u58Var.invalidate();
        }
        j(true);
        gl.e0(this.b, new sj7(this, (byte) 10));
        f68 f68Var = this.F;
        if (f68Var != null) {
            l(f68Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        f68 f68Var = this.F;
        if (f68Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (f68Var != null) {
                f68Var.setVisibility(4);
                boolean z = this.H;
                if (f68Var.J != z) {
                    f68Var.J = z;
                    f68Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        r65 r65Var = this.c;
        this.G = r65Var.m(i);
        p58 p58Var = this.b;
        int paddingTop = p58Var.getPaddingTop() + i2;
        int K0 = r65Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            f68Var.setVisibility(0);
            f68Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + p58Var.getTop()) - f68Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            f68Var.setVisibility(0);
            f68Var.setTranslationY((gl.M(1.0f) + getHeight()) - f68Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            f68Var.setVisibility(0);
            f68Var.setTranslationY((p58Var.getTop() + paddingTop) - f68Var.getTop());
        }
        boolean z3 = this.H;
        if (f68Var.J != z3) {
            f68Var.J = z3;
            f68Var.invalidate();
        }
        view.setTranslationY(this.I ? gl.M(36.0f) + i2 : 0.0f);
        p58Var.invalidate();
        invalidate();
    }

    public final void i() {
        y57 messageObject;
        u58 u58Var = this.w;
        if (u58Var != null) {
            ec2[] cells = u58Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                ec2 ec2Var = cells[i];
                if (ec2Var != null && (messageObject = ec2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    c68 c68Var = this.f;
                    if (c68Var != null) {
                        messageObject.e1 = c68Var.getColorId();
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
        g68 g68Var;
        i58 i58Var;
        int i;
        c68 c68Var = this.f;
        if (c68Var != null) {
            c68Var.a(this.h, z);
        }
        e68 e68Var = this.a;
        if (e68Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                e68Var.e(tL_emojiStatusCollectible.document_id, true, z);
                e68Var.c(sd7.a(this.r), z);
                e68Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (fg3.z()) {
                    e68Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = ce7.s1(pdc.t0).X1(0L);
                    e68Var.e(X1 != null ? fg3.f(X1.emoji_status) : 0L, fg3.z(), z);
                }
                e68Var.b(this.h, z);
                e68Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (i58Var = (g68Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                i58Var.c(sd7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) g68Var).currentAccount;
                i58Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            s58 s58Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    s58Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                s58Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            p58 p58Var = this.b;
            if (i4 >= p58Var.getChildCount()) {
                return;
            }
            View childAt = p58Var.getChildAt(i4);
            if (childAt instanceof m58) {
                m58 m58Var = (m58) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                m58Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == m58Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == m58Var.getGiftId()), true);
            } else if (childAt instanceof py4) {
                py4 py4Var = (py4) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                py4Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == py4Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == py4Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        g68 g68Var = this.q0;
        nza nzaVar = g68Var.b;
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
        nza nzaVar2 = z ? g68Var.c : nzaVar;
        if ((!z || z) && nzaVar2 != null) {
            ArrayList arrayList2 = nzaVar2.l;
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
                if (nzaVar.i || !nzaVar.j) {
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
                    nzaVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) g68Var).currentAccount;
                long e = pdc.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (fg3.n(tL_starGiftUnique.owner_id) != e && fg3.n(tL_starGiftUnique.host_id) != e) {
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
                of9 of9Var = this.K;
                if (of9Var.z || !of9Var.A) {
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
        f68 f68Var = this.F;
        if (f68Var != null) {
            f68Var.post(new o58(this, b));
        }
    }

    public final void l(f68 f68Var) {
        int i = pqb.d6;
        g68 g68Var = this.q0;
        int themedColor = g68Var.getThemedColor(i);
        g68Var.getThemedColor(pqb.a7);
        int themedColor2 = g68Var.getThemedColor(pqb.z6);
        int themedColor3 = g68Var.getThemedColor(pqb.G6);
        f68Var.w.setColor(themedColor);
        f68Var.y = pqb.p1(0.06f, themedColor3);
        f68Var.E = themedColor2;
        f68Var.F = themedColor3;
        fu fuVar = f68Var.a;
        for (int i2 = 0; i2 < fuVar.getChildCount(); i2++) {
            View childAt = fuVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == f68Var.d ? f68Var.F : f68Var.E);
                childAt.invalidate();
            }
        }
        fuVar.invalidate();
        f68Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        p58 p58Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            u58 u58Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + u58Var.getMeasuredHeight() + gl.m;
            ((ViewGroup.MarginLayoutParams) u58Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
            ((ViewGroup.MarginLayoutParams) p58Var.getLayoutParams()).topMargin = this.o0 - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - gl.M(16.0f);
            p58Var.setPadding(p58Var.getPaddingLeft(), gl.M(16.0f), p58Var.getPaddingRight(), p58Var.getPaddingBottom());
        } else {
            this.o0 = gl.M(230.0f) + gl.m;
            ((ViewGroup.MarginLayoutParams) p58Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - gl.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
