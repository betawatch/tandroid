// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xe0 extends e implements ss7 {
    public int H;
    public int I;
    public int J;
    public soa a;
    public pgf b;
    public z51 c;
    public boolean d;
    public boolean e;
    public int f;
    public enb h;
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
        this.simpleActionBar.setTitle(rf6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        byte b = 0;
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        z51 z51Var = new z51(this, new mz(this, (byte) 11));
        this.c = z51Var;
        z51Var.h = this.s;
        enb enbVar = this.h;
        z51Var.j(enbVar == null ? null : enbVar.recipients);
        pgf pgfVar = new pgf(this, new d(this, (byte) 14), new ve0(this, b), null);
        this.b = pgfVar;
        pgfVar.z1();
        this.b.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.b;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if (i != ws7.H1) {
            if (i == ws7.G0) {
                k0();
            }
        } else {
            pgf pgfVar = this.b;
            if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                kgfVar.O(true);
            }
            e0(true);
        }
    }

    public final void e0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    public final void f0(ArrayList arrayList, kgf kgfVar) {
        String M0 = rf6.M0(2131752781, null);
        String M02 = rf6.M0(2131752778, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.p = M02;
        affVar.n = "RestrictedEmoji";
        affVar.o = "💤";
        arrayList.add(affVar);
        aff i = aff.i(1, rf6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(aff.E(null));
        if (this.r) {
            b69 d = c69.f(this.currentAccount).d("away");
            if (d != null) {
                aff affVar2 = new aff(17);
                affVar2.H = d;
                arrayList.add(affVar2);
            } else {
                aff c = aff.c(2, R.drawable.msg2_chats_add, rf6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(aff.E(null));
            arrayList.add(aff.v(rf6.M0(2131752773, null)));
            aff y = aff.y(3, rf6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                aff y2 = aff.y(4, rf6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            aff y3 = aff.y(5, rf6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(aff.E(null));
                arrayList.add(aff.v(rf6.M0(2131752773, null)));
                arrayList.add(aff.f(rf6.M0(2131752767, null), rf6.Q(this.I), 8));
                arrayList.add(aff.f(rf6.M0(2131752770, null), rf6.Q(this.J), 9));
            }
            arrayList.add(aff.E(null));
            aff i2 = aff.i(10, rf6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(aff.E(rf6.M0(2131752774, null)));
            arrayList.add(aff.v(rf6.M0(2131752631, null)));
            aff y4 = aff.y(6, rf6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            aff y5 = aff.y(7, rf6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(aff.E(null));
            this.c.a(arrayList, kgfVar, true);
            arrayList.add(aff.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final boolean i0() {
        z51 z51Var;
        if (this.e) {
            boolean z = this.r;
            enb enbVar = this.h;
            if (z == (enbVar != null)) {
                if (z && enbVar != null) {
                    if (enbVar.recipients.exclude_selected == this.s && ((z51Var = this.c) == null || !z51Var.g())) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.a.y.f) {
            return;
        }
        if (!i0()) {
            finishFragment();
            return;
        }
        b69 d = c69.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                dy0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                pm.F3(i, K1, null);
                pgf pgfVar = this.b;
                pgfVar.E0(pgfVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        wyd wydVar = new wyd();
        if (this.r) {
            wzb wzbVar = new wzb();
            wydVar.message = wzbVar;
            wzbVar.offline_only = this.w;
            wzbVar.shortcut_id = d.a;
            wzbVar.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                wydVar.message.schedule = new gnb();
            } else if (b2 == 1) {
                wydVar.message.schedule = new inb();
            } else if (b2 == 2) {
                hnb hnbVar = new hnb();
                hnbVar.start_date = this.I;
                hnbVar.end_date = this.J;
                wydVar.message.schedule = hnbVar;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                enb enbVar = new enb();
                c2.business_away_message = enbVar;
                enbVar.offline_only = this.w;
                enbVar.shortcut_id = d.a;
                enbVar.recipients = this.c.f();
                c2.business_away_message.schedule = wydVar.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(wydVar, new hg(this, b));
        getMessagesStorage().r2(c2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        pgf pgfVar;
        kgf kgfVar;
        if (this.e) {
            return;
        }
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        enb enbVar = c2.business_away_message;
        this.h = enbVar;
        this.d = c2.business_work_hours != null;
        this.r = enbVar != null;
        this.s = enbVar != null ? enbVar.recipients.exclude_selected : true;
        this.w = enbVar != null ? enbVar.offline_only : true;
        z51 z51Var = this.c;
        if (z51Var != null) {
            z51Var.j(enbVar == null ? null : enbVar.recipients);
        }
        enb enbVar2 = this.h;
        if (enbVar2 != null) {
            fnb fnbVar = enbVar2.schedule;
            if (fnbVar instanceof hnb) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                hnb hnbVar = (hnb) fnbVar;
                int i = hnbVar.start_date;
                this.y = i;
                this.I = i;
                int i2 = hnbVar.end_date;
                this.H = i2;
                this.J = i2;
                pgfVar = this.b;
                if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                    kgfVar.O(true);
                }
                e0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        enb enbVar3 = this.h;
        if (enbVar3 != null) {
            fnb fnbVar2 = enbVar3.schedule;
            if (fnbVar2 instanceof gnb) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (fnbVar2 instanceof inb) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            pgfVar = this.b;
            if (pgfVar != null) {
                kgfVar.O(true);
            }
            e0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        pgfVar = this.b;
        if (pgfVar != null) {
        }
        e0(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                j0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131743248, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752763, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new ve0(this, (byte) 1));
            alertDialog$Builder.g(rf6.M0(2131747112, null), new ve0(this, (byte) 2));
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.H1);
        getNotificationCenter().b(this, ws7.G0);
        c69.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.H1);
        getNotificationCenter().n(this, ws7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
