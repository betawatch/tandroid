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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xc8 extends e implements nv7 {
    public final i55 E;
    public final tm0 F;
    public final i55 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public th4 N;
    public vva O;
    public FrameLayout P;
    public FrameLayout Q;
    public o61 R;
    public qc8 S;
    public boolean T;
    public db9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public si1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final u6b b;
    public boolean b0;
    public final u6b c;
    public uw5 c0;
    public s86 d;
    public final qh9 d0;
    public zb8 e;
    public final qh9 e0;
    public final int f;
    public qc8 h;
    public qc8 n;
    public boolean r;
    public yxb s;
    public final SparseIntArray w;
    public final z97 x;
    public final z97 y;

    public xc8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = cyb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = uw5.e;
        qh9 qh9Var = new qh9(0, false);
        this.d0 = qh9Var;
        qh9 qh9Var2 = new qh9(0, false);
        this.e0 = qh9Var2;
        i55 i55Var = new i55();
        this.E = i55Var;
        tm0 tm0Var = new tm0(i55Var, i55Var, i55Var);
        this.F = tm0Var;
        i55 i55Var2 = new i55();
        this.G = i55Var2;
        tm0 tm0Var2 = new tm0(i55Var2, i55Var2, i55Var2);
        this.H = tm0Var2;
        tm0Var.g = qh9Var;
        tm0Var.f = qh9Var2;
        tm0Var2.g = qh9Var;
        tm0Var2.f = qh9Var2;
        this.a = false;
        d7b.v(this.currentAccount, false).U();
        u6b u6bVar = new u6b(this.currentAccount, 0L, false);
        this.b = u6bVar;
        u6bVar.g(8, false);
        u6bVar.a();
        u6b u6bVar2 = new u6b(this.currentAccount, 0L, false);
        this.c = u6bVar2;
        u6bVar2.g(8, false);
        u6bVar2.f = true;
        u6bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new z97(0, false, false, this.resourceProvider);
        this.y = new z97(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        return cyb.a(0.5f, (bm.B(i) > 0.2f ? 1 : (bm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public static boolean F0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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
    public final void B0() {
        TLRPC.PeerColor peerColor;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        if (this.X) {
            return;
        }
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
            if (this.h.h == rlc.f(f) && this.h.n == rlc.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.V = true;
            TL_account.updateColor updatecolor = new TL_account.updateColor();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = updatecolor.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                updatecolor.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                updatecolor.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                updatecolor.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                updatecolor.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                qc8 qc8Var = this.h;
                int i2 = qc8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = qc8Var.n;
                if (j2 != 0) {
                    updatecolor.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            arrayList.add(updatecolor);
            if (this.n.h == rlc.n(f) && this.n.n == rlc.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.W = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            TL_account.updateColor updatecolor2 = new TL_account.updateColor();
            updatecolor2.for_profile = true;
            f.flags2 |= 512;
            qc8 qc8Var2 = this.n;
            if (qc8Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = updatecolor2.color;
                if (peerColor4 == null) {
                    updatecolor2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    updatecolor2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                qc8 qc8Var3 = this.n;
                int i5 = qc8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                qc8Var2 = qc8Var3;
            }
            if (qc8Var2.n != 0) {
                int i6 = updatecolor2.flags;
                updatecolor2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = updatecolor2.color;
                if (peerColor6 == null) {
                    updatecolor2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    updatecolor2.color = peerColor6;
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
            arrayList.add(updatecolor2);
            if (!F0(f.emoji_status, this.n.r) && (this.n.r != null || si3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    for (int i7 = 0; i7 < this.n.m0.size(); i7++) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.n.m0.get(i7);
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
                getMessagesController().v5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new g28(this, arrayList2, (byte) 17));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                lj7 messagesController = getMessagesController();
                messagesController.z4++;
                messagesController.A4++;
                getConnectionsManager().sendRequest((TL_account.updateColor) obj, new wd7(messagesController, (byte) 26));
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            J0();
        }
        this.X = true;
        rv7 notificationCenter = getNotificationCenter();
        int i9 = lj7.w5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void C0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new rt8((e) this, 23, true));
            return;
        }
        qc8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        qc8 qc8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (G0 == qc8Var) {
                qc8Var = this.n;
            }
            if (qc8Var.J != null) {
                qc8Var.c();
            }
            B0();
            finishFragment();
            J0();
            return;
        }
        if (G0 == qc8Var) {
            qc8Var = this.n;
        }
        qc8Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
        ub8 ub8Var = new ub8(this, b);
        long e = dlc.h(this.currentAccount).e();
        jk jkVar = tL_starGiftUnique2.resale_ton_only ? jk.b : jk.a;
        d7b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new wb8(this, jkVar, tL_starGiftUnique2, e, ub8Var));
    }

    public final void D0() {
        this.E.a(getThemedColor(cyb.X5));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((rm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int f = ((double) bm.B(getThemedColor(cyb.X5))) > 0.72d ? hp2.f(0.085f, getThemedColor(cyb.U6), this.e.getColor()) : getThemedColor(cyb.U6);
        this.d.setBackgroundColor(f);
        i55 i55Var = this.G;
        if (i55Var.b != f) {
            i55Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((rm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final qc8 G0() {
        rs1 rs1Var = this.J;
        return (rs1Var == null || rs1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ub8 ub8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        u3b u3bVar = new u3b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        w3b w3bVar = new w3b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, u3bVar, this.currentAccount, j, d37.m(tL_starGiftUnique.num, ',', sb), false, new xb8(this, zArr, tL_starGiftUnique, j, ub8Var, (byte) 0));
        w3bVar.h.setOnDismissListener(new bg(zArr, ub8Var, (byte) 13));
        w3bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ub8 ub8Var, u3b u3bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        d7b.u(this.currentAccount, u3bVar.a).f(u3bVar.b, tL_starGiftUnique, j, null, true, new bh7(u11Var, ub8Var, (byte) 7));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r18.J.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.h) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if ((r18.J.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.n) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        ArrayList<Integer> arrayList;
        rc8 rc8Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                qc8 qc8Var = this.h;
                if (qc8Var.h >= 0) {
                    m41.b0(this.I).M(rc8.a(this.currentAccount, this.h.h), hi6.M0(z2 ? 2131752404 : 2131743314, null)).j();
                } else {
                    if (qc8Var.s == null) {
                        return;
                    }
                    m41 b0 = m41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = rc8.j;
                    if (!cyb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        rc8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        rc8Var = new rc8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(rc8Var, hi6.M0(z2 ? 2131752404 : 2131743314, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                qc8 qc8Var2 = this.n;
                if (qc8Var2.h < 0) {
                    long j = qc8Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        m41 b02 = m41.b0(eVar);
                        TLRPC.Document e = qm.e(this.currentAccount, this.n.n);
                        String M0 = hi6.M0(z2 ? 2131752289 : 2131743296, null);
                        b02.getClass();
                        l31 l31Var = new l31(b02.X(), b02.c);
                        boolean D4 = ab7.D4(e);
                        gb9 gb9Var = l31Var.a;
                        if (D4) {
                            ezb.s(gb9Var, cyb.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        l31Var.i(e, new String[0]);
                        gb9Var.i();
                        l31Var.b.setText(M0);
                        l31Var.b.setTextSize(1, 14.0f);
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(3);
                        b02.b(l31Var, 2750).j();
                    } else {
                        zu2.u(null, z2 ? 2131752287 : 2131743294, m41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    m41.b0(this.I).M(rc8.c(this.currentAccount, this.n.h), hi6.M0(z2 ? 2131752290 : 2131743297, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void K0() {
        vva vvaVar = this.O;
        if (vvaVar != null) {
            vvaVar.setTextColor(getThemedColor(cyb.u8));
        }
        this.h.g();
        this.n.g();
        zb8 zb8Var = this.e;
        if (zb8Var != null) {
            zb8Var.a = cyb.u0(cyb.U6, zb8Var.b);
            zb8Var.a();
            zb8Var.invalidate();
        }
        L0();
        D0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void L0() {
        if (this.e != null) {
            E0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                rs1 rs1Var = this.J;
                float a = m4f.a(((rs1Var == null ? 0.0f : rs1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                th4 th4Var = this.N;
                int f = hp2.f(a, tabsViewBackgroundColor, getThemedColor(cyb.X5));
                int f2 = hp2.f(a, -1, getThemedColor(cyb.U6));
                int f3 = hp2.f(a, -1, getThemedColor(cyb.t6));
                int f4 = hp2.f(a, tabsViewBackgroundColor, getThemedColor(cyb.A6));
                th4Var.a.setColor(f);
                th4Var.b.setColor(f2);
                th4Var.d = f3;
                th4Var.e = f4;
                th4Var.invalidate();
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
        s86 s86Var = new s86((byte) 6, context, this);
        this.d = s86Var;
        this.fragmentView = s86Var;
        this.h = new qc8(this, context, 1);
        this.n = new qc8(this, context, 0);
        zb8 zb8Var = new zb8(this, context, this.resourceProvider);
        this.e = zb8Var;
        zb8Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, h3f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new yo2(this, (byte) 4));
        s86Var.addView(this.J, h3f.e(-1, -1, rv7.D1));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        this.R = o61Var;
        o61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: vb8
            public final /* synthetic */ xc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                xc8 xc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        xc8Var.C0();
                        break;
                    case 1:
                        if (xc8Var.onBackPressed(true)) {
                            xc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        xc8 xc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) xc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xc8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        xc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(xc8Var2, xc8Var2.getParentActivity(), canvas, (xc8Var2.L.getMeasuredWidth() / 2.0f) + f, (xc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        xc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xc8Var2, b5));
                        xc8Var2.a0.addListener(new b48(xc8Var2, (byte) 5));
                        xc8Var2.a0.setDuration(400L);
                        xc8Var2.a0.setInterpolator(dw3.e);
                        xc8Var2.a0.start();
                        frameLayout2.addView(xc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new i38(xc8Var2, (byte) 13));
                        break;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, h3f.c(-1.0f, -1));
        View view = this.P;
        rm0 c = this.F.c(view, null, false);
        c.q(q4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        r9f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, h3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = rv7.w3;
        this.Q.setBackground(an0Var);
        qc8 G0 = G0();
        o61 o61Var2 = this.R;
        if (o61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            qq4 qq4Var = G0.e;
            o61Var2.i((CharSequence) qq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) qq4Var.c, false);
        }
        s86Var.addView(this.Q, h3f.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        s86Var.addView(frameLayout3, h3f.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            vva vvaVar = new vva(context);
            this.O = vvaVar;
            vvaVar.l(hi6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            ezb.W(this.O, cyb.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, h3f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            th4 th4Var = new th4(context);
            this.N = th4Var;
            th4Var.setTabs(hi6.M0(z ? 2131752396 : 2131743304, null), hi6.M0(z ? 2131752397 : 2131743305, null));
            this.N.r = new ub8(this, b2);
            L0();
            this.M.addView(this.N, h3f.e(-1, 40, 17));
        }
        zb8 zb8Var2 = this.e;
        if (zb8Var2 != null) {
            zb8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = cyb.o8;
        ezb.R(imageView2, cyb.c0(getThemedColor(i), 1, -1), null, ezb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: vb8
            public final /* synthetic */ xc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                xc8 xc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        xc8Var.C0();
                        break;
                    case 1:
                        if (xc8Var.onBackPressed(true)) {
                            xc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        xc8 xc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) xc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        xc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(xc8Var2, xc8Var2.getParentActivity(), canvas, (xc8Var2.L.getMeasuredWidth() / 2.0f) + f, (xc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        xc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xc8Var2, b5));
                        xc8Var2.a0.addListener(new b48(xc8Var2, (byte) 5));
                        xc8Var2.a0.setDuration(400L);
                        xc8Var2.a0.setInterpolator(dw3.e);
                        xc8Var2.a0.start();
                        frameLayout22.addView(xc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new i38(xc8Var2, (byte) 13));
                        break;
                }
            }
        });
        r9f.a(this.K);
        this.M.addView(this.K, h3f.e(54, 54, 19));
        db9 db9Var = new db9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = db9Var;
        db9Var.h = true;
        if (this.T) {
            db9Var.I(35);
            this.U.L(36);
        } else {
            db9Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int v0 = cyb.v0(null, cyb.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        ezb.R(this.L, cyb.c0(getThemedColor(i), 1, -1), null, ezb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: vb8
            public final /* synthetic */ xc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                xc8 xc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        xc8Var.C0();
                        break;
                    case 1:
                        if (xc8Var.onBackPressed(true)) {
                            xc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        xc8 xc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) xc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        xc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(xc8Var2, xc8Var2.getParentActivity(), canvas, (xc8Var2.L.getMeasuredWidth() / 2.0f) + f, (xc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xc8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        xc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(xc8Var2, b5));
                        xc8Var2.a0.addListener(new b48(xc8Var2, (byte) 5));
                        xc8Var2.a0.setDuration(400L);
                        xc8Var2.a0.setInterpolator(dw3.e);
                        xc8Var2.a0.start();
                        frameLayout22.addView(xc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new i38(xc8Var2, (byte) 13));
                        break;
                }
            }
        });
        this.M.addView(this.L, h3f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        zb8 zb8Var3 = this.e;
        zb8Var3.getClass();
        zb8Var3.a = cyb.u0(cyb.U6, zb8Var3.b);
        zb8Var3.a();
        zb8Var3.invalidate();
        D0();
        E0();
        View view2 = this.fragmentView;
        yb8 yb8Var = new yb8(this, b2);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(view2, yb8Var);
        return this.d;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == rv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == rv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == rv7.I3) {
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
    public final jw3 getEdgeToEdgeSupportMode() {
        return jw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jaf.a(new b20(this, (byte) 12), cyb.X5, cyb.A6, cyb.t6, cyb.c6, cyb.U6, cyb.v6, cyb.j7, cyb.Z5, cyb.a6, cyb.I6, cyb.J6, cyb.K6, cyb.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        zb8 zb8Var = this.e;
        return zb8Var == null ? super.isLightStatusBar() : hp2.h(zb8Var.getColor()) > 0.699999988079071d;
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
            String M0 = hi6.M0(z2 ? 2131752394 : 2131743303, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(z2 ? 2131752393 : 2131743302, null);
            alertDialog$Builder.g(hi6.M0(2131751328, null), new yb8(this, (byte) 1));
            alertDialog$Builder.j(hi6.M0(2131754201, null), new yb8(this, (byte) 2));
            showDialog(deVar);
            ezb.X((TextView) deVar.d(-2), cyb.k7, getResourceProvider());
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
        getNotificationCenter().b(this, rv7.k5);
        getNotificationCenter().b(this, rv7.J3);
        getNotificationCenter().b(this, rv7.I3);
        setBulletinDelegate(new zz((byte) 10));
        py6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences o = ds1.o(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = o.getString("replyicons", null);
        long j = o.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    bg4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new nv6(mediaDataController, o, (byte) 2));
                    if (lj7.s1(this.currentAccount).H3 == null) {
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
            TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis2 = new TL_account.getDefaultBackgroundEmojis();
            if (tL_emojiList2 != null) {
                getdefaultbackgroundemojis2.hash = tL_emojiList2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new nv6(mediaDataController, o, (byte) 2));
        } else {
            boolean z = o21.a;
        }
        if (lj7.s1(this.currentAccount).H3 == null) {
            boolean z2 = o21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.k5);
        getNotificationCenter().n(this, rv7.J3);
        getNotificationCenter().n(this, rv7.I3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            K0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(yxb yxbVar) {
        this.s = yxbVar;
    }
}
