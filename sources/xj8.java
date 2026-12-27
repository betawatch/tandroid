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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xj8 extends e implements m28 {
    public final ab5 H;
    public final go0 I;
    public final ab5 J;
    public final go0 K;
    public e L;
    public yt1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public fm4 Q;
    public j4b R;
    public FrameLayout S;
    public FrameLayout T;
    public y71 U;
    public qj8 V;
    public boolean W;
    public qi9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final kfb b;
    public dk1 b0;
    public final kfb c;
    public float c0;
    public ye6 d;
    public ValueAnimator d0;
    public zi8 e;
    public boolean e0;
    public final int f;
    public r26 f0;
    public final cp9 g0;
    public qj8 h;
    public final cp9 h0;
    public qj8 n;
    public boolean r;
    public bqd s;
    public final SparseIntArray w;
    public final hg7 x;
    public final hg7 y;

    public xj8() {
        super(null);
        this.f = an.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = fqd.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = r26.e;
        cp9 cp9Var = new cp9(0, false);
        this.g0 = cp9Var;
        cp9 cp9Var2 = new cp9(0, false);
        this.h0 = cp9Var2;
        ab5 ab5Var = new ab5();
        this.H = ab5Var;
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.I = go0Var;
        ab5 ab5Var2 = new ab5();
        this.J = ab5Var2;
        go0 go0Var2 = new go0(ab5Var2, ab5Var2, ab5Var2);
        this.K = go0Var2;
        go0Var.g = cp9Var;
        go0Var.f = cp9Var2;
        go0Var2.g = cp9Var;
        go0Var2.f = cp9Var2;
        this.a = false;
        tfb.v(this.currentAccount, false).U();
        kfb kfbVar = new kfb(this.currentAccount, 0L, false);
        this.b = kfbVar;
        kfbVar.g(8, false);
        kfbVar.a();
        kfb kfbVar2 = new kfb(this.currentAccount, 0L, false);
        this.c = kfbVar2;
        kfbVar2.g(8, false);
        kfbVar2.f = true;
        kfbVar2.a();
        this.resourceProvider = new ze(this, (byte) 3);
        this.x = new hg7(0, false, false, this.resourceProvider);
        this.y = new hg7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return fqd.a(0.5f, (an.B(i) > 0.2f ? 1 : (an.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
            if (this.h.h == nee.f(f) && this.h.n == nee.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.Y = true;
            rtc rtcVar = new rtc();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = rtcVar.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                rtcVar.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                rtcVar.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                rtcVar.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                rtcVar.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                qj8 qj8Var = this.h;
                int i2 = qj8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = qj8Var.n;
                if (j2 != 0) {
                    rtcVar.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            arrayList.add(rtcVar);
            if (this.n.h == nee.n(f) && this.n.n == nee.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            rtc rtcVar2 = new rtc();
            rtcVar2.for_profile = true;
            f.flags2 |= 512;
            qj8 qj8Var2 = this.n;
            if (qj8Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = rtcVar2.color;
                if (peerColor4 == null) {
                    rtcVar2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    rtcVar2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                qj8 qj8Var3 = this.n;
                int i5 = qj8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                qj8Var2 = qj8Var3;
            }
            if (qj8Var2.n != 0) {
                int i6 = rtcVar2.flags;
                rtcVar2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = rtcVar2.color;
                if (peerColor6 == null) {
                    rtcVar2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    rtcVar2.color = peerColor6;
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
            arrayList.add(rtcVar2);
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || cm3.A(f.emoji_status))) {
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
                getMessagesController().B5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new n18(this, arrayList2, (byte) 29));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                wp7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((rtc) obj, new ak7(messagesController, (byte) 27));
            }
            getMessagesController().p4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        q28 notificationCenter = getNotificationCenter();
        int i9 = wp7.A5;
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
            showDialog(new w09((e) this, 23, true));
            return;
        }
        qj8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        qj8 qj8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == qj8Var) {
                qj8Var = this.n;
            }
            if (qj8Var.M != null) {
                qj8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == qj8Var) {
            qj8Var = this.n;
        }
        qj8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        ui8 ui8Var = new ui8(this, b);
        long e = aee.h(this.currentAccount).e();
        il ilVar = tL_starGiftUnique2.resale_ton_only ? il.b : il.a;
        tfb.u(this.currentAccount, ilVar).E(tL_starGiftUnique2, e, null, true, new wi8(this, ilVar, tL_starGiftUnique2, e, ui8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(fqd.X5));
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
        int f = ((double) an.B(getThemedColor(fqd.X5))) > 0.72d ? fr2.f(0.085f, getThemedColor(fqd.U6), this.e.getColor()) : getThemedColor(fqd.U6);
        this.d.setBackgroundColor(f);
        ab5 ab5Var = this.J;
        if (ab5Var.b != f) {
            ab5Var.a(f);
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

    public final qj8 N0() {
        yt1 yt1Var = this.M;
        return (yt1Var == null || yt1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(il ilVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ui8 ui8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        kcb kcbVar = new kcb(ilVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        mcb mcbVar = new mcb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, kcbVar, this.currentAccount, j, cz6.l(tL_starGiftUnique.num, ',', sb), false, new xi8(this, zArr, tL_starGiftUnique, j, ui8Var, (byte) 0));
        mcbVar.h.setOnDismissListener(new bh(zArr, ui8Var, (byte) 13));
        mcbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ui8 ui8Var, kcb kcbVar, e31 e31Var) {
        zArr[0] = true;
        e31Var.d();
        tfb.u(this.currentAccount, kcbVar.a).f(kcbVar.b, tL_starGiftUnique, j, null, true, new pm7(e31Var, ui8Var, (byte) 9));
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
        rj8 rj8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                qj8 qj8Var = this.h;
                if (qj8Var.h >= 0) {
                    w51.b0(this.L).M(rj8.a(this.currentAccount, this.h.h), oo6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                } else {
                    if (qj8Var.s == null) {
                        return;
                    }
                    w51 b0 = w51.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = rj8.j;
                    if (!fqd.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        rj8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        rj8Var = new rj8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(rj8Var, oo6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                qj8 qj8Var2 = this.n;
                if (qj8Var2.h < 0) {
                    long j = qj8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        w51 b02 = w51.b0(eVar);
                        TLRPC.Document e = pn.e(this.currentAccount, this.n.n);
                        String M0 = oo6.M0(z2 ? 2131752254 : 2131743187, null);
                        b02.getClass();
                        w41 w41Var = new w41(b02.X(), b02.c);
                        boolean N4 = hh7.N4(e);
                        ti9 ti9Var = w41Var.a;
                        if (N4) {
                            hrd.s(ti9Var, fqd.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        w41Var.i(e, new String[0]);
                        ti9Var.i();
                        w41Var.b.setText(M0);
                        w41Var.b.setTextSize(1, 14.0f);
                        w41Var.b.setSingleLine(false);
                        w41Var.b.setMaxLines(3);
                        b02.b(w41Var, 2750).j();
                    } else {
                        rw2.v(null, z2 ? 2131752252 : 2131743185, w51.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    w51.b0(this.L).M(rj8.c(this.currentAccount, this.n.h), oo6.M0(z2 ? 2131752255 : 2131743188, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        j4b j4bVar = this.R;
        if (j4bVar != null) {
            j4bVar.setTextColor(getThemedColor(fqd.u8));
        }
        this.h.g();
        this.n.g();
        zi8 zi8Var = this.e;
        if (zi8Var != null) {
            zi8Var.a = fqd.u0(fqd.U6, zi8Var.b);
            zi8Var.a();
            zi8Var.invalidate();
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
                yt1 yt1Var = this.M;
                float a = lzg.a(((yt1Var == null ? 0.0f : yt1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                fm4 fm4Var = this.Q;
                int f = fr2.f(a, tabsViewBackgroundColor, getThemedColor(fqd.X5));
                int f2 = fr2.f(a, -1, getThemedColor(fqd.U6));
                int f3 = fr2.f(a, -1, getThemedColor(fqd.t6));
                int f4 = fr2.f(a, tabsViewBackgroundColor, getThemedColor(fqd.A6));
                fm4Var.a.setColor(f);
                fm4Var.b.setColor(f2);
                fm4Var.d = f3;
                fm4Var.e = f4;
                fm4Var.invalidate();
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
        ye6 ye6Var = new ye6((byte) 6, context, this);
        this.d = ye6Var;
        this.fragmentView = ye6Var;
        this.h = new qj8(this, context, 1);
        this.n = new qj8(this, context, 0);
        zi8 zi8Var = new zi8(this, context, this.resourceProvider);
        this.e = zi8Var;
        zi8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, hyg.e(-1, -2, 55));
        yt1 yt1Var = new yt1((byte) 5, context, this);
        this.M = yt1Var;
        yt1Var.setAdapter(new wq2(this, (byte) 4));
        ye6Var.addView(this.M, hyg.e(-1, -1, q28.D1));
        y71 y71Var = new y71(getResourceProvider(), context, true);
        this.U = y71Var;
        y71Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: vi8
            public final /* synthetic */ xj8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                xj8 xj8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        xj8Var.J0();
                        break;
                    case 1:
                        if (xj8Var.onBackPressed(true)) {
                            xj8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        xj8 xj8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) xj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xj8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        xj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        dk1 dk1Var = new dk1(xj8Var2, xj8Var2.getParentActivity(), canvas, (xj8Var2.O.getMeasuredWidth() / 2.0f) + f, (xj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xj8Var2.b0 = dk1Var;
                        dk1Var.setOnTouchListener(new p72((byte) 13));
                        xj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ek1(xj8Var2, b5));
                        xj8Var2.d0.addListener(new v48(xj8Var2, (byte) 7));
                        xj8Var2.d0.setDuration(400L);
                        xj8Var2.d0.setInterpolator(sz3.e);
                        xj8Var2.d0.start();
                        frameLayout2.addView(xj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new e28(xj8Var2, (byte) 21));
                        break;
                }
            }
        });
        this.S.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.S.addView(this.U, hyg.c(-1.0f, -1));
        View view = this.S;
        eo0 c = this.I.c(view, null, false);
        c.q(d0g.j(this.resourceProvider));
        c.s(an.M(28.0f));
        c.r(an.M(5.0f));
        view.setBackground(c);
        y4h.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, hyg.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        no0 no0Var = new no0(this.K.c(this.T, null, false));
        no0Var.b(an.M(40.0f), true);
        no0Var.K = q28.w3;
        this.T.setBackground(no0Var);
        qj8 N0 = N0();
        y71 y71Var2 = this.U;
        if (y71Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            si4 si4Var = N0.e;
            y71Var2.i((CharSequence) si4Var.b, false, true);
            this.U.g((SpannableStringBuilder) si4Var.c, false);
        }
        ye6Var.addView(this.T, hyg.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        ye6Var.addView(frameLayout3, hyg.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            j4b j4bVar = new j4b(context);
            this.R = j4bVar;
            j4bVar.l(oo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            hrd.W(this.R, fqd.u8, getResourceProvider());
            this.R.setTypeface(an.o());
            this.P.addView(this.R, hyg.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            fm4 fm4Var = new fm4(context);
            this.Q = fm4Var;
            fm4Var.setTabs(oo6.M0(z ? 2131752361 : 2131743195, null), oo6.M0(z ? 2131752362 : 2131743196, null));
            this.Q.r = new ui8(this, b2);
            S0();
            this.P.addView(this.Q, hyg.e(-1, 40, 17));
        }
        zi8 zi8Var2 = this.e;
        if (zi8Var2 != null) {
            zi8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                an.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = fqd.o8;
        hrd.R(imageView2, fqd.d0(getThemedColor(i), 1, -1), null, hrd.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: vi8
            public final /* synthetic */ xj8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                xj8 xj8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        xj8Var.J0();
                        break;
                    case 1:
                        if (xj8Var.onBackPressed(true)) {
                            xj8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        xj8 xj8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) xj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xj8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        xj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        dk1 dk1Var = new dk1(xj8Var2, xj8Var2.getParentActivity(), canvas, (xj8Var2.O.getMeasuredWidth() / 2.0f) + f, (xj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xj8Var2.b0 = dk1Var;
                        dk1Var.setOnTouchListener(new p72((byte) 13));
                        xj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ek1(xj8Var2, b5));
                        xj8Var2.d0.addListener(new v48(xj8Var2, (byte) 7));
                        xj8Var2.d0.setDuration(400L);
                        xj8Var2.d0.setInterpolator(sz3.e);
                        xj8Var2.d0.start();
                        frameLayout22.addView(xj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new e28(xj8Var2, (byte) 21));
                        break;
                }
            }
        });
        y4h.a(this.N);
        this.P.addView(this.N, hyg.e(54, 54, 19));
        qi9 qi9Var = new qi9(R.raw.sun_outline, an.M(28.0f), an.M(28.0f), true, null);
        this.X = qi9Var;
        qi9Var.h = true;
        if (this.W) {
            qi9Var.I(35);
            this.X.L(36);
        } else {
            qi9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = fqd.v0(null, fqd.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        hrd.R(this.O, fqd.d0(getThemedColor(i), 1, -1), null, hrd.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: vi8
            public final /* synthetic */ xj8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                xj8 xj8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        xj8Var.J0();
                        break;
                    case 1:
                        if (xj8Var.onBackPressed(true)) {
                            xj8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        xj8 xj8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) xj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xj8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        xj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        dk1 dk1Var = new dk1(xj8Var2, xj8Var2.getParentActivity(), canvas, (xj8Var2.O.getMeasuredWidth() / 2.0f) + f, (xj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        xj8Var2.b0 = dk1Var;
                        dk1Var.setOnTouchListener(new p72((byte) 13));
                        xj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ek1(xj8Var2, b5));
                        xj8Var2.d0.addListener(new v48(xj8Var2, (byte) 7));
                        xj8Var2.d0.setDuration(400L);
                        xj8Var2.d0.setInterpolator(sz3.e);
                        xj8Var2.d0.start();
                        frameLayout22.addView(xj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        an.h3(new e28(xj8Var2, (byte) 21));
                        break;
                }
            }
        });
        this.P.addView(this.O, hyg.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        zi8 zi8Var3 = this.e;
        zi8Var3.getClass();
        zi8Var3.a = fqd.u0(fqd.U6, zi8Var3.b);
        zi8Var3.a();
        zi8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        yi8 yi8Var = new yi8(this, b2);
        WeakHashMap weakHashMap = dme.a;
        vle.i(view2, yi8Var);
        return this.d;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == q28.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == q28.M3) {
                this.h.d();
                this.n.d();
            } else if (i == q28.L3) {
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
    public final yz3 getEdgeToEdgeSupportMode() {
        return yz3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 12), fqd.X5, fqd.A6, fqd.t6, fqd.c6, fqd.U6, fqd.v6, fqd.j7, fqd.Z5, fqd.a6, fqd.I6, fqd.J6, fqd.K6, fqd.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        zi8 zi8Var = this.e;
        return zi8Var == null ? super.isLightStatusBar() : fr2.h(zi8Var.getColor()) > 0.699999988079071d;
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
            String M0 = oo6.M0(z2 ? 2131752359 : 2131743194, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(z2 ? 2131752358 : 2131743193, null);
            alertDialog$Builder.g(oo6.M0(2131751292, null), new yi8(this, (byte) 1));
            alertDialog$Builder.j(oo6.M0(2131754169, null), new yi8(this, (byte) 2));
            showDialog(dfVar);
            hrd.X((TextView) dfVar.d(-2), fqd.k7, getResourceProvider());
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
        getNotificationCenter().b(this, q28.o5);
        getNotificationCenter().b(this, q28.M3);
        getNotificationCenter().b(this, q28.L3);
        setBulletinDelegate(new d10((byte) 9));
        c57 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = wr1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    lk4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    arc arcVar = new arc();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(arcVar, new a27(mediaDataController, l, (byte) 2));
                    if (wp7.w1(this.currentAccount).K3 == null) {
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
            arc arcVar2 = new arc();
            if (tL_emojiList2 != null) {
                arcVar2.hash = tL_emojiList2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(arcVar2, new a27(mediaDataController, l, (byte) 2));
        } else {
            boolean z = z31.a;
        }
        if (wp7.w1(this.currentAccount).K3 == null) {
            boolean z2 = z31.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.o5);
        getNotificationCenter().n(this, q28.M3);
        getNotificationCenter().n(this, q28.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(bqd bqdVar) {
        this.s = bqdVar;
    }
}
