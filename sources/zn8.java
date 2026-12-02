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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zn8 extends e {
    public final long a;
    public bsa b;
    public l86 c;
    public vec d;
    public oqa e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public ba2 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn8(long j) {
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
        long k = Utilities.k(z ? j2 : getMessagesController().l4.c.f(), getMessagesController().l4.Q1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    public final void Z(boolean z) {
        boolean b0;
        if (this.e == null || this.w == (b0 = b0())) {
            return;
        }
        this.w = b0;
        this.e.a(b0, z);
    }

    public final String a0() {
        return ue6.a0(null, null, 2131746789, bc.J0(getMessagesController().l4.R1.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().l4.B3.i)) / 100.0d));
    }

    public final boolean b0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    public final /* synthetic */ void c0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        if (tL_error != null) {
            this.e.b(false);
            p31.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().c4(updates.chats, false);
        getMessagesController().Y3(updates, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        ba2 ba2Var = this.s;
        if (ba2Var != null) {
            ba2Var.run(updatepaidmessagesprice.suggestions_allowed ? updatepaidmessagesprice.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ue6.M0(2131746810, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 25));
        this.e = this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cub.h(etb.a7, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        bsa bsaVar = new bsa(context, this.resourceProvider);
        this.b = bsaVar;
        int i = etb.d6;
        cub.h(i, getResourceProvider(), bsaVar);
        l86 l86Var = new l86(context, this, null, true, true);
        this.c = l86Var;
        l86Var.setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), 0);
        cub.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.d(0, null, false);
        vec vecVar = new vec(context, this.currentAccount, this.classGuid, false, new cn8(this, (byte) 1), new yn8(this, (byte) 2), null, this.resourceProvider);
        this.d = vecVar;
        vecVar.x1();
        frameLayout2.addView(this.d, vxe.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void d0() {
        if (this.e.y.f) {
            return;
        }
        if (!b0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
        fg7 messagesController = getMessagesController();
        long j = this.a;
        updatepaidmessagesprice.channel = messagesController.h1(j);
        boolean z = this.n;
        updatepaidmessagesprice.send_paid_messages_stars = z ? this.r : 0L;
        updatepaidmessagesprice.suggestions_allowed = z;
        getConnectionsManager().sendRequest(updatepaidmessagesprice, new bp7(this, updatepaidmessagesprice, (byte) 9));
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
            getMessagesController().a4(M0, true);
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
                getMessagesController().a4(M02, true);
            }
        }
        ba2 ba2Var = this.s;
        if (ba2Var != null) {
            ba2Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!b0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131743477, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131748213, null);
            alertDialog$Builder.j(ue6.M0(2131754201, null), new yn8(this, b));
            alertDialog$Builder.g(ue6.M0(2131751363, null), new yn8(this, (byte) 1));
            showDialog(hdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qec qecVar;
        super.onFragmentCreate();
        vec vecVar = this.d;
        if (vecVar == null || (qecVar = vecVar.g3) == null) {
            return true;
        }
        qecVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
