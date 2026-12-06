// default package

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yr7 extends jhc {
    public String E;
    public hta F;
    public boolean G;
    public boolean H;
    public final ns7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public ub7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public yr7(ns7 ns7Var) {
        this.e = ns7Var;
    }

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.E)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                ox4 ox4Var = new ox4((Object) this, (byte) 23);
                int i2 = xr7.b;
                yfc L = yfc.L(xr7.class);
                L.y = longValue;
                L.H = ox4Var;
                arrayList.add(L);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                yfc e = yfc.e(-1, fg6.M0(2131747846, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(yfc.q(-2, 6));
            }
        } else if (!this.H && this.w) {
            yfc e2 = yfc.e(-1, fg6.M0(2131747963, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(yfc.D(fg6.M0(2131747962, null)));
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131747964, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        long j = yfcVar.y;
        if (j != 0) {
            g0(j);
        }
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        hta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new u20(this, (byte) 17);
        this.F = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        j0();
        this.a.j(new wr7(this, (byte) 0));
        return this.fragmentView;
    }

    public final void d0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.E) ? null : this.E)) {
            if (!(tLObject instanceof TL_feed.HiddenChannels)) {
                this.s = true;
                return;
            }
            TL_feed.HiddenChannels hiddenChannels = (TL_feed.HiddenChannels) tLObject;
            getMessagesController().k4(hiddenChannels.users, false);
            getMessagesController().d4(hiddenChannels.chats, false);
            ArrayList arrayList = this.f;
            if (z) {
                arrayList.clear();
            }
            ArrayList<TL_feed.HiddenChannel> arrayList2 = hiddenChannels.items;
            int size = arrayList2.size();
            while (i < size) {
                TL_feed.HiddenChannel hiddenChannel = arrayList2.get(i);
                i++;
                TLRPC.Peer peer = hiddenChannel.peer;
                long j = peer == null ? 0L : -ai3.n(peer);
                if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            String str2 = hiddenChannels.next_offset;
            this.n = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.s = isEmpty;
            this.w = true;
            if (str == null) {
                this.h = hiddenChannels.count;
                if (z && isEmpty) {
                    ArrayList arrayList3 = ks7.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            ya yaVar = this.a;
            if (yaVar != null) {
                yaVar.h3.O(true);
            }
            j0();
        }
    }

    public final void e0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = ks7.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.H = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                ns7 ns7Var = this.e;
                if (ns7Var != null) {
                    ss7 ss7Var = ns7Var.b;
                    ss7Var.f = true;
                    ss7Var.I = i2;
                }
                ya yaVar = this.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
                j0();
                h41.b0(this).g0(tL_error, false);
                return;
            }
        }
        h41.e0(tL_error);
    }

    public final void f0(boolean z) {
        if (z) {
            if (this.x != 0) {
                getConnectionsManager().cancelRequest(this.x, true);
            }
            this.x = 0;
            this.r = false;
            this.n = "";
            this.s = false;
        }
        if (this.r || this.s) {
            return;
        }
        this.r = true;
        String str = TextUtils.isEmpty(this.E) ? null : this.E;
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        tL_feed_getHiddenChannels.offset = str3;
        tL_feed_getHiddenChannels.limit = 50;
        this.x = getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new ck1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    public final void g0(long j) {
        Bundle k = ez6.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new gw1(k));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.E)) {
            return;
        }
        this.E = str;
        ub7 ub7Var = this.y;
        if (ub7Var != null) {
            ul.r(ub7Var);
        }
        ub7 ub7Var2 = new ub7(this, (byte) 14);
        this.y = ub7Var2;
        ul.f3(ub7Var2, str == null ? 0L : 300L);
    }

    public final void i0(long j) {
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.H = true;
            }
            ks7.m(this.currentAccount, j, new vr7(this, j, indexOf, (byte) 0), false);
            ns7 ns7Var = this.e;
            if (ns7Var != null) {
                int i = this.h;
                ss7 ss7Var = ns7Var.b;
                ss7Var.f = true;
                ss7Var.I = i;
            }
            this.a.h3.O(true);
            j0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder U2 = M0 == null ? null : ul.U2(fg6.a0(null, null, 2131747950, M0.title));
            if (this.h != 0) {
                if (U2 != null) {
                    h41.b0(this).Q(R.raw.news_thumb_up, 36, U2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                ul.f3(new ci7((Object) this, (Object) eVar, (Object) U2, (byte) 12), 300L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        hta htaVar = this.F;
        if (htaVar == null || this.G) {
            return;
        }
        htaVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(ks7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().M0(l) == null && (Q = getMessagesStorage().Q(l.longValue())) != null) {
                getMessagesController().b4(Q, true);
            }
        }
        f0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ub7 ub7Var = this.y;
        if (ub7Var != null) {
            ul.r(ub7Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
