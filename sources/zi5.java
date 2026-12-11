// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zi5 extends e implements nu7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public xta M;
    public boolean N;
    public final boolean O;
    public wi5 P;
    public FrameLayout a;
    public gbb b;
    public ao4 c;
    public ye9 d;
    public xi5 e;
    public yi5 f;
    public pa6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public zi5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.O = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.Ji));
        hashSet.add(Integer.valueOf(jwb.Ki));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(this.O ? 2131749173 : 2131749127, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 27));
        xta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        this.M = a;
        a.N();
        a.E0 = new y20(this, (byte) 12);
        this.M.setSearchFieldHint(jh6.M0(2131745492, null));
        this.e = new xi5(this, context);
        this.f = new yi5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.d = ye9Var;
        ye9Var.y1();
        this.d.setSectionsDrawBackground(true);
        he3 he3Var = new he3();
        he3Var.n(200L);
        he3Var.m = true;
        this.d.setItemAnimator(he3Var);
        pa6 pa6Var = new pa6();
        this.h = pa6Var;
        pa6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        hxb.h(jwb.d6, null, frameLayout2);
        ao4 ao4Var = new ao4(context, getResourceProvider());
        this.c = ao4Var;
        ao4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(am.q.y / am.O(58.0f)));
        this.a.addView(this.c, b1f.c(-1.0f, -1));
        gbb gbbVar = new gbb(context, this.c, 1, null);
        this.b = gbbVar;
        op9.d(gbbVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, b1f.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new lk4(this, (byte) 5));
        this.d.setOnScrollListener(new pq2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.z0) {
            if (((Integer) objArr[0]).intValue() == f0()) {
                m0(true);
                return;
            }
            return;
        }
        if (i != ru7.V) {
            if (i == ru7.D0) {
                long longValue = ((Long) objArr[0]).longValue();
                if (e0(this.w) == null || e0(this.w).id != longValue) {
                    return;
                }
                m0(true);
                return;
            }
            return;
        }
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
        if (chatFull.id == this.x) {
            if (this.w == null && e0(chatFull) != null) {
                this.r = rx6.d0(this.currentAccount).a0(e0(chatFull));
            }
            this.w = chatFull;
            m0(true);
        }
    }

    public final TLRPC.StickerSet e0(TLRPC.ChatFull chatFull) {
        if (chatFull == null) {
            return null;
        }
        return this.O ? chatFull.emojiset : chatFull.stickerset;
    }

    public final int f0() {
        return this.O ? 5 : 0;
    }

    public final /* synthetic */ void g0(int i, View view) {
        if (getParentActivity() != null) {
            if (!this.N) {
                if (i >= this.F && i < this.G) {
                    i0((TLRPC.TL_messages_stickerSet) rx6.d0(this.currentAccount).t0(f0()).get(i - this.F), ((xbb) view).a(), false);
                }
                if (i == this.K) {
                    i0(this.r, true, false);
                    return;
                }
                return;
            }
            if (i > this.f.d.size()) {
                boolean a = ((xbb) view).a();
                yi5 yi5Var = this.f;
                i0((TLRPC.TL_messages_stickerSet) yi5Var.e.get((i - yi5Var.d.size()) - 1), a, false);
            } else if (i != this.f.d.size()) {
                i0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((xbb) view).a(), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (getParentActivity() != null) {
                Toast.makeText(getParentActivity(), jh6.M0(2131751064, null) + "\n" + tL_error.text, 0).show();
                return;
            }
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
        boolean z = this.O;
        if (tL_messages_stickerSet == null) {
            TLRPC.ChatFull chatFull = this.w;
            if (z) {
                chatFull.emojiset = null;
            } else {
                chatFull.stickerset = null;
            }
        } else {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            TLRPC.ChatFull chatFull2 = this.w;
            if (z) {
                chatFull2.emojiset = stickerSet;
            } else {
                chatFull2.stickerset = stickerSet;
            }
            rx6 d0 = rx6.d0(this.currentAccount);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
            d0.N.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
        }
        n0();
        TLRPC.ChatFull chatFull3 = this.w;
        if (z) {
            TLRPC.StickerSet stickerSet2 = chatFull3.emojiset;
            int i = chatFull3.flags2;
            if (stickerSet2 != null) {
                chatFull3.flags2 = i | 1024;
            } else {
                chatFull3.flags2 = i & (-1025);
            }
        } else {
            TLRPC.StickerSet stickerSet3 = chatFull3.stickerset;
            int i2 = chatFull3.flags;
            if (stickerSet3 == null) {
                chatFull3.flags = i2 | 256;
            } else {
                chatFull3.flags = i2 & (-257);
            }
        }
        zk7.a0(this.currentAccount).Q1(this.w, false);
        ru7.f(this.currentAccount).k(ru7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
        ru7.f(this.currentAccount).k(ru7.t3, Long.valueOf(this.w.id), Boolean.valueOf(z));
        finishFragment();
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName;
        if (z2) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName2 = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName2.short_name = tL_messages_stickerSet.set.short_name;
            tL_inputStickerSetShortName = tL_inputStickerSetShortName2;
        } else {
            tL_inputStickerSetShortName = null;
        }
        adb adbVar = new adb(getParentActivity(), this, tL_inputStickerSetShortName, !z2 ? tL_messages_stickerSet : null, null, null);
        adbVar.T1 = new ui5(this, z, tL_messages_stickerSet);
        adbVar.O0();
        am.w1(getParentActivity().getCurrentFocus());
        adbVar.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                ku2.u(null, 2131749108, m41.b0(this), R.raw.done, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            ku2.u(null, 2131749108, m41.b0(this), R.raw.done, 36);
        }
        n0();
        l0(this.r, false);
        if (i != -1) {
            if (!this.N) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.U(childAt).b() == this.F + i) {
                        ((xbb) childAt).b(false, true);
                        break;
                    }
                }
            }
            this.e.g(this.F + i);
        }
        if (this.n != -1) {
            if (!this.N) {
                for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                    View childAt2 = this.d.getChildAt(i3);
                    if (this.d.U(childAt2).b() == this.F + this.n) {
                        ((xbb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.F + this.n);
        }
    }

    public final void k0(TLRPC.ChatFull chatFull) {
        this.w = chatFull;
        if (e0(chatFull) != null) {
            this.r = rx6.d0(this.currentAccount).a0(e0(this.w));
        }
    }

    public final void l0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        if (this.O) {
            int i = this.K;
            if (tL_messages_stickerSet == null) {
                boolean z2 = i > 0;
                this.r = null;
                if (z2) {
                    this.e.r(i);
                    if (z) {
                        this.e.g(this.J);
                    }
                }
                m0(false);
                wi5 wi5Var = this.P;
                wi5Var.b = false;
                wi5Var.invalidate();
                return;
            }
            boolean z3 = i == -1;
            this.r = tL_messages_stickerSet;
            m0(false);
            xi5 xi5Var = this.e;
            int i2 = this.K;
            if (z3) {
                xi5Var.i(i2);
            } else {
                xi5Var.g(i2);
            }
            if (z) {
                this.e.g(this.J);
            }
            wi5 wi5Var2 = this.P;
            wi5Var2.b = true;
            wi5Var2.invalidate();
        }
    }

    public final void m0(boolean z) {
        xi5 xi5Var;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.H = 0;
        if (this.O) {
            this.I = 0;
            int i = 2;
            this.H = 2;
            this.J = 1;
            if (this.r != null) {
                this.H = 3;
                this.K = 2;
                i = 3;
            }
            this.H = i + 1;
            this.L = i;
        }
        ArrayList t0 = rx6.d0(this.currentAccount).t0(f0());
        if (t0.isEmpty()) {
            this.E = -1;
            this.F = -1;
            this.G = -1;
        } else {
            int i2 = this.H;
            int i3 = i2 + 1;
            this.H = i3;
            this.E = i2;
            this.F = i3;
            this.G = t0.size() + i3;
            this.H = t0.size() + this.H;
        }
        int i4 = this.H;
        this.H = i4 + 1;
        this.y = i4;
        n0();
        if (!z || (xi5Var = this.e) == null) {
            return;
        }
        xi5Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0() {
        long j;
        ArrayList t0 = rx6.d0(this.currentAccount).t0(f0());
        this.n = -1;
        if (!this.s) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            if (tL_messages_stickerSet != null) {
                j = tL_messages_stickerSet.set.id;
            } else if (e0(this.w) != null) {
                j = e0(this.w).id;
            }
            if (j == 0) {
                for (int i = 0; i < t0.size(); i++) {
                    if (((TLRPC.TL_messages_stickerSet) t0.get(i)).set.id == j) {
                        this.n = i;
                        return;
                    }
                }
                return;
            }
            return;
        }
        j = 0;
        if (j == 0) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        rx6.d0(this.currentAccount).D(f0());
        ru7.f(this.currentAccount).b(this, ru7.z0);
        ru7.f(this.currentAccount).b(this, ru7.V);
        ru7.f(this.currentAccount).b(this, ru7.D0);
        m0(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLRPC.TL_channels_setStickers tL_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.z0);
        ru7.f(this.currentAccount).n(this, ru7.V);
        ru7.f(this.currentAccount).n(this, ru7.D0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (e0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != e0(this.w).id) {
                if (e0(this.w) == null && this.r == null) {
                    return;
                }
                boolean z = this.O;
                long j = this.x;
                if (z) {
                    TLRPC.TL_channels_setEmojiStickers tL_channels_setEmojiStickers = new TLRPC.TL_channels_setEmojiStickers();
                    tL_channels_setEmojiStickers.channel = li7.s1(this.currentAccount).h1(j);
                    if (this.s) {
                        tL_channels_setEmojiStickers.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                        tL_channels_setStickers = tL_channels_setEmojiStickers;
                    } else {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_channels_setEmojiStickers.stickerset = tL_inputStickerSetID;
                        TLRPC.StickerSet stickerSet = this.r.set;
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        tL_channels_setStickers = tL_channels_setEmojiStickers;
                    }
                } else {
                    TLRPC.TL_channels_setStickers tL_channels_setStickers2 = new TLRPC.TL_channels_setStickers();
                    tL_channels_setStickers2.channel = li7.s1(this.currentAccount).h1(j);
                    if (this.s) {
                        tL_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                        tL_channels_setStickers = tL_channels_setStickers2;
                    } else {
                        li7.s1(this.currentAccount).b4.edit().remove("group_hide_stickers_" + this.w.id).apply();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        tL_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                        TLRPC.StickerSet stickerSet2 = this.r.set;
                        tL_inputStickerSetID2.id = stickerSet2.id;
                        tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                        tL_channels_setStickers = tL_channels_setStickers2;
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_setStickers, new z65(this, (byte) 3));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public zi5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
