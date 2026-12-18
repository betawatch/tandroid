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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vz7 extends msc {
    public String H;
    public g3b I;
    public boolean J;
    public boolean K;
    public final k08 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public vf7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public vz7(k08 k08Var) {
        this.e = k08Var;
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        g3b a = this.simpleActionBar.C().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new i30(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        q0();
        this.a.l(new xu7(this, (byte) 1));
        return this.fragmentView;
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.H)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                k25 k25Var = new k25((Object) this, (byte) 23);
                int i2 = uz7.b;
                zqc M = zqc.M(uz7.class);
                M.y = longValue;
                M.H = k25Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                zqc e = zqc.e(-1, on6.M0(2131747777, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(zqc.q(-2, 6));
            }
        } else if (!this.K && this.w) {
            zqc e2 = zqc.e(-1, on6.M0(2131747894, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(zqc.E(on6.M0(2131747893, null)));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131747895, null);
    }

    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        long j = zqcVar.y;
        if (j != 0) {
            n0(j);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void k0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.H) ? null : this.H)) {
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
                long j = peer == null ? 0L : -gl3.n(peer);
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
                    ArrayList arrayList3 = h08.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.k3.O(true);
            }
            q0();
        }
    }

    public final void l0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = h08.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.K = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                k08 k08Var = this.e;
                if (k08Var != null) {
                    o08 o08Var = k08Var.b;
                    o08Var.f = true;
                    o08Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                }
                q0();
                d51.b0(this).g0(tL_error, false);
                return;
            }
        }
        d51.e0(tL_error);
    }

    public final void m0(boolean z) {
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
        String str = TextUtils.isEmpty(this.H) ? null : this.H;
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        tL_feed_getHiddenChannels.offset = str3;
        tL_feed_getHiddenChannels.limit = 50;
        this.x = getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new el1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    public final void n0(long j) {
        Bundle i = ny6.i(j, "chat_id");
        if (getMessagesController().C(i, this, null, null)) {
            presentFragment(new zw1(i));
        }
    }

    public final void o0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        vf7 vf7Var = this.y;
        if (vf7Var != null) {
            cm.r(vf7Var);
        }
        vf7 vf7Var2 = new vf7(this, (byte) 19);
        this.y = vf7Var2;
        cm.g3(vf7Var2, str == null ? 0L : 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(h08.e(this.currentAccount).g);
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
        m0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        vf7 vf7Var = this.y;
        if (vf7Var != null) {
            cm.r(vf7Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(long j) {
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.K = true;
            }
            h08.m(this.currentAccount, j, new tz7(this, j, indexOf, (byte) 0), false);
            k08 k08Var = this.e;
            if (k08Var != null) {
                int i = this.h;
                o08 o08Var = k08Var.b;
                o08Var.f = true;
                o08Var.L = i;
            }
            this.a.k3.O(true);
            q0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder V2 = M0 == null ? null : cm.V2(on6.a0(null, null, 2131747881, M0.title));
            if (this.h != 0) {
                if (V2 != null) {
                    d51.b0(this).Q(R.raw.news_thumb_up, 36, V2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                cm.g3(new ln7((Object) this, (Object) eVar, (Object) V2, (byte) 14), 300L);
            }
        }
    }

    public final void q0() {
        g3b g3bVar = this.I;
        if (g3bVar == null || this.J) {
            return;
        }
        g3bVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
