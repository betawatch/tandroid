// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vr8 extends e {
    public final long a;
    public eva b;
    public fc6 c;
    public t4f d;
    public pta e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public sa2 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr8(long j) {
        super(null);
        tub tubVar = null;
        this.w = true;
        this.a = j;
        tub O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null && O0.linked_monoforum_id != 0) {
            tubVar = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
        }
        long j2 = tubVar != null ? tubVar.send_paid_messages_stars : 0L;
        boolean z = O0 != null && O0.broadcast_messages_allowed;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().r4.c.f(), getMessagesController().r4.X1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131746660, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 27));
        this.e = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cke.h(aje.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        eva evaVar = new eva(context, this.resourceProvider);
        this.b = evaVar;
        int i = aje.X5;
        cke.h(i, getResourceProvider(), evaVar);
        fc6 fc6Var = new fc6(context, this, null, true, true);
        this.c = fc6Var;
        fc6Var.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), 0);
        cke.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        byte b = 2;
        t4f t4fVar = new t4f(context, this.currentAccount, this.classGuid, false, new xq8(this, b), new ur8(this, b), null, this.resourceProvider);
        this.d = t4fVar;
        t4fVar.z1();
        frameLayout2.addView(this.d, nqh.e(-1, -1, 51));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final void h0(boolean z) {
        boolean j0;
        if (this.e == null || this.w == (j0 = j0())) {
            return;
        }
        this.w = j0;
        this.e.a(j0, z);
    }

    public final String i0() {
        return ki6.a0(null, null, 2131746639, dc.R0(getMessagesController().r4.Y1.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().r4.I3.i)) / 100.0d));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !j0();
    }

    public final boolean j0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    public final /* synthetic */ void k0(TLRPC.TL_error tL_error, TLObject tLObject, dsd dsdVar) {
        if (tL_error != null) {
            this.e.b(false);
            u41.e0(tL_error);
            return;
        }
        ezc ezcVar = (ezc) tLObject;
        getMessagesController().j4(ezcVar.chats, false);
        getMessagesController().f4(ezcVar, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        sa2 sa2Var = this.s;
        if (sa2Var != null) {
            sa2Var.run(dsdVar.broadcast_messages_allowed ? dsdVar.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    public final void l0() {
        if (this.e.y.f) {
            return;
        }
        if (!j0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        dsd dsdVar = new dsd();
        gj7 messagesController = getMessagesController();
        long j = this.a;
        dsdVar.channel = messagesController.j1(j);
        boolean z = this.n;
        dsdVar.send_paid_messages_stars = z ? this.r : 0L;
        dsdVar.broadcast_messages_allowed = z;
        getConnectionsManager().sendRequest(dsdVar, new eh7(this, dsdVar, (byte) 11));
        tub O0 = getMessagesController().O0(Long.valueOf(j));
        if (O0 != null) {
            boolean z2 = this.n;
            int i = O0.flags2;
            if (z2) {
                O0.flags2 = i | 65536;
                O0.broadcast_messages_allowed = true;
            } else {
                O0.flags2 = i & (-65537);
                O0.broadcast_messages_allowed = false;
            }
            getMessagesController().h4(O0, true);
            tub O02 = getMessagesController().O0(Long.valueOf(O0.linked_monoforum_id));
            if (O02 != null) {
                boolean z3 = this.n;
                int i2 = O02.flags2;
                if (z3) {
                    O02.flags2 = i2 | TLObject.FLAG_14;
                    O02.send_paid_messages_stars = this.r;
                } else {
                    O02.flags2 = i2 & (-16385);
                    O02.send_paid_messages_stars = 0L;
                }
                getMessagesController().h4(O02, true);
            }
        }
        sa2 sa2Var = this.s;
        if (sa2Var != null) {
            sa2Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!j0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131748104, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new ur8(this, b));
            alertDialog$Builder.g(ki6.M0(2131751329, null), new ur8(this, (byte) 1));
            showDialog(zeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        o4f o4fVar;
        super.onFragmentCreate();
        t4f t4fVar = this.d;
        if (t4fVar == null || (o4fVar = t4fVar.j3) == null) {
            return true;
        }
        o4fVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
