// default package

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wq7 extends mgf {
    public String H;
    public woa I;
    public boolean J;
    public boolean K;
    public final lr7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public pt6 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public wq7(lr7 lr7Var) {
        this.e = lr7Var;
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        woa a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new n30(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        q0();
        this.a.l(new q87(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.H)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                tw4 tw4Var = new tw4((Object) this, (byte) 23);
                int i2 = vq7.b;
                aff M = aff.M(vq7.class);
                M.y = longValue;
                M.H = tw4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                aff e = aff.e(-1, rf6.M0(2131747703, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(aff.q(-2, 6));
            }
        } else if (!this.K && this.w) {
            aff e2 = aff.e(-1, rf6.M0(2131747820, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(aff.E(rf6.M0(2131747819, null)));
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131747821, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        long j = affVar.y;
        if (j != 0) {
            n0(j);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.H) ? null : this.H)) {
            if (!(tLObject instanceof yid)) {
                this.s = true;
                return;
            }
            yid yidVar = (yid) tLObject;
            getMessagesController().o4(yidVar.users, false);
            getMessagesController().h4(yidVar.chats, false);
            ArrayList arrayList = this.f;
            if (z) {
                arrayList.clear();
            }
            ArrayList<xid> arrayList2 = yidVar.items;
            int size = arrayList2.size();
            while (i < size) {
                xid xidVar = arrayList2.get(i);
                i++;
                bnc bncVar = xidVar.peer;
                long j = bncVar == null ? 0L : -nth.n(bncVar);
                if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            String str2 = yidVar.next_offset;
            this.n = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.s = isEmpty;
            this.w = true;
            if (str == null) {
                this.h = yidVar.count;
                if (z && isEmpty) {
                    ArrayList arrayList3 = ir7.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
            q0();
        }
    }

    public final void l0(int i, long j, jxb jxbVar) {
        if (jxbVar == null) {
            return;
        }
        ArrayList arrayList = ir7.e(this.currentAccount).g;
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
                lr7 lr7Var = this.e;
                if (lr7Var != null) {
                    pr7 pr7Var = lr7Var.b;
                    pr7Var.f = true;
                    pr7Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                q0();
                j41.b0(this).f0(jxbVar, false);
                return;
            }
        }
        j41.c0(jxbVar);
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
        c6e c6eVar = new c6e();
        c6eVar.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        c6eVar.offset = str3;
        c6eVar.limit = 50;
        this.x = getConnectionsManager().sendRequest(c6eVar, new vj1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    public final void n0(long j) {
        Bundle i = dd8.i(j, "chat_id");
        if (getMessagesController().C(i, this, null, null)) {
            presentFragment(new wu1(i));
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
        pt6 pt6Var = this.y;
        if (pt6Var != null) {
            pm.r(pt6Var);
        }
        pt6 pt6Var2 = new pt6(this, (byte) 26);
        this.y = pt6Var2;
        pm.i3(pt6Var2, str == null ? 0L : 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        iqb S;
        ArrayList arrayList = new ArrayList(ir7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (S = getMessagesStorage().S(l.longValue())) != null) {
                getMessagesController().f4(true, S);
            }
        }
        m0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        pt6 pt6Var = this.y;
        if (pt6Var != null) {
            pm.r(pt6Var);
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
            ir7.m(this.currentAccount, j, new uq7(this, j, indexOf, (byte) 0), false);
            lr7 lr7Var = this.e;
            if (lr7Var != null) {
                int i = this.h;
                pr7 pr7Var = lr7Var.b;
                pr7Var.f = true;
                pr7Var.L = i;
            }
            this.a.j3.O(true);
            q0();
            iqb O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder X2 = O0 == null ? null : pm.X2(rf6.a0(null, null, 2131747807, O0.title));
            if (this.h != 0) {
                if (X2 != null) {
                    j41.b0(this).Q(R.raw.news_thumb_up, 36, X2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                pm.i3(new xc7(this, eVar, X2, (byte) 19), 300L);
            }
        }
    }

    public final void q0() {
        woa woaVar = this.I;
        if (woaVar == null || this.J) {
            return;
        }
        woaVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
