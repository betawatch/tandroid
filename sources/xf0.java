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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xf0 extends e implements f38 {
    public int H;
    public int I;
    public int J;
    public y4b a;
    public yuc b;
    public u71 c;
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
        this.simpleActionBar.setTitle(xo6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        byte b = 0;
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u71 u71Var = new u71(this, new h00(this, (byte) 11));
        this.c = u71Var;
        u71Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        u71Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
        yuc yucVar = new yuc(this, new c(this, (byte) 14), new vf0(this, b), null);
        this.b = yucVar;
        yucVar.z1();
        this.b.setSectionsDrawBackground(true);
        yuc yucVar2 = this.b;
        yucVar2.j3.r = false;
        frameLayout.addView(yucVar2, mgf.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i != j38.H1) {
            if (i == j38.G0) {
                k0();
            }
        } else {
            yuc yucVar = this.b;
            if (yucVar != null && (sucVar = yucVar.j3) != null) {
                sucVar.O(true);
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
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, suc sucVar) {
        String M0 = xo6.M0(2131752781, null);
        String M02 = xo6.M0(2131752778, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.n = "RestrictedEmoji";
        htcVar.o = "💤";
        arrayList.add(htcVar);
        htc i = htc.i(1, xo6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(htc.E(null));
        if (this.r) {
            ui9 d = vi9.f(this.currentAccount).d("away");
            if (d != null) {
                htc htcVar2 = new htc(17);
                htcVar2.H = d;
                arrayList.add(htcVar2);
            } else {
                htc c = htc.c(2, R.drawable.msg2_chats_add, xo6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(htc.E(null));
            arrayList.add(htc.v(xo6.M0(2131752773, null)));
            htc y = htc.y(3, xo6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                htc y2 = htc.y(4, xo6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            htc y3 = htc.y(5, xo6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(htc.E(null));
                arrayList.add(htc.v(xo6.M0(2131752773, null)));
                arrayList.add(htc.f(xo6.M0(2131752767, null), xo6.Q(this.I), 8));
                arrayList.add(htc.f(xo6.M0(2131752770, null), xo6.Q(this.J), 9));
            }
            arrayList.add(htc.E(null));
            htc i2 = htc.i(10, xo6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(htc.E(xo6.M0(2131752774, null)));
            arrayList.add(htc.v(xo6.M0(2131752631, null)));
            htc y4 = htc.y(6, xo6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            htc y5 = htc.y(7, xo6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(htc.E(null));
            this.c.a(arrayList, sucVar, true);
            arrayList.add(htc.E(null));
        }
    }

    public final boolean i0() {
        u71 u71Var;
        if (this.e) {
            boolean z = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (z == (tL_businessAwayMessage != null)) {
                if (z && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((u71Var = this.c) == null || !u71Var.g())) {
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
        ui9 d = vi9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                tz0.H.a();
                View J1 = this.b.J1(2);
                int i = -this.f;
                this.f = i;
                cn.E3(i, J1, null);
                yuc yucVar = this.b;
                yucVar.E0(yucVar.I1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        TLMethod_account_updateBusinessAwayMessage tLMethod_account_updateBusinessAwayMessage = new TLMethod_account_updateBusinessAwayMessage();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            tLMethod_account_updateBusinessAwayMessage.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b3 = this.x;
            if (b3 == 0) {
                tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
            } else if (b3 == 1) {
                tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
            } else if (b3 == 2) {
                TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                tL_businessAwayMessageScheduleCustom.start_date = this.I;
                tL_businessAwayMessageScheduleCustom.end_date = this.J;
                tLMethod_account_updateBusinessAwayMessage.message.schedule = tL_businessAwayMessageScheduleCustom;
            }
            if (b2 != null) {
                b2.flags2 |= 8;
                TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                b2.business_away_message = tL_businessAwayMessage;
                tL_businessAwayMessage.offline_only = this.w;
                tL_businessAwayMessage.shortcut_id = d.a;
                tL_businessAwayMessage.recipients = this.c.f();
                b2.business_away_message.schedule = tLMethod_account_updateBusinessAwayMessage.message.schedule;
            }
        } else if (b2 != null) {
            b2.flags2 &= -9;
            b2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessAwayMessage, new ug(this, b));
        getMessagesStorage().p2(b2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        yuc yucVar;
        suc sucVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = b2.business_away_message;
        this.h = tL_businessAwayMessage;
        this.d = b2.business_work_hours != null;
        this.r = tL_businessAwayMessage != null;
        this.s = tL_businessAwayMessage != null ? tL_businessAwayMessage.recipients.exclude_selected : true;
        this.w = tL_businessAwayMessage != null ? tL_businessAwayMessage.offline_only : true;
        u71 u71Var = this.c;
        if (u71Var != null) {
            u71Var.j(tL_businessAwayMessage == null ? null : tL_businessAwayMessage.recipients);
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
                yucVar = this.b;
                if (yucVar != null && (sucVar = yucVar.j3) != null) {
                    sucVar.O(true);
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
            yucVar = this.b;
            if (yucVar != null) {
                sucVar.O(true);
            }
            g0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        yucVar = this.b;
        if (yucVar != null) {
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
            String M0 = xo6.M0(2131743281, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131752763, null);
            alertDialog$Builder.j(xo6.M0(2131754169, null), new vf0(this, (byte) 1));
            alertDialog$Builder.g(xo6.M0(2131747142, null), new vf0(this, (byte) 2));
            showDialog(efVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.H1);
        getNotificationCenter().b(this, j38.G0);
        vi9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.H1);
        getNotificationCenter().n(this, j38.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
