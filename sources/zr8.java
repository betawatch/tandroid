// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zr8 extends e {
    public final long a;
    public owa b;
    public xb6 c;
    public pjc d;
    public bva e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public ya2 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr8(long j) {
        super(null);
        TLRPC.Chat chat = null;
        this.w = true;
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (M0 != null && M0.linked_monoforum_id != 0) {
            chat = getMessagesController().M0(Long.valueOf(M0.linked_monoforum_id));
        }
        long j2 = chat != null ? chat.send_paid_messages_stars : 0L;
        boolean z = M0 != null && M0.broadcast_messages_allowed;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().n4.c.f(), getMessagesController().n4.Q1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    public final void a0(boolean z) {
        boolean c0;
        if (this.e == null || this.w == (c0 = c0())) {
            return;
        }
        this.w = c0;
        this.e.a(c0, z);
    }

    public final String b0() {
        return fi6.a0(null, null, 2131746717, fc.K0(getMessagesController().n4.R1.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().n4.B3.i)) / 100.0d));
    }

    public final boolean c0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131746738, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 25));
        this.e = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        xyb.h(vxb.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        owa owaVar = new owa(context, this.resourceProvider);
        this.b = owaVar;
        int i = vxb.X5;
        xyb.h(i, getResourceProvider(), owaVar);
        xb6 xb6Var = new xb6(context, this, null, true, true);
        this.c = xb6Var;
        xb6Var.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), 0);
        xyb.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        byte b = 2;
        pjc pjcVar = new pjc(context, this.currentAccount, this.classGuid, false, new cr8(this, b), new yr8(this, b), null, this.resourceProvider);
        this.d = pjcVar;
        pjcVar.y1();
        frameLayout2.addView(this.d, x2f.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        if (tL_error != null) {
            this.e.b(false);
            m41.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().d4(updates.chats, false);
        getMessagesController().Z3(updates, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        ya2 ya2Var = this.s;
        if (ya2Var != null) {
            ya2Var.run(updatepaidmessagesprice.suggestions_allowed ? updatepaidmessagesprice.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    public final void e0() {
        if (this.e.y.f) {
            return;
        }
        if (!c0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
        ij7 messagesController = getMessagesController();
        long j = this.a;
        updatepaidmessagesprice.channel = messagesController.h1(j);
        boolean z = this.n;
        updatepaidmessagesprice.send_paid_messages_stars = z ? this.r : 0L;
        updatepaidmessagesprice.suggestions_allowed = z;
        getConnectionsManager().sendRequest(updatepaidmessagesprice, new zr7(this, updatepaidmessagesprice, (byte) 9));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (M0 != null) {
            boolean z2 = this.n;
            int i = M0.flags2;
            if (z2) {
                M0.flags2 = i | 65536;
                M0.broadcast_messages_allowed = true;
            } else {
                M0.flags2 = i & (-65537);
                M0.broadcast_messages_allowed = false;
            }
            getMessagesController().b4(M0, true);
            TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(M0.linked_monoforum_id));
            if (M02 != null) {
                boolean z3 = this.n;
                int i2 = M02.flags2;
                if (z3) {
                    M02.flags2 = i2 | TLObject.FLAG_14;
                    M02.send_paid_messages_stars = this.r;
                } else {
                    M02.flags2 = i2 & (-16385);
                    M02.send_paid_messages_stars = 0L;
                }
                getMessagesController().b4(M02, true);
            }
        }
        ya2 ya2Var = this.s;
        if (ya2Var != null) {
            ya2Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!c0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131748181, null);
            alertDialog$Builder.j(fi6.M0(2131754201, null), new yr8(this, b));
            alertDialog$Builder.g(fi6.M0(2131751365, null), new yr8(this, (byte) 1));
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        kjc kjcVar;
        super.onFragmentCreate();
        pjc pjcVar = this.d;
        if (pjcVar == null || (kjcVar = pjcVar.h3) == null) {
            return true;
        }
        kjcVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
