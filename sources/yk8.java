// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yk8 extends e implements a38 {
    public final bb5 H;
    public final go0 I;
    public final bb5 J;
    public final go0 K;
    public e L;
    public zt1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public gm4 Q;
    public i5b R;
    public FrameLayout S;
    public FrameLayout T;
    public z71 U;
    public rk8 V;
    public boolean W;
    public qj9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final jgb b;
    public ek1 b0;
    public final jgb c;
    public float c0;
    public af6 d;
    public ValueAnimator d0;
    public bk8 e;
    public boolean e0;
    public final int f;
    public t26 f0;
    public final bq9 g0;
    public rk8 h;
    public final bq9 h0;
    public rk8 n;
    public boolean r;
    public krd s;
    public final SparseIntArray w;
    public final vg7 x;
    public final vg7 y;

    public yk8() {
        super(null);
        this.f = an.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = ord.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = t26.e;
        bq9 bq9Var = new bq9(0, false);
        this.g0 = bq9Var;
        bq9 bq9Var2 = new bq9(0, false);
        this.h0 = bq9Var2;
        bb5 bb5Var = new bb5();
        this.H = bb5Var;
        go0 go0Var = new go0(bb5Var, bb5Var, bb5Var);
        this.I = go0Var;
        bb5 bb5Var2 = new bb5();
        this.J = bb5Var2;
        go0 go0Var2 = new go0(bb5Var2, bb5Var2, bb5Var2);
        this.K = go0Var2;
        go0Var.g = bq9Var;
        go0Var.f = bq9Var2;
        go0Var2.g = bq9Var;
        go0Var2.f = bq9Var2;
        this.a = false;
        sgb.v(this.currentAccount, false).U();
        jgb jgbVar = new jgb(this.currentAccount, 0L, false);
        this.b = jgbVar;
        jgbVar.g(8, false);
        jgbVar.a();
        jgb jgbVar2 = new jgb(this.currentAccount, 0L, false);
        this.c = jgbVar2;
        jgbVar2.g(8, false);
        jgbVar2.f = true;
        jgbVar2.a();
        this.resourceProvider = new ze(this, (byte) 3);
        this.x = new vg7(0, false, false, this.resourceProvider);
        this.y = new vg7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return ord.a(0.5f, (an.B(i) > 0.2f ? 1 : (an.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public static boolean M0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r6 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_peerColorCollectible ? r10.collectible_id : 0)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010c, code lost:
    
        if (r6 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible ? ((org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible) r10).collectible_id : 0)) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [org.telegram.tgnet.TLRPC$TL_emojiStatusEmpty] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17, types: [org.telegram.tgnet.TLRPC$TL_inputEmojiStatusCollectible] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        TLRPC.PeerColor peerColor;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        if (this.a0) {
            return;
        }
        byte b = 2;
        if (this.a) {
            finishFragment();
        } else {
            if (!getUserConfig().p()) {
                return;
            }
            TLRPC.User f = getUserConfig().f();
            ArrayList arrayList = new ArrayList();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            if (this.h.h == zfe.f(f) && this.h.n == zfe.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.Y = true;
            zuc zucVar = new zuc();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = zucVar.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                zucVar.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                zucVar.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                zucVar.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                zucVar.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                rk8 rk8Var = this.h;
                int i2 = rk8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = rk8Var.n;
                if (j2 != 0) {
                    zucVar.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            arrayList.add(zucVar);
            if (this.n.h == zfe.n(f) && this.n.n == zfe.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            zuc zucVar2 = new zuc();
            zucVar2.for_profile = true;
            f.flags2 |= 512;
            rk8 rk8Var2 = this.n;
            if (rk8Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = zucVar2.color;
                if (peerColor4 == null) {
                    zucVar2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    zucVar2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                rk8 rk8Var3 = this.n;
                int i5 = rk8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                rk8Var2 = rk8Var3;
            }
            if (rk8Var2.n != 0) {
                int i6 = zucVar2.flags;
                zucVar2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = zucVar2.color;
                if (peerColor6 == null) {
                    zucVar2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    zucVar2.color = peerColor6;
                }
                peerColor6.flags |= 2;
                TLRPC.PeerColor peerColor7 = f.profile_color;
                long j4 = this.n.n;
                peerColor7.background_emoji_id = j4;
                peerColor6.background_emoji_id = j4;
            } else {
                peerColor.flags &= -3;
                peerColor.background_emoji_id = 0L;
            }
            arrayList.add(zucVar2);
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || dm3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    for (int i7 = 0; i7 < this.n.p0.size(); i7++) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.n.p0.get(i7);
                        if (tL_starGiftUnique2.id == j5) {
                            tL_starGiftUnique = tL_starGiftUnique2;
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique != null) {
                    tL_emojiStatusEmpty = new TLRPC.TL_inputEmojiStatusCollectible();
                    tL_emojiStatusEmpty.collectible_id = tL_starGiftUnique.id;
                }
                TLRPC.EmojiStatus emojiStatus2 = tL_emojiStatusEmpty;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                getMessagesController().B5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new wi8(this, arrayList2, b));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                kq7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((zuc) obj, new ok7(messagesController, (byte) 27));
            }
            getMessagesController().p4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        e38 notificationCenter = getNotificationCenter();
        int i9 = kq7.A5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void J0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new w19((e) this, 23, true));
            return;
        }
        rk8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        rk8 rk8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == rk8Var) {
                rk8Var = this.n;
            }
            if (rk8Var.M != null) {
                rk8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == rk8Var) {
            rk8Var = this.n;
        }
        rk8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        wj8 wj8Var = new wj8(this, b);
        long e = mfe.h(this.currentAccount).e();
        il ilVar = tL_starGiftUnique2.resale_ton_only ? il.b : il.a;
        sgb.u(this.currentAccount, ilVar).E(tL_starGiftUnique2, e, null, true, new yj8(this, ilVar, tL_starGiftUnique2, e, wj8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(ord.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((eo0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((eo0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int f = ((double) an.B(getThemedColor(ord.X5))) > 0.72d ? gr2.f(0.085f, getThemedColor(ord.U6), this.e.getColor()) : getThemedColor(ord.U6);
        this.d.setBackgroundColor(f);
        bb5 bb5Var = this.J;
        if (bb5Var.b != f) {
            bb5Var.a(f);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((eo0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final rk8 N0() {
        zt1 zt1Var = this.M;
        return (zt1Var == null || zt1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wj8 wj8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        jdb jdbVar = new jdb(ilVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        ldb ldbVar = new ldb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, jdbVar, this.currentAccount, j, qz6.l(tL_starGiftUnique.num, ',', sb), false, new zj8(this, zArr, tL_starGiftUnique, j, wj8Var, (byte) 0));
        ldbVar.h.setOnDismissListener(new bh(zArr, wj8Var, (byte) 13));
        ldbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, wj8 wj8Var, jdb jdbVar, f31 f31Var) {
        zArr[0] = true;
        f31Var.d();
        sgb.u(this.currentAccount, jdbVar.a).f(jdbVar.b, tL_starGiftUnique, j, null, true, new en7(f31Var, wj8Var, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r18.M.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.h) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if ((r18.M.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.n) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0() {
        ArrayList<Integer> arrayList;
        sk8 sk8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                rk8 rk8Var = this.h;
                if (rk8Var.h >= 0) {
                    x51.b0(this.L).M(sk8.a(this.currentAccount, this.h.h), qo6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                } else {
                    if (rk8Var.s == null) {
                        return;
                    }
                    x51 b0 = x51.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = sk8.j;
                    if (!ord.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        sk8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        sk8Var = new sk8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(sk8Var, qo6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                rk8 rk8Var2 = this.n;
                if (rk8Var2.h < 0) {
                    long j = rk8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        x51 b02 = x51.b0(eVar);
                        TLRPC.Document e = pn.e(this.currentAccount, this.n.n);
                        String M0 = qo6.M0(z2 ? 2131752254 : 2131743187, null);
                        b02.getClass();
                        x41 x41Var = new x41(b02.X(), b02.c);
                        boolean N4 = vh7.N4(e);
                        tj9 tj9Var = x41Var.a;
                        if (N4) {
                            qsd.s(tj9Var, ord.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        x41Var.i(e, new String[0]);
                        tj9Var.i();
                        x41Var.b.setText(M0);
                        x41Var.b.setTextSize(1, 14.0f);
                        x41Var.b.setSingleLine(false);
                        x41Var.b.setMaxLines(3);
                        b02.b(x41Var, 2750).j();
                    } else {
                        sw2.v(null, z2 ? 2131752252 : 2131743185, x51.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    x51.b0(this.L).M(sk8.c(this.currentAccount, this.n.h), qo6.M0(z2 ? 2131752255 : 2131743188, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        i5b i5bVar = this.R;
        if (i5bVar != null) {
            i5bVar.setTextColor(getThemedColor(ord.u8));
        }
        this.h.g();
        this.n.g();
        bk8 bk8Var = this.e;
        if (bk8Var != null) {
            bk8Var.a = ord.u0(ord.U6, bk8Var.b);
            bk8Var.a();
            bk8Var.invalidate();
        }
        S0();
        K0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void S0() {
        if (this.e != null) {
            L0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.Q != null) {
                zt1 zt1Var = this.M;
                float a = x0h.a(((zt1Var == null ? 0.0f : zt1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                gm4 gm4Var = this.Q;
                int f = gr2.f(a, tabsViewBackgroundColor, getThemedColor(ord.X5));
                int f2 = gr2.f(a, -1, getThemedColor(ord.U6));
                int f3 = gr2.f(a, -1, getThemedColor(ord.t6));
                int f4 = gr2.f(a, tabsViewBackgroundColor, getThemedColor(ord.A6));
                gm4Var.a.setColor(f);
                gm4Var.b.setColor(f2);
                gm4Var.d = f3;
                gm4Var.e = f4;
                gm4Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setVisibility(8);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        af6 af6Var = new af6((byte) 6, context, this);
        this.d = af6Var;
        this.fragmentView = af6Var;
        this.h = new rk8(this, context, 1);
        this.n = new rk8(this, context, 0);
        bk8 bk8Var = new bk8(this, context, this.resourceProvider);
        this.e = bk8Var;
        bk8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, tzg.e(-1, -2, 55));
        zt1 zt1Var = new zt1((byte) 5, context, this);
        this.M = zt1Var;
        zt1Var.setAdapter(new xq2(this, (byte) 4));
        af6Var.addView(this.M, tzg.e(-1, -1, e38.D1));
        z71 z71Var = new z71(getResourceProvider(), context, true);
        this.U = z71Var;
        z71Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: xj8
            public final /* synthetic */ yk8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                yk8 yk8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        yk8Var.J0();
                        break;
                    case 1:
                        if (yk8Var.onBackPressed(true)) {
                            yk8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        yk8 yk8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) yk8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        yk8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ek1 ek1Var = new ek1(yk8Var2, yk8Var2.getParentActivity(), canvas, (yk8Var2.O.getMeasuredWidth() / 2.0f) + f, (yk8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yk8Var2.b0 = ek1Var;
                        ek1Var.setOnTouchListener(new q72((byte) 13));
                        yk8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(yk8Var2, b5));
                        yk8Var2.d0.addListener(new j58(yk8Var2, (byte) 7));
                        yk8Var2.d0.setDuration(400L);
                        yk8Var2.d0.setInterpolator(tz3.e);
                        yk8Var2.d0.start();
                        frameLayout2.addView(yk8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new s28(yk8Var2, (byte) 21));
                        break;
                }
            }
        });
        this.S.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.S.addView(this.U, tzg.c(-1.0f, -1));
        View view = this.S;
        eo0 c = this.I.c(view, null, false);
        c.q(r1g.j(this.resourceProvider));
        c.s(an.M(28.0f));
        c.r(an.M(5.0f));
        view.setBackground(c);
        m6h.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, tzg.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        no0 no0Var = new no0(this.K.c(this.T, null, false));
        no0Var.b(an.M(40.0f), true);
        no0Var.K = e38.w3;
        this.T.setBackground(no0Var);
        rk8 N0 = N0();
        z71 z71Var2 = this.U;
        if (z71Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            ti4 ti4Var = N0.e;
            z71Var2.i((CharSequence) ti4Var.b, false, true);
            this.U.g((SpannableStringBuilder) ti4Var.c, false);
        }
        af6Var.addView(this.T, tzg.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        af6Var.addView(frameLayout3, tzg.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            i5b i5bVar = new i5b(context);
            this.R = i5bVar;
            i5bVar.l(qo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            qsd.W(this.R, ord.u8, getResourceProvider());
            this.R.setTypeface(an.o());
            this.P.addView(this.R, tzg.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            gm4 gm4Var = new gm4(context);
            this.Q = gm4Var;
            gm4Var.setTabs(qo6.M0(z ? 2131752361 : 2131743195, null), qo6.M0(z ? 2131752362 : 2131743196, null));
            this.Q.r = new wj8(this, b2);
            S0();
            this.P.addView(this.Q, tzg.e(-1, 40, 17));
        }
        bk8 bk8Var2 = this.e;
        if (bk8Var2 != null) {
            bk8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                an.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = ord.o8;
        qsd.R(imageView2, ord.d0(getThemedColor(i), 1, -1), null, qsd.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: xj8
            public final /* synthetic */ yk8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                yk8 yk8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        yk8Var.J0();
                        break;
                    case 1:
                        if (yk8Var.onBackPressed(true)) {
                            yk8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        yk8 yk8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) yk8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        yk8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ek1 ek1Var = new ek1(yk8Var2, yk8Var2.getParentActivity(), canvas, (yk8Var2.O.getMeasuredWidth() / 2.0f) + f, (yk8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yk8Var2.b0 = ek1Var;
                        ek1Var.setOnTouchListener(new q72((byte) 13));
                        yk8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(yk8Var2, b5));
                        yk8Var2.d0.addListener(new j58(yk8Var2, (byte) 7));
                        yk8Var2.d0.setDuration(400L);
                        yk8Var2.d0.setInterpolator(tz3.e);
                        yk8Var2.d0.start();
                        frameLayout22.addView(yk8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new s28(yk8Var2, (byte) 21));
                        break;
                }
            }
        });
        m6h.a(this.N);
        this.P.addView(this.N, tzg.e(54, 54, 19));
        qj9 qj9Var = new qj9(R.raw.sun_outline, an.M(28.0f), an.M(28.0f), true, null);
        this.X = qj9Var;
        qj9Var.h = true;
        if (this.W) {
            qj9Var.I(35);
            this.X.L(36);
        } else {
            qj9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = ord.v0(null, ord.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        qsd.R(this.O, ord.d0(getThemedColor(i), 1, -1), null, qsd.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: xj8
            public final /* synthetic */ yk8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                yk8 yk8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        yk8Var.J0();
                        break;
                    case 1:
                        if (yk8Var.onBackPressed(true)) {
                            yk8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        yk8 yk8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) yk8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        yk8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        yk8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        yk8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ek1 ek1Var = new ek1(yk8Var2, yk8Var2.getParentActivity(), canvas, (yk8Var2.O.getMeasuredWidth() / 2.0f) + f, (yk8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        yk8Var2.b0 = ek1Var;
                        ek1Var.setOnTouchListener(new q72((byte) 13));
                        yk8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        yk8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new fk1(yk8Var2, b5));
                        yk8Var2.d0.addListener(new j58(yk8Var2, (byte) 7));
                        yk8Var2.d0.setDuration(400L);
                        yk8Var2.d0.setInterpolator(tz3.e);
                        yk8Var2.d0.start();
                        frameLayout22.addView(yk8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new s28(yk8Var2, (byte) 21));
                        break;
                }
            }
        });
        this.P.addView(this.O, tzg.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        bk8 bk8Var3 = this.e;
        bk8Var3.getClass();
        bk8Var3.a = ord.u0(ord.U6, bk8Var3.b);
        bk8Var3.a();
        bk8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        ak8 ak8Var = new ak8(this, b2);
        WeakHashMap weakHashMap = sne.a;
        kne.i(view2, ak8Var);
        return this.d;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == e38.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == e38.M3) {
                this.h.d();
                this.n.d();
            } else if (i == e38.L3) {
                this.h.d();
                this.n.d();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final zz3 getEdgeToEdgeSupportMode() {
        return zz3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return c7h.a(new k30(this, (byte) 12), ord.X5, ord.A6, ord.t6, ord.c6, ord.U6, ord.v6, ord.j7, ord.Z5, ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        bk8 bk8Var = this.e;
        return bk8Var == null ? super.isLightStatusBar() : gr2.h(bk8Var.getColor()) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.a || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.a;
        if (z2 || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.onBackPressed(z);
        }
        if (z && getVisibleDialog() == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = qo6.M0(z2 ? 2131752359 : 2131743194, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(z2 ? 2131752358 : 2131743193, null);
            alertDialog$Builder.g(qo6.M0(2131751292, null), new ak8(this, (byte) 1));
            alertDialog$Builder.j(qo6.M0(2131754169, null), new ak8(this, (byte) 2));
            showDialog(dfVar);
            qsd.X((TextView) dfVar.d(-2), ord.k7, getResourceProvider());
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        setBulletinDelegate(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.TL_emojiList tL_emojiList;
        Throwable th;
        getNotificationCenter().b(this, e38.o5);
        getNotificationCenter().b(this, e38.M3);
        getNotificationCenter().b(this, e38.L3);
        setBulletinDelegate(new d10((byte) 9));
        q57 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = xr1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = l.getString("replyicons", null);
        long j = l.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.R1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    mk4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    isc iscVar = new isc();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(iscVar, new o27(mediaDataController, l, (byte) 2));
                    if (kq7.w1(this.currentAccount).K3 == null) {
                    }
                    return super.onFragmentCreate();
                }
            } catch (Throwable th3) {
                tL_emojiList = null;
                th = th3;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 != null || System.currentTimeMillis() - j > 86400000) {
            isc iscVar2 = new isc();
            if (tL_emojiList2 != null) {
                iscVar2.hash = tL_emojiList2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(iscVar2, new o27(mediaDataController, l, (byte) 2));
        } else {
            boolean z = a41.a;
        }
        if (kq7.w1(this.currentAccount).K3 == null) {
            boolean z2 = a41.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.o5);
        getNotificationCenter().n(this, e38.M3);
        getNotificationCenter().n(this, e38.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(krd krdVar) {
        this.s = krdVar;
    }
}
