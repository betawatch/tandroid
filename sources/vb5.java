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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vb5 extends e implements kv7 {
    public bva a;
    public pjc b;
    public d61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public vb5() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i >= iArr2.length) {
                return;
            }
            this.e[i] = fi6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    public final void a0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(c0(), z);
    }

    public final void b0(ArrayList arrayList, kjc kjcVar) {
        String M0 = fi6.M0(2131752750, null);
        String M02 = fi6.M0(2131752748, null);
        zhc zhcVar = new zhc(2);
        zhcVar.m = M0;
        zhcVar.p = M02;
        zhcVar.n = "RestrictedEmoji";
        zhcVar.o = "👋";
        arrayList.add(zhcVar);
        zhc i = zhc.i(1, fi6.M0(2131752744, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zhc.E(null));
        if (this.r) {
            z99 d = aa9.f(this.currentAccount).d("hello");
            if (d != null) {
                zhc zhcVar2 = new zhc(17);
                zhcVar2.H = d;
                arrayList.add(zhcVar2);
            } else {
                zhc c = zhc.c(2, R.drawable.msg2_chats_add, fi6.M0(2131752749, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zhc.E(null));
            arrayList.add(zhc.v(fi6.M0(2131752663, null)));
            zhc y = zhc.y(3, fi6.M0(2131752756, null));
            y.N(this.s);
            arrayList.add(y);
            zhc y2 = zhc.y(4, fi6.M0(2131752751, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(zhc.E(null));
            this.c.a(arrayList, kjcVar, true);
            arrayList.add(zhc.E(fi6.M0(2131752745, null)));
            arrayList.add(zhc.v(fi6.M0(2131752747, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    i2 = -1;
                    break;
                } else if (iArr[i2] == this.w) {
                    break;
                } else {
                    i2++;
                }
            }
            sm3 sm3Var = new sm3(this, (byte) 16);
            zhc zhcVar3 = new zhc(14);
            zhcVar3.q = this.e;
            zhcVar3.A = i2;
            zhcVar3.D = sm3Var;
            zhcVar3.C = -1L;
            arrayList.add(zhcVar3);
            arrayList.add(zhc.E(fi6.M0(2131752746, null)));
        }
    }

    public final boolean c0() {
        d61 d61Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((d61Var = this.c) != null && d61Var.g())))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131752750, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 23));
        this.a = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new ub5(this, (byte) 0));
        this.c = d61Var;
        d61Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        d61Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        pjc pjcVar = new pjc(this, new ey4((Object) this, (byte) 9), new tb5(this, (byte) 2), null);
        this.b = pjcVar;
        pjcVar.y1();
        this.b.setSectionsDrawBackground(true);
        pjc pjcVar2 = this.b;
        pjcVar2.h3.r = false;
        frameLayout.addView(pjcVar2, x2f.c(-1.0f, -1));
        e0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        if (this.a.y.f) {
            return;
        }
        if (!c0()) {
            finishFragment();
            return;
        }
        z99 d = aa9.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                gy0.E.a();
                View I1 = this.b.I1(2);
                int i = -this.h;
                this.h = i;
                bm.D3(i, I1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessGreetingMessage updatebusinessgreetingmessage = new TL_account.updateBusinessGreetingMessage();
        if (this.r) {
            TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
            updatebusinessgreetingmessage.message = tL_inputBusinessGreetingMessage;
            tL_inputBusinessGreetingMessage.shortcut_id = d.a;
            tL_inputBusinessGreetingMessage.recipients = this.c.e();
            updatebusinessgreetingmessage.message.no_activity_days = this.w;
            updatebusinessgreetingmessage.flags |= 1;
            if (Y1 != null) {
                Y1.flags2 |= 4;
                TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                Y1.business_greeting_message = tL_businessGreetingMessage;
                tL_businessGreetingMessage.shortcut_id = d.a;
                tL_businessGreetingMessage.recipients = this.c.f();
                Y1.business_greeting_message.no_activity_days = this.w;
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -5;
            Y1.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new p75(this, (byte) 1));
        getMessagesStorage().o2(Y1, false);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kjc kjcVar;
        if (i != ov7.H1) {
            if (i == ov7.G0) {
                e0();
            }
        } else {
            pjc pjcVar = this.b;
            if (pjcVar != null && (kjcVar = pjcVar.h3) != null) {
                kjcVar.O(true);
            }
            a0(true);
        }
    }

    public final void e0() {
        kjc kjcVar;
        if (this.f) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = Y1.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        this.r = tL_businessGreetingMessage != null;
        this.w = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.no_activity_days : 7;
        this.s = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.recipients.exclude_selected : true;
        d61 d61Var = this.c;
        if (d61Var != null) {
            d61Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        pjc pjcVar = this.b;
        if (pjcVar != null && (kjcVar = pjcVar.h3) != null) {
            kjcVar.O(true);
        }
        a0(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!c0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                d0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131752743, null);
            alertDialog$Builder.j(fi6.M0(2131754201, null), new tb5(this, b));
            alertDialog$Builder.g(fi6.M0(2131747222, null), new tb5(this, (byte) 1));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ov7.H1);
        getNotificationCenter().b(this, ov7.G0);
        aa9.f(this.currentAccount).h();
        e0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.H1);
        getNotificationCenter().n(this, ov7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
