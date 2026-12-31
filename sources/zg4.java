// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zg4 extends e {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public sp4 S;
    public og4 T;
    public final xx3 U;
    public pve a;
    public xc b;
    public final mf7 c;
    public final oxb d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public soa n;
    public int r;
    public long s;
    public long w;
    public yjf x;
    public yjf y;

    public zg4(mf7 mf7Var, oxb oxbVar) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.H = false;
        this.K = 0;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.U = new xx3((Object) this, (byte) 25);
        this.c = mf7Var;
        this.d = oxbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return e0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0193  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ArrayList arrayList;
        xc xcVar;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        p0(false);
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 16));
        this.n = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        f0();
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        byte b = 7;
        pve pveVar = new pve(context, null, b);
        this.a = pveVar;
        pveVar.setLayoutManager(new l86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        pve pveVar2 = this.a;
        xc xcVar2 = new xc(this, b);
        this.b = xcVar2;
        pveVar2.setAdapter(xcVar2);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        gg7 messagesController = getMessagesController();
        mf7 mf7Var = this.c;
        messagesController.D5(mf7Var);
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.f;
        oxb oxbVar = this.d;
        if (oxbVar != null) {
            for (int i = 0; i < oxbVar.peers.size(); i++) {
                long n = nth.n(oxbVar.peers.get(i));
                arrayList2.add(Long.valueOf(n));
                this.e.add(Long.valueOf(n));
                arrayList3.add(Long.valueOf(n));
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList4 = mf7Var.k;
            arrayList = mf7Var.k;
            if (i2 >= arrayList4.size()) {
                break;
            }
            qub qubVar = (qub) arrayList.get(i2);
            if (qubVar != null && !nth.B(qubVar.id) && !arrayList2.contains(Long.valueOf(qubVar.id))) {
                if (qubVar.id < 0 ? yh4.q0(getMessagesController().O0(Long.valueOf(-qubVar.id))) : false) {
                    arrayList2.add(Long.valueOf(qubVar.id));
                    arrayList3.add(Long.valueOf(qubVar.id));
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            qub qubVar2 = (qub) arrayList.get(i3);
            if (qubVar2 != null && !nth.B(qubVar2.id) && !arrayList2.contains(Long.valueOf(qubVar2.id)) && !arrayList3.contains(Long.valueOf(qubVar2.id))) {
                arrayList2.add(Long.valueOf(qubVar2.id));
            }
        }
        this.K = 1;
        if (oxbVar != null) {
            this.M = 1;
            this.L = 2;
            this.K = 4;
            this.N = 3;
        } else {
            this.M = -1;
            this.L = -1;
            this.N = -1;
            if (arrayList2.isEmpty()) {
                this.O = -1;
                this.P = -1;
                this.Q = -1;
                this.R = -1;
                xcVar = this.b;
                if (xcVar != null) {
                    xcVar.f();
                }
                return this.fragmentView;
            }
        }
        int i4 = this.K;
        int i5 = i4 + 1;
        this.O = i4;
        int i6 = i4 + 2;
        this.K = i6;
        this.P = i5;
        int size = (arrayList2.size() - 1) + i6;
        this.Q = size;
        this.K = size + 1;
        this.R = size;
        xcVar = this.b;
        if (xcVar != null) {
        }
        return this.fragmentView;
    }

    public final boolean e0(boolean z) {
        final byte b = 1;
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        final byte b2 = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131743248, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131743247, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new te(this) { // from class: ng4
                public final /* synthetic */ zg4 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i) {
                    byte b3 = b2;
                    zg4 zg4Var = this.b;
                    switch (b3) {
                        case 0:
                            zg4Var.o0();
                            break;
                        default:
                            zg4Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131747112, null), new te(this) { // from class: ng4
                public final /* synthetic */ zg4 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i) {
                    byte b3 = b;
                    zg4 zg4Var = this.b;
                    switch (b3) {
                        case 0:
                            zg4Var.o0();
                            break;
                        default:
                            zg4Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(bfVar);
        }
        return false;
    }

    public final void f0() {
        this.n.a(this.J && !this.e.isEmpty(), true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0() {
        oxb oxbVar = this.d;
        if (oxbVar == null || oxbVar.url == null || !this.J) {
            return;
        }
        ArrayList arrayList = this.e;
        boolean z = true;
        boolean z2 = arrayList.size() != oxbVar.peers.size();
        if (!z2) {
            for (int i = 0; i < oxbVar.peers.size(); i++) {
                if (!arrayList.contains(Long.valueOf(nth.n(oxbVar.peers.get(i))))) {
                    break;
                }
            }
        }
        z = z2;
        if (z) {
            return;
        }
        this.J = false;
        f0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(sp4 sp4Var, boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        sp4Var.a(rf6.M0(arrayList.size() >= Math.min(k0(), arrayList2.size()) ? 2131751380 : 2131745193, null), new kd7((Object) this, (Object) sp4Var, z, (byte) 20));
        this.J = true;
        i0();
        f0();
        r0(true);
        s0();
        for (int i = 0; i < this.a.getChildCount(); i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt instanceof tg5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((tg5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        boolean p = getUserConfig().p();
        us usVar = getMessagesController().r4;
        return (p ? usVar.u1 : usVar.t1).f();
    }

    public final String l0() {
        String str;
        oxb oxbVar = this.d;
        if (oxbVar == null || (str = oxbVar.url) == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public final void m0(int i, View view) {
        String str;
        zg4 zg4Var;
        if (getParentActivity() == null || !(view instanceof tg5)) {
            return;
        }
        Long l = (Long) this.h.get(i - this.P);
        long longValue = l.longValue();
        ArrayList arrayList = this.e;
        if (arrayList.contains(l)) {
            arrayList.remove(l);
            this.J = true;
            f0();
            ((tg5) view).c(false, true);
            zg4Var = this;
        } else {
            if (!this.f.contains(l)) {
                int i2 = -this.r;
                this.r = i2;
                pm.F3(i2, view, null);
                dy0.H.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    s8d b2 = getMessagesController().b2(l);
                    str = (b2 == null || !b2.bot) ? rf6.M0(2131750661, null) : rf6.M0(2131750693, null);
                } else {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    String M0 = gd2.V(O0) ? gd2.t0(O0) ? rf6.M0(2131750691, null) : rf6.M0(2131750664, null) : gd2.t0(O0) ? rf6.M0(2131750680, null) : rf6.M0(2131750663, null);
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    j41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            if (arrayList.size() + 1 > k0()) {
                showDialog(new z76(4, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            zg4Var = this;
            arrayList.add(l);
            zg4Var.J = true;
            zg4Var.f0();
            ((tg5) view).c(true, true);
        }
        zg4Var.i0();
        zg4Var.r0(true);
        zg4Var.s0();
    }

    public final void n0(jxb jxbVar) {
        zg4 zg4Var;
        q0(false);
        this.H = false;
        if (jxbVar == null) {
            zg4Var = this;
        } else {
            if ("INVITES_TOO_MUCH".equals(jxbVar.text)) {
                showDialog(new z76(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            zg4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(jxbVar.text)) {
                zg4Var.showDialog(new z76(4, zg4Var.currentAccount, null, zg4Var.getParentActivity(), zg4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(jxbVar.text)) {
                zg4Var.showDialog(new z76(13, zg4Var.currentAccount, null, zg4Var.getParentActivity(), zg4Var));
                return;
            }
        }
        zg4Var.finishFragment();
    }

    public final void o0() {
        ArrayList arrayList;
        oxb oxbVar = this.d;
        if (oxbVar == null || this.H || !this.J) {
            return;
        }
        byte b = 1;
        q0(true);
        this.H = true;
        oxbVar.peers.clear();
        int i = 0;
        while (true) {
            arrayList = this.e;
            if (i >= arrayList.size()) {
                break;
            }
            oxbVar.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
            i++;
        }
        e4e e4eVar = new e4e();
        q0c q0cVar = new q0c();
        e4eVar.chatlist = q0cVar;
        q0cVar.filter_id = this.c.a;
        e4eVar.slug = l0();
        e4eVar.revoked = oxbVar.revoked;
        e4eVar.flags |= 4;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e4eVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
        }
        getConnectionsManager().sendRequest(e4eVar, new lg4(this, b));
        yjf yjfVar = this.y;
        if (yjfVar != null) {
            yjfVar.a(oxbVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return e0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0(boolean z) {
        oxb oxbVar = this.d;
        String M0 = TextUtils.isEmpty(oxbVar == null ? null : oxbVar.title) ? rf6.M0(2131750627, null) : oxbVar.title;
        poa poaVar = this.simpleActionBar;
        if (!z) {
            poaVar.setTitle(M0);
            return;
        }
        poaVar.getClass();
        t43 t43Var = t43.h;
        if (poaVar.N()) {
            poaVar.c.f(M0, false, 220L, t43Var);
        } else {
            poaVar.setTitle(M0);
        }
    }

    public final void q0(boolean z) {
        if (!z) {
            pm.r(this.U);
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            soaVar.b(z);
        }
    }

    public final void r0(boolean z) {
        sp4 sp4Var = this.S;
        if (sp4Var != null) {
            ArrayList arrayList = this.e;
            sp4Var.b(arrayList.size() <= 0 ? rf6.N0("FilterInviteHeaderChatsEmpty") : rf6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]), z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                boolean z2 = arrayList.size() >= Math.min(k0(), arrayList2.size());
                this.S.a(rf6.M0(!z2 ? 2131745193 : 2131751380, null), new yhf(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                pm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        og4 og4Var = this.T;
        if (og4Var == null) {
            return;
        }
        if (this.d == null) {
            String M0 = rf6.M0(2131750673, null);
            ysa ysaVar = og4Var.a;
            ysaVar.setText(M0);
            ysaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = og4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        mf7 mf7Var = this.c;
        Spannable Q5 = z77.Q5(wx3.m(mf7Var.b, fontMetricsInt, false, null, 0), mf7Var.c, fontMetricsInt, false);
        og4 og4Var2 = this.T;
        SpannableStringBuilder W2 = pm.W2(rf6.F("FilterInviteHeader", this.e.size(), Q5));
        boolean z = mf7Var.n;
        ysa ysaVar2 = og4Var2.a;
        ysaVar2.setText(W2);
        ysaVar2.s = z ? (byte) 26 : (byte) 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
