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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wk8 extends FrameLayout {
    public static final /* synthetic */ int u0 = 0;
    public vk8 H;
    public final cl8 I;
    public View J;
    public boolean K;
    public boolean L;
    public TL_stars.TL_starGiftUnique M;
    public pu9 N;
    public TL_stars.StarGift O;
    public final ArrayList P;
    public final HashMap Q;
    public final SpannableStringBuilder R;
    public final String S;
    public final String T;
    public int U;
    public int V;
    public int W;
    public final bl8 a;
    public final int a0;
    public final nk8 b;
    public int b0;
    public final ai5 c;
    public int c0;
    public final pk8 d;
    public int d0;
    public final aj4 e;
    public int e0;
    public zk8 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public final ArrayList p0;
    public final boolean q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public int r0;
    public TLRPC.TL_peerColorCollectible s;
    public tk8 s0;
    public final /* synthetic */ dl8 t0;
    public final rk8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public wk8(dl8 dl8Var, Context context, final int i) {
        super(context);
        hx5 hx5Var;
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        int i2;
        h8c h8cVar4;
        this.t0 = dl8Var;
        Object[] objArr = 0;
        this.e = new aj4((byte) 18, false);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.O = null;
        this.P = new ArrayList();
        this.Q = new HashMap();
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.p0 = new ArrayList();
        this.q0 = i;
        c();
        Context context2 = getContext();
        h8c resourceProvider = dl8Var.getResourceProvider();
        ko0 ko0Var = dl8Var.K;
        nk8 nk8Var = new nk8(this, context2, resourceProvider, i);
        this.b = nk8Var;
        nk8Var.setClipToPadding(false);
        nk8Var.setSections(true);
        ((th3) nk8Var.getItemAnimator()).m = false;
        getContext();
        ai5 ai5Var = new ai5(3);
        this.c = ai5Var;
        ai5Var.O = new wt0(this, (byte) 12);
        nk8Var.i(new mt(this, (byte) 10));
        nk8Var.setLayoutManager(ai5Var);
        pk8 pk8Var = new pk8(this, context, i);
        this.d = pk8Var;
        nk8Var.setAdapter(pk8Var);
        nk8Var.setOnItemClickListener(new io9() { // from class: lk8
            @Override // io9
            public final void d(int i3, View view) {
                bl8 bl8Var;
                wk8 wk8Var;
                int i4;
                int i5;
                wk8 wk8Var2 = wk8.this;
                dl8 dl8Var2 = wk8Var2.t0;
                ArrayList arrayList = wk8Var2.p0;
                if (view instanceof vk8) {
                    vk8 vk8Var = (vk8) view;
                    boolean z = wk8Var2.q0;
                    if (wk8Var2.s0 == null) {
                        pn pnVar = vk8Var.c;
                        oja[] ojaVarArr = new oja[1];
                        float M = cn.M(330.0f);
                        Point point = cn.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(cn.M(324.0f), point.x * 0.95f);
                        if (pnVar != null) {
                            pnVar.f();
                            vk8Var.c();
                            Rect rect = cn.Q;
                            rect.set(pnVar.getBounds());
                            i5 = z ? (cn.M(12.0f) + (-rect.centerY())) - min : (-(vk8Var.getHeight() - rect.centerY())) - cn.M(16.0f);
                            i4 = cn.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        sk8 sk8Var = new sk8(wk8Var2, dl8Var2, wk8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, dl8Var2.getResourceProvider(), z ? 24 : 16, vk8Var.a(), vk8Var, ojaVarArr);
                        sk8Var.k1 = true;
                        long j = wk8Var2.n;
                        sk8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        sk8Var.setSaveState(3);
                        sk8Var.x(pnVar, vk8Var);
                        tk8 tk8Var = new tk8(wk8Var2, sk8Var);
                        wk8Var2.s0 = tk8Var;
                        ojaVarArr[0] = tk8Var;
                        tk8Var.showAsDropDown(vk8Var, 0, i6, (xo6.a0 ? 3 : 5) | 48);
                        ojaVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = wk8Var2.c0;
                boolean z2 = i;
                if (i3 == i7) {
                    wk8Var2.h = -1;
                    wk8Var2.n = 0L;
                    wk8Var2.r = null;
                    wk8Var2.s = null;
                    wk8Var2.M = null;
                    wk8Var2.i();
                    if (!z2) {
                        dl8Var2.h.i();
                    }
                    vk8 vk8Var2 = wk8Var2.H;
                    if (vk8Var2 != null) {
                        vk8Var2.b(true);
                    }
                    wk8Var2.j(true);
                    wk8Var2.f(true);
                    wk8 wk8Var3 = dl8Var2.n;
                    if (wk8Var3 == null || (bl8Var = wk8Var3.a) == null || (wk8Var = dl8Var2.h) == null) {
                        return;
                    }
                    bl8Var.a(wk8Var.h);
                    return;
                }
                int i8 = wk8Var2.f0;
                if (i3 < i8 || i3 >= wk8Var2.g0) {
                    return;
                }
                int i9 = i3 - i8;
                if (wk8Var2.O == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        wk8Var2.n = 0L;
                        wk8Var2.h = -1;
                        wk8Var2.M = null;
                        wk8Var2.r = null;
                        wk8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        wk8Var2.n = 0L;
                        wk8Var2.h = -1;
                        wk8Var2.M = null;
                        wk8Var2.r = pq7.p0(tL_starGiftUnique);
                        wk8Var2.s = null;
                    }
                    wk8Var2.j(true);
                    wk8Var2.i();
                    wk8Var2.f(true);
                    vk8 vk8Var3 = wk8Var2.H;
                    if (vk8Var3 != null) {
                        vk8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (wk8Var2.N == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    wk8Var2.n = 0L;
                    wk8Var2.h = -1;
                    wk8Var2.r = null;
                    wk8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    wk8Var2.n = 0L;
                    wk8Var2.h = -1;
                    wk8Var2.r = pq7.p0(tL_starGiftUnique2);
                    wk8Var2.s = null;
                }
                wk8Var2.M = tL_starGiftUnique2;
                wk8Var2.j(true);
                wk8Var2.i();
                wk8Var2.f(true);
                vk8 vk8Var4 = wk8Var2.H;
                if (vk8Var4 != null) {
                    vk8Var4.b(true);
                }
            }
        });
        nk8Var.l(new qk8(this, i));
        addView(nk8Var, mgf.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new pr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = xo6.M0(dl8Var.a ? 2131752368 : 2131743201, null);
        this.S = M0;
        this.R = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.T = xo6.M0(2131743200, null);
        f(false);
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        nk8Var.setItemAnimator(th3Var);
        View view = new View(getContext());
        this.x = view;
        ro0 ro0Var = new ro0(ko0Var.c(view, null, false));
        ro0Var.b(-cn.M(24.0f), true);
        ro0Var.K = j38.w3;
        view.setBackground(ro0Var);
        addView(view, mgf.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) dl8Var).currentAccount;
            h8cVar4 = ((e) dl8Var).resourceProvider;
            this.a = new bl8(i2, 0L, h8cVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            ro0 ro0Var2 = new ro0(ko0Var.c(view2, null, false));
            ro0Var2.b(-cn.M(16.0f), false);
            view2.setBackground(ro0Var2);
            addView(view2, mgf.e(-1, 16, 55));
            Context context4 = getContext();
            hx5Var = ((e) dl8Var).parentLayout;
            h8cVar = ((e) dl8Var).resourceProvider;
            rk8 rk8Var = new rk8(context4, hx5Var, 3, 0L, h8cVar);
            this.w = rk8Var;
            rk8Var.setImportantForAccessibility(4);
            rk8Var.y = dl8Var;
            rk8Var.setClipToOutline(true);
            float M = cn.M(16.0f);
            tk tkVar = d5d.a;
            rk8Var.setOutlineProvider(new b5d(0, M));
            addView(rk8Var, mgf.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        h8cVar2 = ((e) dl8Var).resourceProvider;
        cl8 cl8Var = new cl8(context5, h8cVar2);
        this.I = cl8Var;
        io0 c = dl8Var.I.c(cl8Var, null, false);
        h8cVar3 = ((e) dl8Var).resourceProvider;
        no0 no0Var = new no0(h8cVar3);
        no0Var.e = new a00((byte) 22);
        no0Var.f(0, 0);
        no0Var.e(0, 0);
        no0Var.d(0, 0);
        c.q(no0Var);
        c.s(cn.M(18.0f));
        c.V.e = true;
        cl8Var.L = c;
        cl8Var.K = c;
        cl8Var.J = new mk8(this, objArr == true ? 1 : 0);
        cl8Var.setVisibility(4);
        addView(cl8Var, mgf.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, mgf.e(-1, -2, 55));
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
        dl8 dl8Var = this.t0;
        boolean z = dl8Var.a;
        boolean z2 = this.q0;
        if (!z) {
            TLRPC.User f = dl8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : uwc.f(f));
                    ?? r2 = this.n == uwc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : uwc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : uwc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean M0 = dl8.M0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !M0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat N0 = dl8Var.getMessagesController().N0(0L);
        if (N0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == hh2.F(N0) && this.n == hh2.G(N0)) {
                    TLRPC.PeerColor peerColor2 = N0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (N0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : hh2.I(N0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = N0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = N0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !dl8.M0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        nk8 nk8Var = this.b;
        if (nk8Var != null) {
            for (int i = 0; i < nk8Var.getChildCount(); i++) {
                if (nk8Var.getChildAt(i) instanceof pt4) {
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
        boolean z = this.q0;
        dl8 dl8Var = this.t0;
        if (z) {
            TLRPC.User f = dl8Var.getUserConfig().f();
            this.h = uwc.f(f);
            this.n = uwc.g(f);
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
            TLRPC.User f2 = dl8Var.getUserConfig().f();
            this.h = uwc.n(f2);
            this.n = uwc.o(f2);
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
        if (view != this.I || this.L) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.L;
        nk8 nk8Var = this.b;
        if (z) {
            nk8Var.I0();
        }
        d();
        if (!z || (i = this.l0) < 0) {
            return;
        }
        this.c.g1(i, this.t0.f);
        nk8Var.post(new mk8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.M;
        dl8 dl8Var = this.t0;
        aj4 aj4Var = this.e;
        if (tL_starGiftUnique != null) {
            jl resellAmount = tL_starGiftUnique.getResellAmount(kl.a);
            if (tL_starGiftUnique.resale_ton_only) {
                aj4Var.b = djb.B1(djb.d1(xo6.a0(null, null, 2131745704, tL_starGiftUnique.getResellAmount(kl.b).d()), true), true);
                aj4Var.c = djb.b1(xo6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                aj4Var.b = djb.b1(xo6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                aj4Var.c = null;
            }
        } else {
            aj4Var.b = (dl8Var.getUserConfig().p() || dl8Var.a) ? this.r != null ? this.T : this.S : this.R;
            aj4Var.c = null;
        }
        if (dl8Var.N0() == this) {
            dl8Var.V = this;
            dl8Var.U.i((CharSequence) aj4Var.b, z, true);
            dl8Var.U.g((SpannableStringBuilder) aj4Var.c, z);
        }
    }

    public final void g() {
        f81 f81Var = this.t0.U;
        if (f81Var != null) {
            f81Var.updateColors();
        }
        rk8 rk8Var = this.w;
        if (rk8Var != null) {
            rk8Var.invalidate();
        }
        j(true);
        cn.e0(this.b, new sj7(this, (byte) 10));
        cl8 cl8Var = this.I;
        if (cl8Var != null) {
            l(cl8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.t0.f;
        View view = this.x;
        cl8 cl8Var = this.I;
        if (cl8Var == null || (i = this.l0) < 0) {
            this.K = false;
            this.L = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (cl8Var != null) {
                cl8Var.setVisibility(4);
                boolean z = this.K;
                if (cl8Var.M != z) {
                    cl8Var.M = z;
                    cl8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        ai5 ai5Var = this.c;
        this.J = ai5Var.m(i);
        nk8 nk8Var = this.b;
        int paddingTop = nk8Var.getPaddingTop() + i2;
        int K0 = ai5Var.K0();
        View view2 = this.J;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.L = z2;
            this.K = !z2;
            cl8Var.setVisibility(0);
            cl8Var.setTranslationY((Math.max(this.J.getTop(), paddingTop) + nk8Var.getTop()) - cl8Var.getTop());
        } else if (K0 == -1 || K0 <= this.l0) {
            this.L = false;
            this.K = false;
            cl8Var.setVisibility(0);
            cl8Var.setTranslationY((cn.M(1.0f) + getHeight()) - cl8Var.getTop());
        } else {
            this.L = true;
            this.K = false;
            cl8Var.setVisibility(0);
            cl8Var.setTranslationY((nk8Var.getTop() + paddingTop) - cl8Var.getTop());
        }
        boolean z3 = this.K;
        if (cl8Var.M != z3) {
            cl8Var.M = z3;
            cl8Var.invalidate();
        }
        view.setTranslationY(this.L ? cn.M(36.0f) + i2 : 0.0f);
        nk8Var.invalidate();
        invalidate();
    }

    public final void i() {
        fi7 messageObject;
        rk8 rk8Var = this.w;
        if (rk8Var != null) {
            eg2[] cells = rk8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                eg2 eg2Var = cells[i];
                if (eg2Var != null && (messageObject = eg2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    zk8 zk8Var = this.f;
                    if (zk8Var != null) {
                        messageObject.e1 = zk8Var.getColorId();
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
        dl8 dl8Var;
        gk8 gk8Var;
        int i;
        zk8 zk8Var = this.f;
        if (zk8Var != null) {
            zk8Var.a(this.h, z);
        }
        bl8 bl8Var = this.a;
        if (bl8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                bl8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                bl8Var.c(fq7.a(this.r), z);
                bl8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (km3.z()) {
                    bl8Var.e(0L, false, z);
                } else {
                    TLRPC.User a2 = pq7.v1(hwc.w0).a2(0L);
                    bl8Var.e(a2 != null ? km3.f(a2.emoji_status) : 0L, km3.z(), z);
                }
                bl8Var.b(this.h, z);
                bl8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.q0;
        if (!z2 && (gk8Var = (dl8Var = this.t0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                gk8Var.c(fq7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) dl8Var).currentAccount;
                gk8Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.c0;
            k();
            int i3 = this.c0;
            pk8 pk8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    pk8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                pk8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            nk8 nk8Var = this.b;
            if (i4 >= nk8Var.getChildCount()) {
                return;
            }
            View childAt = nk8Var.getChildAt(i4);
            if (childAt instanceof kk8) {
                kk8 kk8Var = (kk8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                kk8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == kk8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == kk8Var.getGiftId()), true);
            } else if (childAt instanceof w85) {
                w85 w85Var = (w85) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                w85Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == w85Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == w85Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        dl8 dl8Var = this.t0;
        pgb pgbVar = dl8Var.b;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.g0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.j0 = 0;
        ArrayList arrayList = this.p0;
        arrayList.clear();
        this.U = 0;
        byte b = 1;
        this.W = 1;
        int i3 = 3;
        this.o0 = 3;
        this.V = 2;
        boolean z = this.q0;
        if (z || (this.h < 0 && this.r == null && this.s == null)) {
            i = 3;
        } else {
            this.c0 = 3;
            i = 5;
            this.o0 = 5;
            this.d0 = 4;
        }
        pgb pgbVar2 = z ? dl8Var.c : pgbVar;
        if ((!z || z) && pgbVar2 != null) {
            ArrayList arrayList2 = pgbVar2.l;
            this.o0 = i + 1;
            this.l0 = i;
            if (this.O == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.o0;
                this.f0 = i5;
                this.o0 = arrayList.size() + i5;
                int size = arrayList.size() + this.j0;
                this.j0 = size;
                int i6 = this.o0;
                this.g0 = i6;
                if (pgbVar.i || !pgbVar.j) {
                    this.h0 = i6;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i7 > 0) {
                        i3 = i7;
                    }
                    int i8 = i6 + i3;
                    this.o0 = i8;
                    this.j0 = size + i3;
                    this.i0 = i8;
                } else if (arrayList.isEmpty()) {
                    int i9 = this.o0;
                    this.n0 = i9;
                    this.o0 = i9 + 2;
                    this.m0 = i9 + 1;
                }
                if (b()) {
                    pgbVar2.a();
                }
            } else if (this.N != null) {
                i2 = ((e) dl8Var).currentAccount;
                long e = hwc.h(i2).e();
                for (int i10 = 0; i10 < this.N.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.N.e.get(i10);
                    if (km3.n(tL_starGiftUnique.owner_id) != e && km3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.o0;
                this.f0 = i11;
                this.o0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.j0;
                this.j0 = size2;
                int i12 = this.o0;
                this.g0 = i12;
                pu9 pu9Var = this.N;
                if (pu9Var.z || !pu9Var.A) {
                    this.h0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.o0 = i14;
                    this.j0 = size2 + i3;
                    this.i0 = i14;
                }
                if (b()) {
                    this.N.q(false);
                }
            }
            int i15 = this.o0;
            i = i15 + 1;
            this.o0 = i;
            this.k0 = i15;
        }
        this.o0 = i + 1;
        this.b0 = i;
        cl8 cl8Var = this.I;
        if (cl8Var != null) {
            cl8Var.post(new mk8(this, b));
        }
    }

    public final void l(cl8 cl8Var) {
        int i = l8c.X5;
        dl8 dl8Var = this.t0;
        int themedColor = dl8Var.getThemedColor(i);
        dl8Var.getThemedColor(l8c.U6);
        int themedColor2 = dl8Var.getThemedColor(l8c.t6);
        int themedColor3 = dl8Var.getThemedColor(l8c.A6);
        cl8Var.w.setColor(themedColor);
        cl8Var.y = l8c.q1(0.06f, themedColor3);
        cl8Var.H = themedColor2;
        cl8Var.I = themedColor3;
        ew ewVar = cl8Var.a;
        for (int i2 = 0; i2 < ewVar.getChildCount(); i2++) {
            View childAt = ewVar.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(U == cl8Var.d ? cl8Var.I : cl8Var.H);
                childAt.invalidate();
            }
        }
        ewVar.invalidate();
        cl8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.q0;
        View view = this.x;
        nk8 nk8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            rk8 rk8Var = this.w;
            this.r0 = a.getCurrentActionBarHeight() + rk8Var.getMeasuredHeight() + cn.m;
            ((ViewGroup.MarginLayoutParams) rk8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cn.m;
            ((ViewGroup.MarginLayoutParams) nk8Var.getLayoutParams()).topMargin = this.r0 - cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cn.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.r0 - cn.M(16.0f);
            nk8Var.setPadding(nk8Var.getPaddingLeft(), cn.M(16.0f), nk8Var.getPaddingRight(), nk8Var.getPaddingBottom());
        } else {
            this.r0 = cn.M(230.0f) + cn.m;
            ((ViewGroup.MarginLayoutParams) nk8Var.getLayoutParams()).topMargin = this.r0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.r0 - cn.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.r0;
        }
        super.onMeasure(i, i2);
    }
}
