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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wa8 extends e implements ut7 {
    public final n35 E;
    public final nm0 F;
    public final n35 G;
    public final nm0 H;
    public e I;
    public os1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public bh4 N;
    public tta O;
    public FrameLayout P;
    public FrameLayout Q;
    public g61 R;
    public pa8 S;
    public boolean T;
    public d99 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ni1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final o4b b;
    public boolean b0;
    public final o4b c;
    public uu5 c0;
    public p66 d;
    public final qf9 d0;
    public y98 e;
    public final qf9 e0;
    public final int f;
    public pa8 h;
    public pa8 n;
    public boolean r;
    public nvb s;
    public final SparseIntArray w;
    public final j87 x;
    public final j87 y;

    public wa8() {
        super(null);
        this.f = ul.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = svb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = uu5.e;
        qf9 qf9Var = new qf9(0, false);
        this.d0 = qf9Var;
        qf9 qf9Var2 = new qf9(0, false);
        this.e0 = qf9Var2;
        n35 n35Var = new n35();
        this.E = n35Var;
        nm0 nm0Var = new nm0(n35Var, n35Var, n35Var);
        this.F = nm0Var;
        n35 n35Var2 = new n35();
        this.G = n35Var2;
        nm0 nm0Var2 = new nm0(n35Var2, n35Var2, n35Var2);
        this.H = nm0Var2;
        nm0Var.g = qf9Var;
        nm0Var.f = qf9Var2;
        nm0Var2.g = qf9Var;
        nm0Var2.f = qf9Var2;
        this.a = false;
        x4b.v(this.currentAccount, false).U();
        o4b o4bVar = new o4b(this.currentAccount, 0L, false);
        this.b = o4bVar;
        o4bVar.g(8, false);
        o4bVar.a();
        o4b o4bVar2 = new o4b(this.currentAccount, 0L, false);
        this.c = o4bVar2;
        o4bVar2.g(8, false);
        o4bVar2.f = true;
        o4bVar2.a();
        this.resourceProvider = new ud(this, (byte) 3);
        this.x = new j87(0, false, false, this.resourceProvider);
        this.y = new j87(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int z0(int i) {
        return svb.a(0.5f, (ul.B(i) > 0.2f ? 1 : (ul.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
    public final void A0() {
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
            if (this.h.h == ijc.f(f) && this.h.n == ijc.g(f)) {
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
                pa8 pa8Var = this.h;
                int i2 = pa8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = pa8Var.n;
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
            if (this.n.h == ijc.n(f) && this.n.n == ijc.m(f)) {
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
            pa8 pa8Var2 = this.n;
            if (pa8Var2.h < 0) {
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
                pa8 pa8Var3 = this.n;
                int i5 = pa8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                pa8Var2 = pa8Var3;
            }
            if (pa8Var2.n != 0) {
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
            if (!E0(f.emoji_status, this.n.r) && (this.n.r != null || ai3.A(f.emoji_status))) {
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
                getMessagesController().v5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new b58(this, arrayList2, (byte) 13));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                qh7 messagesController = getMessagesController();
                messagesController.z4++;
                messagesController.A4++;
                getConnectionsManager().sendRequest((TL_account.updateColor) obj, new dc7(messagesController, (byte) 26));
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            I0();
        }
        this.X = true;
        yt7 notificationCenter = getNotificationCenter();
        int i9 = qh7.w5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void B0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new tr8((e) this, 23, true));
            return;
        }
        pa8 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        pa8 pa8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (F0 == pa8Var) {
                pa8Var = this.n;
            }
            if (pa8Var.J != null) {
                pa8Var.c();
            }
            A0();
            finishFragment();
            I0();
            return;
        }
        if (F0 == pa8Var) {
            pa8Var = this.n;
        }
        pa8Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
        t98 t98Var = new t98(this, b);
        long e = uic.h(this.currentAccount).e();
        dk dkVar = tL_starGiftUnique2.resale_ton_only ? dk.b : dk.a;
        x4b.u(this.currentAccount, dkVar).E(tL_starGiftUnique2, e, null, true, new v98(this, dkVar, tL_starGiftUnique2, e, t98Var));
    }

    public final void C0() {
        this.E.a(getThemedColor(svb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((lm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((lm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int f = ((double) ul.B(getThemedColor(svb.d6))) > 0.72d ? qo2.f(0.085f, getThemedColor(svb.a7), this.e.getColor()) : getThemedColor(svb.a7);
        this.d.setBackgroundColor(f);
        n35 n35Var = this.G;
        if (n35Var.b != f) {
            n35Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((lm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final pa8 F0() {
        os1 os1Var = this.J;
        return (os1Var == null || os1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void G0(dk dkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, t98 t98Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        p1b p1bVar = new p1b(dkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        r1b r1bVar = new r1b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, p1bVar, this.currentAccount, j, ez6.m(tL_starGiftUnique.num, ',', sb), false, new w98(this, zArr, tL_starGiftUnique, j, t98Var, (byte) 0));
        r1bVar.h.setOnDismissListener(new vf(zArr, t98Var, (byte) 13));
        r1bVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, t98 t98Var, p1b p1bVar, p11 p11Var) {
        zArr[0] = true;
        p11Var.d();
        x4b.u(this.currentAccount, p1bVar.a).f(p1bVar.b, tL_starGiftUnique, j, null, true, new ff7(p11Var, t98Var, (byte) 7));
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
    public final void I0() {
        ArrayList<Integer> arrayList;
        qa8 qa8Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                pa8 pa8Var = this.h;
                if (pa8Var.h >= 0) {
                    h41.b0(this.I).M(qa8.a(this.currentAccount, this.h.h), fg6.M0(z2 ? 2131752403 : 2131743353, null)).j();
                } else {
                    if (pa8Var.s == null) {
                        return;
                    }
                    h41 b0 = h41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = qa8.j;
                    if (!svb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        qa8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        qa8Var = new qa8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(qa8Var, fg6.M0(z2 ? 2131752403 : 2131743353, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                pa8 pa8Var2 = this.n;
                if (pa8Var2.h < 0) {
                    long j = pa8Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        h41 b02 = h41.b0(eVar);
                        TLRPC.Document e = jm.e(this.currentAccount, this.n.n);
                        String M0 = fg6.M0(z2 ? 2131752288 : 2131743335, null);
                        b02.getClass();
                        g31 g31Var = new g31(b02.X(), b02.c);
                        boolean C4 = k97.C4(e);
                        g99 g99Var = g31Var.a;
                        if (C4) {
                            qwb.s(g99Var, svb.wj, null, PorterDuff.Mode.SRC_IN);
                        }
                        g31Var.i(e, new String[0]);
                        g99Var.i();
                        g31Var.b.setText(M0);
                        g31Var.b.setTextSize(1, 14.0f);
                        g31Var.b.setSingleLine(false);
                        g31Var.b.setMaxLines(3);
                        b02.b(g31Var, 2750).j();
                    } else {
                        gu2.u(null, z2 ? 2131752286 : 2131743333, h41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    h41.b0(this.I).M(qa8.c(this.currentAccount, this.n.h), fg6.M0(z2 ? 2131752289 : 2131743336, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void J0() {
        tta ttaVar = this.O;
        if (ttaVar != null) {
            ttaVar.setTextColor(getThemedColor(svb.A8));
        }
        this.h.g();
        this.n.g();
        y98 y98Var = this.e;
        if (y98Var != null) {
            y98Var.a = svb.w0(svb.a7, y98Var.b);
            y98Var.a();
            y98Var.invalidate();
        }
        K0();
        C0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void K0() {
        if (this.e != null) {
            D0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                os1 os1Var = this.J;
                float a = t1f.a(((os1Var == null ? 0.0f : os1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                bh4 bh4Var = this.N;
                int f = qo2.f(a, tabsViewBackgroundColor, getThemedColor(svb.d6));
                int f2 = qo2.f(a, -1, getThemedColor(svb.a7));
                int f3 = qo2.f(a, -1, getThemedColor(svb.z6));
                int f4 = qo2.f(a, tabsViewBackgroundColor, getThemedColor(svb.G6));
                bh4Var.a.setColor(f);
                bh4Var.b.setColor(f2);
                bh4Var.d = f3;
                bh4Var.e = f4;
                bh4Var.invalidate();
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
        p66 p66Var = new p66((byte) 6, context, this);
        this.d = p66Var;
        this.fragmentView = p66Var;
        this.h = new pa8(this, context, 1);
        this.n = new pa8(this, context, 0);
        y98 y98Var = new y98(this, context, this.resourceProvider);
        this.e = y98Var;
        y98Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, n0f.e(-1, -2, 55));
        os1 os1Var = new os1((byte) 5, context, this);
        this.J = os1Var;
        os1Var.setAdapter(new ho2(this, (byte) 4));
        p66Var.addView(this.J, n0f.e(-1, -1, yt7.D1));
        g61 g61Var = new g61(getResourceProvider(), context, true);
        this.R = g61Var;
        g61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: u98
            public final /* synthetic */ wa8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                wa8 wa8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        wa8Var.B0();
                        break;
                    case 1:
                        if (wa8Var.onBackPressed(true)) {
                            wa8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        wa8 wa8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) wa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        wa8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        wa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        wa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ni1 ni1Var = new ni1(wa8Var2, wa8Var2.getParentActivity(), canvas, (wa8Var2.L.getMeasuredWidth() / 2.0f) + f, (wa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        wa8Var2.Y = ni1Var;
                        ni1Var.setOnTouchListener(new i12((byte) 17));
                        wa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        wa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(wa8Var2, b5));
                        wa8Var2.a0.addListener(new m58(wa8Var2, (byte) 2));
                        wa8Var2.a0.setDuration(400L);
                        wa8Var2.a0.setInterpolator(lv3.e);
                        wa8Var2.a0.start();
                        frameLayout2.addView(wa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new k58(wa8Var2, (byte) 9));
                        break;
                }
            }
        });
        this.P.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.P.addView(this.R, n0f.c(-1.0f, -1));
        View view = this.P;
        lm0 c = this.F.c(view, null, false);
        c.q(c2e.j(this.resourceProvider));
        c.s(ul.M(28.0f));
        c.r(ul.M(5.0f));
        view.setBackground(c);
        b7f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, n0f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        um0 um0Var = new um0(this.H.c(this.Q, null, false));
        um0Var.b(ul.M(40.0f), true);
        um0Var.H = yt7.w3;
        this.Q.setBackground(um0Var);
        pa8 F0 = F0();
        g61 g61Var2 = this.R;
        if (g61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            xp4 xp4Var = F0.e;
            g61Var2.i((CharSequence) xp4Var.b, false, true);
            this.R.g((SpannableStringBuilder) xp4Var.c, false);
        }
        p66Var.addView(this.Q, n0f.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        p66Var.addView(frameLayout3, n0f.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            tta ttaVar = new tta(context);
            this.O = ttaVar;
            ttaVar.l(fg6.M0(2131752394, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            qwb.W(this.O, svb.A8, getResourceProvider());
            this.O.setTypeface(ul.o());
            this.M.addView(this.O, n0f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            bh4 bh4Var = new bh4(context);
            this.N = bh4Var;
            bh4Var.setTabs(fg6.M0(z ? 2131752395 : 2131743343, null), fg6.M0(z ? 2131752396 : 2131743344, null));
            this.N.r = new t98(this, b2);
            K0();
            this.M.addView(this.N, n0f.e(-1, 40, 17));
        }
        y98 y98Var2 = this.e;
        if (y98Var2 != null) {
            y98Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                ul.m3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = svb.u8;
        qwb.R(imageView2, svb.f0(getThemedColor(i), 1, -1), null, qwb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: u98
            public final /* synthetic */ wa8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                wa8 wa8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        wa8Var.B0();
                        break;
                    case 1:
                        if (wa8Var.onBackPressed(true)) {
                            wa8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        wa8 wa8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) wa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        wa8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        wa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        wa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ni1 ni1Var = new ni1(wa8Var2, wa8Var2.getParentActivity(), canvas, (wa8Var2.L.getMeasuredWidth() / 2.0f) + f, (wa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        wa8Var2.Y = ni1Var;
                        ni1Var.setOnTouchListener(new i12((byte) 17));
                        wa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        wa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(wa8Var2, b5));
                        wa8Var2.a0.addListener(new m58(wa8Var2, (byte) 2));
                        wa8Var2.a0.setDuration(400L);
                        wa8Var2.a0.setInterpolator(lv3.e);
                        wa8Var2.a0.start();
                        frameLayout22.addView(wa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new k58(wa8Var2, (byte) 9));
                        break;
                }
            }
        });
        b7f.a(this.K);
        this.M.addView(this.K, n0f.e(54, 54, 19));
        d99 d99Var = new d99(R.raw.sun_outline, ul.M(28.0f), ul.M(28.0f), true, null);
        this.U = d99Var;
        d99Var.h = true;
        if (this.T) {
            d99Var.I(35);
            this.U.L(36);
        } else {
            d99Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int x0 = svb.x0(null, svb.J9, false);
        this.U.M(x0, "Sunny");
        this.U.M(x0, "Path 6");
        this.U.M(x0, "Path");
        this.U.M(x0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        qwb.R(this.L, svb.f0(getThemedColor(i), 1, -1), null, qwb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: u98
            public final /* synthetic */ wa8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                wa8 wa8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        wa8Var.B0();
                        break;
                    case 1:
                        if (wa8Var.onBackPressed(true)) {
                            wa8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        wa8 wa8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) wa8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        wa8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        wa8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        wa8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ul.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ni1 ni1Var = new ni1(wa8Var2, wa8Var2.getParentActivity(), canvas, (wa8Var2.L.getMeasuredWidth() / 2.0f) + f, (wa8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        wa8Var2.Y = ni1Var;
                        ni1Var.setOnTouchListener(new i12((byte) 17));
                        wa8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        wa8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new oi1(wa8Var2, b5));
                        wa8Var2.a0.addListener(new m58(wa8Var2, (byte) 2));
                        wa8Var2.a0.setDuration(400L);
                        wa8Var2.a0.setInterpolator(lv3.e);
                        wa8Var2.a0.start();
                        frameLayout22.addView(wa8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ul.e3(new k58(wa8Var2, (byte) 9));
                        break;
                }
            }
        });
        this.M.addView(this.L, n0f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        y98 y98Var3 = this.e;
        y98Var3.getClass();
        y98Var3.a = svb.w0(svb.a7, y98Var3.b);
        y98Var3.a();
        y98Var3.invalidate();
        C0();
        D0();
        View view2 = this.fragmentView;
        x98 x98Var = new x98(this, b2);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(view2, x98Var);
        return this.d;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yt7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == yt7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == yt7.I3) {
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
    public final rv3 getEdgeToEdgeSupportMode() {
        return rv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 12), svb.d6, svb.G6, svb.z6, svb.i6, svb.a7, svb.B6, svb.p7, svb.f6, svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        y98 y98Var = this.e;
        return y98Var == null ? super.isLightStatusBar() : qo2.h(y98Var.getColor()) > 0.699999988079071d;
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
            String M0 = fg6.M0(z2 ? 2131752393 : 2131743342, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(z2 ? 2131752392 : 2131743341, null);
            alertDialog$Builder.g(fg6.M0(2131751327, null), new x98(this, (byte) 1));
            alertDialog$Builder.j(fg6.M0(2131754201, null), new x98(this, (byte) 2));
            showDialog(wdVar);
            qwb.X((TextView) wdVar.f(-2), svb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, yt7.k5);
        getNotificationCenter().b(this, yt7.J3);
        getNotificationCenter().b(this, yt7.I3);
        setBulletinDelegate(new tz((byte) 10));
        yw6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences m = iq1.m(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = m.getString("replyicons", null);
        long j = m.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    if4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new wt6(mediaDataController, m, (byte) 2));
                    if (qh7.s1(this.currentAccount).H3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new wt6(mediaDataController, m, (byte) 2));
        } else {
            boolean z = j21.a;
        }
        if (qh7.s1(this.currentAccount).H3 == null) {
            boolean z2 = j21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.k5);
        getNotificationCenter().n(this, yt7.J3);
        getNotificationCenter().n(this, yt7.I3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            J0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(nvb nvbVar) {
        this.s = nvbVar;
    }
}
