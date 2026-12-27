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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vf0 extends e implements m28 {
    public int H;
    public int I;
    public int J;
    public r3b a;
    public qce b;
    public n71 c;
    public boolean d;
    public boolean e;
    public int f;
    public k0c h;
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
        this.simpleActionBar.setTitle(oo6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        byte b = 0;
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        n71 n71Var = new n71(this, new f00(this, (byte) 11));
        this.c = n71Var;
        n71Var.h = this.s;
        k0c k0cVar = this.h;
        n71Var.j(k0cVar == null ? null : k0cVar.recipients);
        qce qceVar = new qce(this, new d(this, (byte) 14), new tf0(this, b), null);
        this.b = qceVar;
        qceVar.z1();
        this.b.setSectionsDrawBackground(true);
        qce qceVar2 = this.b;
        qceVar2.j3.r = false;
        frameLayout.addView(qceVar2, hyg.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if (i != q28.H1) {
            if (i == q28.G0) {
                l0();
            }
        } else {
            qce qceVar = this.b;
            if (qceVar != null && (kceVar = qceVar.j3) != null) {
                kceVar.O(true);
            }
            h0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, kce kceVar) {
        String M0 = oo6.M0(2131752781, null);
        String M02 = oo6.M0(2131752778, null);
        zae zaeVar = new zae(2);
        zaeVar.m = M0;
        zaeVar.p = M02;
        zaeVar.n = "RestrictedEmoji";
        zaeVar.o = "💤";
        arrayList.add(zaeVar);
        zae i = zae.i(1, oo6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zae.E(null));
        if (this.r) {
            ph9 d = qh9.f(this.currentAccount).d("away");
            if (d != null) {
                zae zaeVar2 = new zae(17);
                zaeVar2.H = d;
                arrayList.add(zaeVar2);
            } else {
                zae c = zae.c(2, R.drawable.msg2_chats_add, oo6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zae.E(null));
            arrayList.add(zae.v(oo6.M0(2131752773, null)));
            zae y = zae.y(3, oo6.M0(2131752772, null));
            y.N(this.x == 0);
            arrayList.add(y);
            if (this.d) {
                zae y2 = zae.y(4, oo6.M0(2131752765, null));
                y2.N(this.x == 1);
                arrayList.add(y2);
            }
            zae y3 = zae.y(5, oo6.M0(2131752771, null));
            y3.N(this.x == 2);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(zae.E(null));
                arrayList.add(zae.v(oo6.M0(2131752773, null)));
                arrayList.add(zae.f(oo6.M0(2131752767, null), oo6.Q(this.I), 8));
                arrayList.add(zae.f(oo6.M0(2131752770, null), oo6.Q(this.J), 9));
            }
            arrayList.add(zae.E(null));
            zae i2 = zae.i(10, oo6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(zae.E(oo6.M0(2131752774, null)));
            arrayList.add(zae.v(oo6.M0(2131752631, null)));
            zae y4 = zae.y(6, oo6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            zae y5 = zae.y(7, oo6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(zae.E(null));
            this.c.a(arrayList, kceVar, true);
            arrayList.add(zae.E(null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        n71 n71Var;
        if (this.e) {
            boolean z = this.r;
            k0c k0cVar = this.h;
            if (z == (k0cVar != null)) {
                if (z && k0cVar != null) {
                    if (k0cVar.recipients.exclude_selected == this.s && ((n71Var = this.c) == null || !n71Var.g())) {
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
        ph9 d = qh9.f(this.currentAccount).d("away");
        byte b = 2;
        if (this.r) {
            if (d == null) {
                oz0.H.a();
                View K1 = this.b.K1(2);
                int i = -this.f;
                this.f = i;
                an.F3(i, K1, null);
                qce qceVar = this.b;
                qceVar.E0(qceVar.J1(2));
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        mtc mtcVar = new mtc();
        if (this.r) {
            TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
            mtcVar.message = tL_inputBusinessAwayMessage;
            tL_inputBusinessAwayMessage.offline_only = this.w;
            tL_inputBusinessAwayMessage.shortcut_id = d.a;
            tL_inputBusinessAwayMessage.recipients = this.c.e();
            byte b2 = this.x;
            if (b2 == 0) {
                mtcVar.message.schedule = new m0c();
            } else if (b2 == 1) {
                mtcVar.message.schedule = new o0c();
            } else if (b2 == 2) {
                n0c n0cVar = new n0c();
                n0cVar.start_date = this.I;
                n0cVar.end_date = this.J;
                mtcVar.message.schedule = n0cVar;
            }
            if (c2 != null) {
                c2.flags2 |= 8;
                k0c k0cVar = new k0c();
                c2.business_away_message = k0cVar;
                k0cVar.offline_only = this.w;
                k0cVar.shortcut_id = d.a;
                k0cVar.recipients = this.c.f();
                c2.business_away_message.schedule = mtcVar.message.schedule;
            }
        } else if (c2 != null) {
            c2.flags2 &= -9;
            c2.business_away_message = null;
        }
        getConnectionsManager().sendRequest(mtcVar, new sg(this, b));
        getMessagesStorage().q2(c2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
        qce qceVar;
        kce kceVar;
        if (this.e) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        k0c k0cVar = c2.business_away_message;
        this.h = k0cVar;
        this.d = c2.business_work_hours != null;
        this.r = k0cVar != null;
        this.s = k0cVar != null ? k0cVar.recipients.exclude_selected : true;
        this.w = k0cVar != null ? k0cVar.offline_only : true;
        n71 n71Var = this.c;
        if (n71Var != null) {
            n71Var.j(k0cVar == null ? null : k0cVar.recipients);
        }
        k0c k0cVar2 = this.h;
        if (k0cVar2 != null) {
            l0c l0cVar = k0cVar2.schedule;
            if (l0cVar instanceof n0c) {
                this.n = (byte) 2;
                this.x = (byte) 2;
                n0c n0cVar = (n0c) l0cVar;
                int i = n0cVar.start_date;
                this.y = i;
                this.I = i;
                int i2 = n0cVar.end_date;
                this.H = i2;
                this.J = i2;
                qceVar = this.b;
                if (qceVar != null && (kceVar = qceVar.j3) != null) {
                    kceVar.O(true);
                }
                h0(true);
                this.e = true;
            }
        }
        this.I = getConnectionsManager().getCurrentTime();
        this.J = getConnectionsManager().getCurrentTime() + 86400;
        k0c k0cVar3 = this.h;
        if (k0cVar3 != null) {
            l0c l0cVar2 = k0cVar3.schedule;
            if (l0cVar2 instanceof m0c) {
                this.n = (byte) 0;
                this.x = (byte) 0;
            } else if (l0cVar2 instanceof o0c) {
                this.n = (byte) 1;
                this.x = (byte) 1;
            }
            qceVar = this.b;
            if (qceVar != null) {
                kceVar.O(true);
            }
            h0(true);
            this.e = true;
        }
        this.n = (byte) 0;
        this.x = (byte) 0;
        qceVar = this.b;
        if (qceVar != null) {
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
            String M0 = oo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131752763, null);
            alertDialog$Builder.j(oo6.M0(2131754169, null), new tf0(this, (byte) 1));
            alertDialog$Builder.g(oo6.M0(2131747145, null), new tf0(this, (byte) 2));
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.H1);
        getNotificationCenter().b(this, q28.G0);
        qh9.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.H1);
        getNotificationCenter().n(this, q28.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
