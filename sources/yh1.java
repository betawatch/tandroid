// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class yh1 extends e implements hq7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public p59 L;
    public r7 M;
    public ra9 N;
    public lh1 O;
    public FrameLayout P;
    public d51 Q;
    public hh1 R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public boolean b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public e m0;
    public long n;
    public ih1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public trb r0;
    public int s;
    public final SparseIntArray s0;
    public final a67 t0;
    public final a67 u0;
    public final a67 v0;
    public long w;
    public final a67 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public yh1(long j) {
        super(null);
        boolean o = xrb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(xrb.v0(xrb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.y0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        ef7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 14));
        this.resourceProvider = new xh1(this);
        this.t0 = new a67(0, false, false, this.resourceProvider);
        this.u0 = new a67(0, false, true, this.resourceProvider);
        this.v0 = new a67(0, true, false, this.resourceProvider);
        this.w0 = new a67(0, true, true, this.resourceProvider);
    }

    public static void e1(View view) {
        if (view instanceof mh1) {
            ((mh1) view).updateColors();
            return;
        }
        if (view instanceof pob) {
            ((pob) view).updateColors();
        } else if (view instanceof ph1) {
            ((ph1) view).updateColors();
        } else if (view instanceof wh1) {
            ((wh1) view).updateColors();
        }
    }

    public void A0() {
        ra9 ra9Var = new ra9(getParentActivity(), this.resourceProvider);
        this.N = ra9Var;
        ra9Var.setSections(false);
    }

    public final View B0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.S(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int C0() {
        return getMessagesController().l4.p2.f();
    }

    public int D0() {
        return 0;
    }

    public int E0() {
        return 0;
    }

    public final TLRPC.Document F0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long G0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0).id;
            }
        }
        return j;
    }

    public int H0() {
        return 2131752376;
    }

    public int I0() {
        return getMessagesController().l4.g2.f();
    }

    public int J0() {
        return 2131752377;
    }

    public int K0() {
        return 0;
    }

    public int L0() {
        return 3;
    }

    public int M0() {
        return getMessagesController().l4.f2.f();
    }

    public int N0() {
        return 2131752282;
    }

    public int O0() {
        return 0;
    }

    public int P0() {
        return 0;
    }

    public int Q0() {
        return 2131752220;
    }

    public int R0() {
        return getMessagesController().l4.o2.f();
    }

    public int S0() {
        return 2131752221;
    }

    public final boolean T0() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && ig3.a(this.y, this.E) && kf2.t(this.F, this.G)) ? false : true;
    }

    public boolean U0() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof mh1)) {
            if (i == this.f0) {
                this.s = -1;
                this.x = 0L;
                if (this.E instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.E = null;
                }
                h1();
                d1(true);
                i1();
                f1(true);
                return;
            }
            if (i == this.Y) {
                Activity parentActivity = getParentActivity();
                trb trbVar = this.resourceProvider;
                ch1 ch1Var = new ch1(this, b);
                o15 o15Var = new o15(this);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = ye2.f2;
                s12 s12Var = new s12(parentActivity, this, false, false, false, trbVar);
                s12Var.n = true;
                s12Var.w1(xd6.M0(2131752096, null));
                s12Var.W3 = new pe2(s12Var, tL_premium_boostsStatus, trbVar, o15Var, this.a, ch1Var, this);
                s12Var.u1(1, false);
                s12Var.a1();
                s12Var.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                s12Var.show();
                return;
            }
            return;
        }
        int i3 = this.k0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                pf5 pf5Var = new pf5(-j2);
                pf5Var.i0(chatFull);
                presentFragment(pf5Var);
                return;
            }
            return;
        }
        if (i == this.V) {
            f = this.n;
        } else if (i == this.d0) {
            f = this.x;
        } else {
            if (i != this.g0) {
                j = 0;
                if (i != this.i0) {
                    int K0 = K0();
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < K0) {
                        Z0(29);
                        return;
                    }
                    pf5 pf5Var2 = new pf5(-j2, 0);
                    pf5Var2.i0(chatFull);
                    presentFragment(pf5Var2);
                    return;
                }
                mh1 mh1Var = (mh1) view;
                boolean z = i == this.g0;
                bh1 bh1Var = new bh1(this, i, view);
                int v0 = this.E instanceof TLRPC.TL_emojiStatusCollectible ? xrb.v0(xrb.v6, this.resourceProvider) : mh1Var.f;
                if (this.R == null) {
                    ul ulVar = mh1Var.c;
                    v4a[] v4aVarArr = new v4a[1];
                    boolean z2 = ((float) (mh1Var.getHeight() + mh1Var.getTop())) > ((float) this.N.getMeasuredHeight()) / 2.0f;
                    float M = hl.M(330.0f);
                    Point point = hl.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(hl.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = ulVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof wl) {
                            ((wl) drawable).n(ulVar);
                        }
                        drawableArr[1] = null;
                    }
                    ulVar.f();
                    mh1Var.f();
                    Rect rect = hl.Q;
                    rect.set(ulVar.getBounds());
                    int M2 = z2 ? (hl.M(12.0f) + (-rect.centerY())) - min : (-(mh1Var.getHeight() - rect.centerY())) - hl.M(16.0f);
                    gh1 gh1Var = new gh1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, v0, bh1Var, v4aVarArr);
                    gh1Var.h1 = true;
                    gh1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    gh1Var.setSaveState(3);
                    gh1Var.y(ulVar, mh1Var);
                    hh1 hh1Var = new hh1(this, gh1Var);
                    this.R = hh1Var;
                    v4aVarArr[0] = hh1Var;
                    hh1Var.showAsDropDown(mh1Var, 0, M2, 53);
                    v4aVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.E;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : ig3.f(emojiStatus);
        }
        j = f;
        if (i != this.i0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(yg1 yg1Var) {
        int i;
        int i2;
        int i3;
        if (this.e != this.f) {
            ve7 ve7Var = getMessagesController().F3;
            ue7 d = ve7Var == null ? null : ve7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                if (this.r != this.s) {
                    ve7 ve7Var2 = getMessagesController().G3;
                    ue7 d2 = ve7Var2 != null ? ve7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i4 = i;
                        if (this.h != this.n && getMessagesController().l4.e2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && M0() > this.b) {
                            i2 = 28;
                        }
                        if (!ig3.a(this.y, this.E) && I0() > this.b) {
                            i2 = !(this.E instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        byte b = 23;
                        if (!kf2.t(this.F, this.G)) {
                            if (TextUtils.isEmpty(kf2.h(this.G))) {
                                i3 = 23;
                                if (getParentActivity() != null || getParentActivity() == null) {
                                    return;
                                }
                                fh1 fh1Var = new fh1(this, getParentActivity(), i3, this.currentAccount, getResourceProvider(), i4);
                                fh1Var.s1(yg1Var);
                                fh1Var.r1(this.c, true);
                                long j = this.a;
                                fh1Var.t1(j);
                                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                                if (M0 != null) {
                                    fh1Var.L2 = new a31(this, M0, b);
                                }
                                showDialog(fh1Var);
                                this.Q.setLoading(false);
                                return;
                            }
                            i2 = 22;
                        }
                        i3 = i2;
                        if (getParentActivity() != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                i2 = 20;
                int i42 = i;
                if (this.h != this.n) {
                    i2 = 27;
                }
                if (this.w != this.x) {
                    i2 = 28;
                }
                if (!ig3.a(this.y, this.E)) {
                    if (!(this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                byte b2 = 23;
                if (!kf2.t(this.F, this.G)) {
                }
                i3 = i2;
                if (getParentActivity() != null) {
                }
            }
        }
        i = 0;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i422 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        if (!ig3.a(this.y, this.E)) {
        }
        byte b22 = 23;
        if (!kf2.t(this.F, this.G)) {
        }
        i3 = i2;
        if (getParentActivity() != null) {
        }
    }

    public final void X0() {
        trb trbVar = this.resourceProvider;
        if (trbVar instanceof xh1) {
            yh1 yh1Var = ((xh1) trbVar).a;
            yh1Var.K = !yh1Var.K;
            yh1Var.j1();
            yh1Var.f1(false);
        } else {
            this.K = !this.K;
            j1();
        }
        a1(this.K, true);
        f1(false);
        xrb.Em++;
    }

    public final int Y0() {
        int i = 0;
        if (this.e != this.f) {
            ve7 ve7Var = getMessagesController().F3;
            ue7 d = ve7Var == null ? null : ve7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().l4.e2.f());
        }
        if (this.r != this.s) {
            ve7 ve7Var2 = getMessagesController().G3;
            ue7 d2 = ve7Var2 != null ? ve7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, M0());
        }
        if (!ig3.a(this.y, this.E)) {
            i = Math.max(i, I0());
        }
        return !kf2.t(this.F, this.G) ? Math.max(i, R0()) : i;
    }

    public final void a1(boolean z, boolean z2) {
        if (this.q0 != z) {
            this.q0 = z;
            if (z2) {
                p59 p59Var = this.L;
                p59Var.K(z ? p59Var.e[0] : 0);
                p59 p59Var2 = this.L;
                if (p59Var2 != null) {
                    p59Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.L.e[0] - 1 : 0;
            this.L.I(i, false, true);
            this.L.K(i);
            r7 r7Var = this.M;
            if (r7Var != null) {
                r7Var.invalidate();
            }
        }
    }

    public final void b1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xd6.M0(2131752392, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752391, null);
        alertDialog$Builder.g(xd6.M0(2131751326, null), new fd(this) { // from class: eh1
            public final /* synthetic */ yh1 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i) {
                byte b2 = b;
                yh1 yh1Var = this.b;
                switch (b2) {
                    case 0:
                        yh1Var.finishFragment();
                        break;
                    default:
                        yh1Var.z0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(xd6.M0(2131754201, null), new fd(this) { // from class: eh1
            public final /* synthetic */ yh1 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i) {
                byte b22 = b2;
                yh1 yh1Var = this.b;
                switch (b22) {
                    case 0:
                        yh1Var.finishFragment();
                        break;
                    default:
                        yh1Var.z0();
                        break;
                }
            }
        });
        showDialog(idVar);
        vsb.X((TextView) idVar.c(-2), xrb.q7, getResourceProvider());
    }

    public final void c1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            lh1 lh1Var = this.O;
            if (lh1Var != null) {
                lh1Var.f();
            }
            d1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        r7 d;
        ef7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = gd2.F(M0);
            this.f = F;
            this.e = F;
            long G = gd2.G(M0);
            this.n = G;
            this.h = G;
            int I = gd2.I(M0);
            this.s = I;
            this.r = I;
            long J = gd2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = kf2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        r8 r8Var = new r8(this, (byte) 21);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(xd6.M0(2131752393, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(r8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(xd6.M0(2131752393, null));
            this.actionBar.setActionBarMenuOnItemClick(r8Var);
        }
        p59 p59Var = new p59(R.raw.sun_outline, hl.M(28.0f), hl.M(28.0f), true, null);
        this.L = p59Var;
        p59Var.h = true;
        if (this.K) {
            p59Var.H(35);
            this.L.K(36);
        } else {
            p59Var.K(0);
            this.L.H(0);
        }
        this.L.a0 = true;
        int v0 = xrb.v0(xrb.J9, this.resourceProvider);
        this.L.L(v0, "Sunny");
        this.L.L(v0, "Path 6");
        this.L.L(v0, "Path");
        this.L.L(v0, "Path 5");
        cpa cpaVar2 = this.simpleActionBar;
        if (cpaVar2 != null) {
            jpa u = cpaVar2.u();
            p59 p59Var2 = this.L;
            u.getClass();
            d = u.b(1, 0, null, p59Var2, hl.M(48.0f), null);
        } else {
            d = this.actionBar.t().d(1, this.L);
        }
        this.M = d;
        FrameLayout frameLayout = new FrameLayout(context);
        i1();
        A0();
        if (this.d) {
            this.N.setBackgroundColor(getThemedColor(xrb.a7));
        } else {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        }
        ra9 ra9Var = this.N;
        lh1 lh1Var = new lh1(this);
        this.O = lh1Var;
        ra9Var.setAdapter(lh1Var);
        new u75(3);
        this.N.setLayoutManager(new e76());
        frameLayout.addView(this.N, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.N.setItemAnimator(lc3Var);
        d51 d51Var = new d51(this.resourceProvider, context, true);
        d51Var.setRoundRadius(24);
        this.Q = d51Var;
        d51Var.i(xd6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new t81(this, (byte) 7));
        d1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            vsb.h(xrb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().b(this.P));
        }
        this.P.addView(this.Q, rwe.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, rwe.e(-1, 68, 80));
        setBulletinDelegate(new s10(this, (byte) 4));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public void d1(boolean z) {
        if (this.Q == null || this.c == null) {
            return;
        }
        int Y0 = Y0();
        if (this.b >= Y0) {
            this.Q.g(null, z);
            return;
        }
        if (this.J == null) {
            this.J = new SpannableStringBuilder("l");
            gn2 gn2Var = new gn2(R.drawable.mini_switch_lock, 0);
            gn2Var.n = 1;
            this.J.setSpan(gn2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) xd6.G(Y0, "BoostLevelRequired", new Object[0]));
        this.Q.g(spannableStringBuilder, z);
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.q3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                c1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == lq7.W2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().G0().a(j, new ch1(this, b));
        } else if (i == lq7.y1 && j == ((Long) objArr[0]).longValue()) {
            zm5 zm5Var = this.parentLayout;
            if (zm5Var == null || zm5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public void f1(boolean z) {
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(xrb.A8) : -1);
            this.actionBar.H((!this.d || this.s == -1) ? getThemedColor(xrb.v8) : -1, false);
            this.actionBar.G(getThemedColor(xrb.t8), false);
        }
        if (z) {
            return;
        }
        this.O.f();
        hl.e0(this.N, new bm0(this));
        if (this.d) {
            this.P.setBackgroundColor(getThemedColor(xrb.a7));
        }
        this.Q.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void g1(boolean z) {
        a77 messageObject;
        View B0 = B0(this.T);
        View B02 = B0(this.U ? 1 : 0);
        View B03 = B0(this.V);
        View B04 = B0(this.X);
        if (B0 instanceof qub) {
            qub qubVar = (qub) B0;
            fc2[] cells = qubVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                fc2 fc2Var = cells[i];
                if (fc2Var != null && (messageObject = fc2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = zp8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            qubVar.setOverrideBackground(e);
        }
        if (B02 instanceof j78) {
            ((j78) B02).a(this.f, z);
        } else if (B02 instanceof ph1) {
            ((ph1) B02).a(this.f, z);
        }
        if (B03 instanceof mh1) {
            mh1 mh1Var = (mh1) B03;
            mh1Var.a(this.currentAccount, this.f, true);
            mh1Var.c(this.n, false, z);
        }
        if (B04 instanceof wh1) {
            wh1 wh1Var = (wh1) B04;
            String h = kf2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            wh1Var.a(h, z);
            wh1Var.setGalleryWallpaper(this.H);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.N;
    }

    public final void h1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View B0 = B0(this.a0);
        View B02 = B0(this.c0);
        View B03 = B0(this.d0);
        View B04 = B0(this.g0);
        View B05 = B0(this.i0);
        View B06 = B0(this.k0);
        if (B0 instanceof rh1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                rh1 rh1Var = (rh1) B0;
                qh1 qh1Var = rh1Var.b;
                ue7 a = ue7.a(emojiStatus);
                qh1Var.c(a, true);
                rh1Var.a.c(a, true);
                qh1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                rh1 rh1Var2 = (rh1) B0;
                qh1 qh1Var2 = rh1Var2.b;
                int i = this.s;
                qh1Var2.b(i, true);
                rh1Var2.a.b(rh1Var2.h.currentAccount, i, true);
                qh1Var2.d(this.x, false, true);
            }
            rh1 rh1Var3 = (rh1) B0;
            qh1 qh1Var3 = rh1Var3.b;
            qh1Var3.e(ig3.f(this.E), false, true);
            qh1Var3.a(this.f);
            rh1Var3.updateColors();
        }
        if (B02 instanceof j78) {
            ((j78) B02).a(this.s, true);
        } else if (B02 instanceof ph1) {
            ((ph1) B02).a(this.f, true);
        }
        if (B03 instanceof mh1) {
            mh1 mh1Var = (mh1) B03;
            mh1Var.a(this.currentAccount, this.s, false);
            mh1Var.c(this.x, false, true);
        }
        if (B04 instanceof mh1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((mh1) B04).b(ue7.a(emojiStatus2));
            } else {
                ((mh1) B04).a(this.currentAccount, this.s, false);
            }
            ((mh1) B04).c(ig3.f(this.E), ig3.A(this.E), true);
        }
        boolean z = B05 instanceof mh1;
        long j = this.a;
        if (z) {
            mh1 mh1Var2 = (mh1) B05;
            mh1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 == null || (stickerSet2 = N0.emojiset) == null) {
                mh1Var2.c(0L, false, false);
            } else {
                mh1Var2.c(G0(stickerSet2), false, false);
            }
        }
        if (B06 instanceof mh1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 == null || (stickerSet = N02.stickerset) == null) {
                ((mh1) B06).c(0L, false, false);
            } else {
                ((mh1) B06).d(F0(stickerSet));
            }
        }
        i1();
    }

    public void i1() {
        lh1 lh1Var;
        lh1 lh1Var2;
        this.T = 0;
        this.U = true;
        this.V = 2;
        this.W = 3;
        this.X = 4;
        this.Y = 5;
        this.Z = 6;
        this.a0 = 7;
        this.c0 = 8;
        this.S = 10;
        this.d0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.f0 >= 0;
            this.S = 11;
            this.f0 = 10;
            if (!z && (lh1Var = this.O) != null) {
                lh1Var.i(10);
                this.O.g(this.d0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (lh1Var2 = this.O) != null) {
                lh1Var2.s(i);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !T0() || this.b < Y0();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[LOOP:1: B:32:0x009a->B:34:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j1() {
        SparseIntArray R0;
        int[] iArr;
        int i;
        vrb i2;
        View B0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (xrb.O0(string) == null || xrb.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        wrb wrbVar = xrb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            wrb O0 = !this.K ? xrb.O0(str2) : xrb.O0(str);
            this.s0.clear();
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? xrb.R0(null, str3, strArr) : xrb.R0(new File(O0.b), null, strArr);
            iArr = xrb.hm;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.s0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < R0.size(); i++) {
                this.s0.put(R0.keyAt(i), R0.valueAt(i));
            }
            i2 = O0.i(false);
            if (i2 != null) {
                i2.d(R0, this.s0);
            }
            this.z0.setColor(xrb.v0(xrb.d7, this.resourceProvider));
            this.I = zp8.e(this.I, this.currentAccount, this.G, this.K);
            B0 = B0(this.T);
            if (B0 instanceof qub) {
                return;
            }
            ((qub) B0).setOverrideBackground(this.I);
            return;
        }
        str = string;
        if (!this.K) {
        }
        this.s0.clear();
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        iArr = xrb.hm;
        if (iArr != null) {
        }
        while (i < R0.size()) {
        }
        i2 = O0.i(false);
        if (i2 != null) {
        }
        this.z0.setColor(xrb.v0(xrb.d7, this.resourceProvider));
        this.I = zp8.e(this.I, this.currentAccount, this.G, this.K);
        B0 = B0(this.T);
        if (B0 instanceof qub) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < Y0() || !T0()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        b1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, lq7.W2);
        getNotificationCenter().b(this, lq7.q3);
        getNotificationCenter().b(this, lq7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.W2);
        getNotificationCenter().n(this, lq7.q3);
        getNotificationCenter().n(this, lq7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.P == null) {
            return;
        }
        int M = hl.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.P.setLayoutParams(layoutParams);
        }
        if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
            this.P.setPadding(i, 0, i3, i4);
        }
        eg0.g(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), hl.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            y0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        os5 os5Var = this.mSystemInsets;
        onInsets(os5Var.a, os5Var.b, os5Var.c, os5Var.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(trb trbVar) {
        this.r0 = trbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void x0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(xrb.A8) : -1);
        this.actionBar.H((!this.d || this.s == -1) ? getThemedColor(xrb.v8) : -1, false);
    }

    public void y0() {
        x0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(xrb.s8));
        }
        ra9 ra9Var = this.N;
        if (ra9Var != null && this.d) {
            ra9Var.setBackgroundColor(getThemedColor(xrb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(xrb.a7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.Q.R) {
            return;
        }
        int i3 = this.b;
        int Y0 = Y0();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < Y0) {
            this.Q.setLoading(true);
            getMessagesController().G0().b(j2, this.c, new ch1(this, b4));
            return;
        }
        int[] iArr = {0};
        final ku0 ku0Var = new ku0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
        if (M0 == null) {
            ed4.d("channel is null in ChannelColorAcitivity");
            ls2.u(null, 2131743526, e31.b0(this), R.raw.error, 36);
            return;
        }
        this.Q.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLRPC.TL_channels_updateColor tL_channels_updateColor = new TLRPC.TL_channels_updateColor();
                    tL_channels_updateColor.channel = getMessagesController().h1(j3);
                    tL_channels_updateColor.for_profile = z;
                    peerColor = M0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        M0.profile_color = peerColor;
                        M0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tL_channels_updateColor.flags |= 4;
                        tL_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tL_channels_updateColor.flags |= 1;
                        tL_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tL_channels_updateColor, new RequestDelegate(this) { // from class: ah1
                        public final /* synthetic */ yh1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            ku0 ku0Var2 = ku0Var;
                            yh1 yh1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!kf2.t(this.F, this.G)) {
                    TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
                    tL_messages_setChatWallPaper.peer = getMessagesController().j1(j2);
                    TLRPC.WallPaper wallPaper = this.G;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(kf2.h(wallPaper));
                        int i4 = tL_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.G;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.G;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.G.id;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tL_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tL_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = kf2.h(this.G);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new RequestDelegate(this) { // from class: ah1
                        public final /* synthetic */ yh1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            ku0 ku0Var2 = ku0Var;
                            yh1 yh1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull N0 = getMessagesController().N0(j3);
                    kf2.e(this.currentAccount).p(j2, this.G);
                    if (N0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.G;
                        int i5 = N0.flags2;
                        if (wallPaper4 == null) {
                            N0.flags2 = i5 & (-129);
                            N0.wallpaper = null;
                        } else {
                            N0.flags2 = i5 | 128;
                            N0.wallpaper = wallPaper4;
                        }
                        getMessagesController().b4(N0);
                        lq7 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(lq7.T, N0, 0, bool, bool);
                    }
                }
                if (ig3.a(this.y, this.E)) {
                    TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus = new TLRPC.TL_channels_updateEmojiStatus();
                    tL_channels_updateEmojiStatus.channel = getMessagesController().h1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.E;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tL_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tL_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        M0.emoji_status = this.E;
                        M0.flags |= 512;
                    } else {
                        tL_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        M0.emoji_status = emojiStatus;
                        M0.flags |= 512;
                    }
                    getMessagesController().x5(j2, this.E);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tL_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: ah1
                        public final /* synthetic */ yh1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            ku0 ku0Var2 = ku0Var;
                            yh1 yh1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        yh1Var.getClass();
                                    }
                                    ku0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.Q.setLoading(r13);
                    return;
                }
                getMessagesController().a4(M0, r13);
                lq7 notificationCenter2 = getNotificationCenter();
                int i6 = ef7.s5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor2 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor2.channel = getMessagesController().h1(j3);
        tL_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = M0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            M0.color = peerColor2;
            M0.flags2 |= 128;
        }
        int i7 = tL_channels_updateColor2.flags;
        b2 = b;
        tL_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tL_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tL_channels_updateColor2.flags = i7 | 5;
            tL_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tL_channels_updateColor2, new RequestDelegate(this) { // from class: ah1
            public final /* synthetic */ yh1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                ku0 ku0Var2 = ku0Var;
                yh1 yh1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor3 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor3.channel = getMessagesController().h1(j3);
        tL_channels_updateColor3.for_profile = z;
        peerColor = M0.profile_color;
        if (peerColor == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j = this.x;
        if (j == 0) {
        }
        iArr[b3] = iArr[b3] + 1;
        final byte b52 = b2;
        getConnectionsManager().sendRequest(tL_channels_updateColor3, new RequestDelegate(this) { // from class: ah1
            public final /* synthetic */ yh1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                ku0 ku0Var2 = ku0Var;
                yh1 yh1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            yh1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                        } else {
                            yh1Var.getClass();
                        }
                        ku0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!kf2.t(this.F, this.G)) {
        }
        if (ig3.a(this.y, this.E)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void Z0(int i) {
    }
}
