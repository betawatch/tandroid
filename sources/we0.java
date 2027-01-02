// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class we0 extends e implements fq7 {
    public int H;
    public int I;
    public int J;
    public vja a;
    public ogf b;
    public t51 c;
    public boolean d;
    public boolean e;
    public int f;
    public vhb h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        byte b = 0;
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        t51 t51Var = new t51(this, new lz(this, (byte) 11));
        this.c = t51Var;
        t51Var.h = this.s;
        vhb vhbVar = this.h;
        t51Var.j(vhbVar == null ? null : vhbVar.recipients);
        ogf ogfVar = new ogf(this, new d(this, (byte) 14), new ue0(this, b), null);
        this.b = ogfVar;
        ogfVar.z1();
        this.b.setSectionsDrawBackground(true);
        ogf ogfVar2 = this.b;
        ogfVar2.j3.r = false;
        frameLayout.addView(ogfVar2, f2i.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        if (i != jq7.H1) {
            if (i == jq7.G0) {
                j0();
            }
        } else {
            ogf ogfVar = this.b;
            if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
                jgfVar.O(true);
            }
            e0(true);
        }
    }

    public final void e0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(h0(), z);
    }

    public final void g0(ArrayList arrayList, jgf jgfVar) {
        String M0 = md6.M0(2131752781, null);
        String M02 = md6.M0(2131752778, null);
        zef zefVar = new zef(2);
        zefVar.m = M0;
        zefVar.p = M02;
        zefVar.n = "RestrictedEmoji";
        zefVar.o = "💤";
        arrayList.add(zefVar);
        zef i = zef.i(1, md6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zef.E(null));
        if (this.r) {
            o29 d = p29.f(this.currentAccount).d("away");
            if (d != null) {
                zef zefVar2 = new zef(17);
                zefVar2.H = d;
                arrayList.add(zefVar2);
            } else {
                zef c = zef.c(2, R.drawable.msg2_chats_add, md6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zef.E(null));
            arrayList.add(zef.v(md6.M0(2131752773, null)));
            zef y = zef.y(3, md6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                zef y2 = zef.y(4, md6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            zef y3 = zef.y(5, md6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(zef.E(null));
                arrayList.add(zef.v(md6.M0(2131752773, null)));
                arrayList.add(zef.f(md6.M0(2131752767, null), md6.Q(this.I), 8));
                arrayList.add(zef.f(md6.M0(2131752770, null), md6.Q(this.J), 9));
            }
            arrayList.add(zef.E(null));
            zef i2 = zef.i(10, md6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(zef.E(md6.M0(2131752774, null)));
            arrayList.add(zef.v(md6.M0(2131752631, null)));
            zef y4 = zef.y(6, md6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            zef y5 = zef.y(7, md6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(zef.E(null));
            this.c.a(arrayList, jgfVar, true);
            arrayList.add(zef.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    public final boolean h0() {
        t51 t51Var;
        if (this.e) {
            boolean z = this.r;
            vhb vhbVar = this.h;
            if (z == (vhbVar != null)) {
                if (z && vhbVar != null) {
                    if (vhbVar.recipients.exclude_selected == this.s && ((t51Var = this.c) == null || !t51Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.I || this.H != this.J))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void i0() {
        if (this.a.y.f) {
            return;
        }
        if (!h0()) {
            finishFragment();
            return;
        }
        o29 d = p29.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                yx0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                pm.F3(i, K1, null);
                ogf ogfVar = this.b;
                ogfVar.E0(ogfVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        bzd bzdVar = new bzd();
        if (this.r) {
            byb bybVar = new byb();
            bzdVar.message = bybVar;
            bybVar.offline_only = this.w;
            bybVar.shortcut_id = d.a;
            bybVar.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                bzdVar.message.schedule = new xhb();
            } else if (b2 == 1) {
                bzdVar.message.schedule = new zhb();
            } else if (b2 == 2) {
                yhb yhbVar = new yhb();
                yhbVar.start_date = this.I;
                yhbVar.end_date = this.J;
                bzdVar.message.schedule = yhbVar;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                vhb vhbVar = new vhb();
                c2.business_away_message = vhbVar;
                vhbVar.offline_only = this.w;
                vhbVar.shortcut_id = d.a;
                vhbVar.recipients = this.c.f();
                c2.business_away_message.schedule = bzdVar.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(bzdVar, new jg(this, b));
        getMessagesStorage().r2(c2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        ogf ogfVar;
        jgf jgfVar;
        if (this.e) {
            return;
        }
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        vhb vhbVar = c2.business_away_message;
        this.h = vhbVar;
        this.d = c2.business_work_hours != null;
        this.r = vhbVar != null;
        this.s = vhbVar != null ? vhbVar.recipients.exclude_selected : true;
        this.w = vhbVar != null ? vhbVar.offline_only : true;
        t51 t51Var = this.c;
        if (t51Var != null) {
            t51Var.j(vhbVar == null ? null : vhbVar.recipients);
        }
        vhb vhbVar2 = this.h;
        if (vhbVar2 != null) {
            whb whbVar = vhbVar2.schedule;
            if (whbVar instanceof yhb) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                yhb yhbVar = (yhb) whbVar;
                int i = yhbVar.start_date;
                this.y = i;
                this.I = i;
                int i2 = yhbVar.end_date;
                this.H = i2;
                this.J = i2;
                ogfVar = this.b;
                if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
                    jgfVar.O(true);
                }
                e0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        vhb vhbVar3 = this.h;
        if (vhbVar3 != null) {
            whb whbVar2 = vhbVar3.schedule;
            if (whbVar2 instanceof xhb) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (whbVar2 instanceof zhb) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            ogfVar = this.b;
            if (ogfVar != null) {
                jgfVar.O(true);
            }
            e0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        ogfVar = this.b;
        if (ogfVar != null) {
        }
        e0(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!h0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                i0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131752763, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new ue0(this, (byte) 1));
            alertDialog$Builder.g(md6.M0(2131747112, null), new ue0(this, (byte) 2));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.H1);
        getNotificationCenter().b(this, jq7.G0);
        p29.f(this.currentAccount).h();
        j0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.H1);
        getNotificationCenter().n(this, jq7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
