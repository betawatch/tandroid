// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xh5 extends e implements f38 {
    public y4b a;
    public yuc b;
    public u71 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public xh5() {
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
            this.e[i] = xo6.G(iArr2[i], "DaysSchedule", new Object[0]);
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(xo6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u71 u71Var = new u71(this, new rb5(this, (byte) 7));
        this.c = u71Var;
        u71Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        u71Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        yuc yucVar = new yuc(this, new o35((Object) this, (byte) 9), new wh5(this, (byte) 2), null);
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
        String M0 = xo6.M0(2131752718, null);
        String M02 = xo6.M0(2131752716, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.n = "RestrictedEmoji";
        htcVar.o = "👋";
        arrayList.add(htcVar);
        htc i = htc.i(1, xo6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(htc.E(null));
        if (this.r) {
            ui9 d = vi9.f(this.currentAccount).d("hello");
            if (d != null) {
                htc htcVar2 = new htc(17);
                htcVar2.H = d;
                arrayList.add(htcVar2);
            } else {
                htc c = htc.c(2, R.drawable.msg2_chats_add, xo6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(htc.E(null));
            arrayList.add(htc.v(xo6.M0(2131752631, null)));
            htc y = htc.y(3, xo6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            htc y2 = htc.y(4, xo6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(htc.E(null));
            this.c.a(arrayList, sucVar, true);
            arrayList.add(htc.E(xo6.M0(2131752713, null)));
            arrayList.add(htc.v(xo6.M0(2131752715, null)));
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
            lq3 lq3Var = new lq3(this, (byte) 16);
            htc htcVar3 = new htc(14);
            htcVar3.q = this.e;
            htcVar3.A = i2;
            htcVar3.D = lq3Var;
            htcVar3.C = -1L;
            arrayList.add(htcVar3);
            arrayList.add(htc.E(xo6.M0(2131752714, null)));
        }
    }

    public final boolean i0() {
        u71 u71Var;
        if (this.f) {
            boolean z = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (z != (tL_businessGreetingMessage != null) || (z && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((u71Var = this.c) != null && u71Var.g())))) {
                return true;
            }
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
        ui9 d = vi9.f(this.currentAccount).d("hello");
        if (this.r) {
            if (d == null) {
                tz0.H.a();
                View J1 = this.b.J1(2);
                int i = -this.h;
                this.h = i;
                cn.E3(i, J1, null);
                return;
            }
            if (!this.c.k(this.b)) {
                return;
            }
        }
        this.a.b(true);
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        TLMethod_account_updateBusinessGreetingMessage tLMethod_account_updateBusinessGreetingMessage = new TLMethod_account_updateBusinessGreetingMessage();
        if (this.r) {
            TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
            tLMethod_account_updateBusinessGreetingMessage.message = tL_inputBusinessGreetingMessage;
            tL_inputBusinessGreetingMessage.shortcut_id = d.a;
            tL_inputBusinessGreetingMessage.recipients = this.c.e();
            tLMethod_account_updateBusinessGreetingMessage.message.no_activity_days = this.w;
            if (b2 != null) {
                b2.flags2 |= 4;
                TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                b2.business_greeting_message = tL_businessGreetingMessage;
                tL_businessGreetingMessage.shortcut_id = d.a;
                tL_businessGreetingMessage.recipients = this.c.f();
                b2.business_greeting_message.no_activity_days = this.w;
            }
        } else if (b2 != null) {
            b2.flags2 &= -5;
            b2.business_greeting_message = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessGreetingMessage, new ug(this, (byte) 29));
        getMessagesStorage().p2(b2, false);
    }

    public final void k0() {
        suc sucVar;
        if (this.f) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = b2.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        this.r = tL_businessGreetingMessage != null;
        this.w = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.no_activity_days : 7;
        this.s = tL_businessGreetingMessage != null ? tL_businessGreetingMessage.recipients.exclude_selected : true;
        u71 u71Var = this.c;
        if (u71Var != null) {
            u71Var.j(tL_businessGreetingMessage == null ? null : tL_businessGreetingMessage.recipients);
        }
        yuc yucVar = this.b;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
        g0(true);
        this.f = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            if (!this.r) {
                j0();
                return false;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131743281, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131752711, null);
            alertDialog$Builder.j(xo6.M0(2131754169, null), new wh5(this, b));
            alertDialog$Builder.g(xo6.M0(2131747142, null), new wh5(this, (byte) 1));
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
