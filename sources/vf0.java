// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vf0 extends e implements a38 {
    public int H;
    public int I;
    public int J;
    public q4b a;
    public cee b;
    public o71 c;
    public boolean d;
    public boolean e;
    public int f;
    public r1c h;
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
        this.simpleActionBar.setTitle(qo6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        byte b = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        o71 o71Var = new o71(this, new f00(this, (byte) 11));
        this.c = o71Var;
        o71Var.h = this.s;
        r1c r1cVar = this.h;
        o71Var.j(r1cVar == null ? null : r1cVar.recipients);
        cee ceeVar = new cee(this, new d(this, (byte) 14), new tf0(this, b), null);
        this.b = ceeVar;
        ceeVar.z1();
        this.b.setSectionsDrawBackground(true);
        cee ceeVar2 = this.b;
        ceeVar2.j3.r = false;
        frameLayout.addView(ceeVar2, tzg.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i != e38.H1) {
            if (i == e38.G0) {
                l0();
            }
        } else {
            cee ceeVar = this.b;
            if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                wdeVar.O(true);
            }
            h0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, wde wdeVar) {
        String M0 = qo6.M0(2131752781, null);
        String M02 = qo6.M0(2131752778, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.n = "RestrictedEmoji";
        lceVar.o = "💤";
        arrayList.add(lceVar);
        lce i = lce.i(1, qo6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(lce.E(null));
        if (this.r) {
            oi9 d = pi9.f(this.currentAccount).d("away");
            if (d != null) {
                lce lceVar2 = new lce(17);
                lceVar2.H = d;
                arrayList.add(lceVar2);
            } else {
                lce c = lce.c(2, R.drawable.msg2_chats_add, qo6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(lce.E(null));
            arrayList.add(lce.v(qo6.M0(2131752773, null)));
            lce y = lce.y(3, qo6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                lce y2 = lce.y(4, qo6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            lce y3 = lce.y(5, qo6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(lce.E(null));
                arrayList.add(lce.v(qo6.M0(2131752773, null)));
                arrayList.add(lce.f(qo6.M0(2131752767, null), qo6.Q(this.I), 8));
                arrayList.add(lce.f(qo6.M0(2131752770, null), qo6.Q(this.J), 9));
            }
            arrayList.add(lce.E(null));
            lce i2 = lce.i(10, qo6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(lce.E(qo6.M0(2131752774, null)));
            arrayList.add(lce.v(qo6.M0(2131752631, null)));
            lce y4 = lce.y(6, qo6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            lce y5 = lce.y(7, qo6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(lce.E(null));
            this.c.a(arrayList, wdeVar, true);
            arrayList.add(lce.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        o71 o71Var;
        if (this.e) {
            boolean z = this.r;
            r1c r1cVar = this.h;
            if (z == (r1cVar != null)) {
                if (z && r1cVar != null) {
                    if (r1cVar.recipients.exclude_selected == this.s && ((o71Var = this.c) == null || !o71Var.g())) {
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

    public final void k0() {
        if (this.a.y.f) {
            return;
        }
        if (!j0()) {
            finishFragment();
            return;
        }
        oi9 d = pi9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                oz0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                an.F3(i, K1, null);
                cee ceeVar = this.b;
                ceeVar.E0(ceeVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        uuc uucVar = new uuc();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            uucVar.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                uucVar.message.schedule = new t1c();
            } else if (b2 == 1) {
                uucVar.message.schedule = new v1c();
            } else if (b2 == 2) {
                u1c u1cVar = new u1c();
                u1cVar.start_date = this.I;
                u1cVar.end_date = this.J;
                uucVar.message.schedule = u1cVar;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                r1c r1cVar = new r1c();
                c2.business_away_message = r1cVar;
                r1cVar.offline_only = this.w;
                r1cVar.shortcut_id = d.a;
                r1cVar.recipients = this.c.f();
                c2.business_away_message.schedule = uucVar.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(uucVar, new sg(this, b));
        getMessagesStorage().q2(c2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        cee ceeVar;
        wde wdeVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        r1c r1cVar = c2.business_away_message;
        this.h = r1cVar;
        this.d = c2.business_work_hours != null;
        this.r = r1cVar != null;
        this.s = r1cVar != null ? r1cVar.recipients.exclude_selected : true;
        this.w = r1cVar != null ? r1cVar.offline_only : true;
        o71 o71Var = this.c;
        if (o71Var != null) {
            o71Var.j(r1cVar == null ? null : r1cVar.recipients);
        }
        r1c r1cVar2 = this.h;
        if (r1cVar2 != null) {
            s1c s1cVar = r1cVar2.schedule;
            if (s1cVar instanceof u1c) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                u1c u1cVar = (u1c) s1cVar;
                int i = u1cVar.start_date;
                this.y = i;
                this.I = i;
                int i2 = u1cVar.end_date;
                this.H = i2;
                this.J = i2;
                ceeVar = this.b;
                if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                    wdeVar.O(true);
                }
                h0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        r1c r1cVar3 = this.h;
        if (r1cVar3 != null) {
            s1c s1cVar2 = r1cVar3.schedule;
            if (s1cVar2 instanceof t1c) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (s1cVar2 instanceof v1c) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            ceeVar = this.b;
            if (ceeVar != null) {
                wdeVar.O(true);
            }
            h0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        ceeVar = this.b;
        if (ceeVar != null) {
        }
        h0(true);
        this.e = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!j0()) {
            return super.onBackPressed(z);
        }
        if (z) {
            if (!this.r) {
                k0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131752763, null);
            alertDialog$Builder.j(qo6.M0(2131754169, null), new tf0(this, (byte) 1));
            alertDialog$Builder.g(qo6.M0(2131747145, null), new tf0(this, (byte) 2));
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.H1);
        getNotificationCenter().b(this, e38.G0);
        pi9.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.H1);
        getNotificationCenter().n(this, e38.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
