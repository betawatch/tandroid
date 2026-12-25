// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xf0 extends e implements r28 {
    public int H;
    public int I;
    public int J;
    public y3b a;
    public ptc b;
    public s71 c;
    public boolean d;
    public boolean e;
    public int f;
    public TL_account.TL_businessAwayMessage h;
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
        this.simpleActionBar.setTitle(uo6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        byte b = 0;
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s71 s71Var = new s71(this, new h00(this, (byte) 11));
        this.c = s71Var;
        s71Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        s71Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        ptc ptcVar = new ptc(this, new c(this, (byte) 14), new vf0(this, b), null);
        this.b = ptcVar;
        ptcVar.z1();
        this.b.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.b;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i != v28.H1) {
            if (i == v28.G0) {
                k0();
            }
        } else {
            ptc ptcVar = this.b;
            if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                jtcVar.O(true);
            }
            g0(true);
        }
    }

    public final void g0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, jtc jtcVar) {
        String M0 = uo6.M0(2131752781, null);
        String M02 = uo6.M0(2131752778, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.n = "RestrictedEmoji";
        yrcVar.o = "💤";
        arrayList.add(yrcVar);
        yrc i = yrc.i(1, uo6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(yrc.E(null));
        if (this.r) {
            uh9 d = vh9.f(this.currentAccount).d("away");
            if (d != null) {
                yrc yrcVar2 = new yrc(17);
                yrcVar2.H = d;
                arrayList.add(yrcVar2);
            } else {
                yrc c = yrc.c(2, R.drawable.msg2_chats_add, uo6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131752773, null)));
            yrc y = yrc.y(3, uo6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                yrc y2 = yrc.y(4, uo6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            yrc y3 = yrc.y(5, uo6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(yrc.E(null));
                arrayList.add(yrc.v(uo6.M0(2131752773, null)));
                arrayList.add(yrc.f(uo6.M0(2131752767, null), uo6.Q(this.I), 8));
                arrayList.add(yrc.f(uo6.M0(2131752770, null), uo6.Q(this.J), 9));
            }
            arrayList.add(yrc.E(null));
            yrc i2 = yrc.i(10, uo6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(yrc.E(uo6.M0(2131752774, null)));
            arrayList.add(yrc.v(uo6.M0(2131752631, null)));
            yrc y4 = yrc.y(6, uo6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            yrc y5 = yrc.y(7, uo6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(yrc.E(null));
            this.c.a(arrayList, jtcVar, true);
            arrayList.add(yrc.E(null));
        }
    }

    public final boolean i0() {
        s71 s71Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((s71Var = this.c) == null || !s71Var.g())) {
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
        uh9 d = vh9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                sz0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                cn.E3(i, K1, null);
                ptc ptcVar = this.b;
                ptcVar.E0(ptcVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        TLMethod_account_updateBusinessAwayMessage tLMethod_account_updateBusinessAwayMessage = new TLMethod_account_updateBusinessAwayMessage();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            tLMethod_account_updateBusinessAwayMessage.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
            } else if (b2 == 1) {
                tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
            } else if (b2 == 2) {
                TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                tL_businessAwayMessageScheduleCustom.start_date = this.I;
                tL_businessAwayMessageScheduleCustom.end_date = this.J;
                tLMethod_account_updateBusinessAwayMessage.message.schedule = tL_businessAwayMessageScheduleCustom;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                c2.business_away_message = tL_businessAwayMessage;
                tL_businessAwayMessage.offline_only = this.w;
                tL_businessAwayMessage.shortcut_id = d.a;
                tL_businessAwayMessage.recipients = this.c.f();
                c2.business_away_message.schedule = tLMethod_account_updateBusinessAwayMessage.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessAwayMessage, new ug(this, b));
        getMessagesStorage().p2(c2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        ptc ptcVar;
        jtc jtcVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = c2.business_away_message;
        this.h = tL_businessAwayMessage;
        this.d = c2.business_work_hours != null;
        this.r = tL_businessAwayMessage != null;
        this.s = tL_businessAwayMessage != null ? tL_businessAwayMessage.recipients.exclude_selected : true;
        this.w = tL_businessAwayMessage != null ? tL_businessAwayMessage.offline_only : true;
        s71 s71Var = this.c;
        if (s71Var != null) {
            s71Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage2 = this.h;
        if (tL_businessAwayMessage2 != null) {
            TL_account.BusinessAwayMessageSchedule businessAwayMessageSchedule = tL_businessAwayMessage2.schedule;
            if (businessAwayMessageSchedule instanceof TL_account.TL_businessAwayMessageScheduleCustom) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = (TL_account.TL_businessAwayMessageScheduleCustom) businessAwayMessageSchedule;
                int i = tL_businessAwayMessageScheduleCustom.start_date;
                this.y = i;
                this.I = i;
                int i2 = tL_businessAwayMessageScheduleCustom.end_date;
                this.H = i2;
                this.J = i2;
                ptcVar = this.b;
                if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                    jtcVar.O(true);
                }
                g0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage3 = this.h;
        if (tL_businessAwayMessage3 != null) {
            TL_account.BusinessAwayMessageSchedule businessAwayMessageSchedule2 = tL_businessAwayMessage3.schedule;
            if (businessAwayMessageSchedule2 instanceof TL_account.TL_businessAwayMessageScheduleAlways) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (businessAwayMessageSchedule2 instanceof TL_account.TL_businessAwayMessageScheduleOutsideWorkHours) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            ptcVar = this.b;
            if (ptcVar != null) {
                jtcVar.O(true);
            }
            g0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        ptcVar = this.b;
        if (ptcVar != null) {
        }
        g0(true);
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
            String M0 = uo6.M0(2131743284, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131752763, null);
            alertDialog$Builder.j(uo6.M0(2131754169, null), new vf0(this, (byte) 1));
            alertDialog$Builder.g(uo6.M0(2131747145, null), new vf0(this, (byte) 2));
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.H1);
        getNotificationCenter().b(this, v28.G0);
        vh9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.H1);
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
