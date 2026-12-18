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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wy8 extends e {
    public final long a;
    public q4b b;
    public gh6 c;
    public qsc d;
    public c3b e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public bc2 s;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy8(long j) {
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
        long k = Utilities.k(z ? j2 : getMessagesController().q4.c.f(), getMessagesController().q4.R1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131746702, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 26));
        this.e = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        m7c.h(j6c.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        q4b q4bVar = new q4b(context, this.resourceProvider);
        this.b = q4bVar;
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), q4bVar);
        gh6 gh6Var = new gh6(context, this, null, true, true);
        this.c = gh6Var;
        gh6Var.setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), 0);
        m7c.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.e(0, null, false);
        byte b = 2;
        qsc qscVar = new qsc(context, this.currentAccount, this.classGuid, false, new zx8(this, b), new vy8(this, b), null, this.resourceProvider);
        this.d = qscVar;
        qscVar.y1();
        frameLayout2.addView(this.d, zdf.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void g0(boolean z) {
        boolean i0;
        if (this.e == null || this.w == (i0 = i0())) {
            return;
        }
        this.w = i0;
        this.e.a(i0, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.d;
    }

    public final String h0() {
        return on6.a0(null, null, 2131746681, fc.R0(getMessagesController().q4.S1.f()), String.valueOf(((int) (((this.r * (r0 / 1000.0f)) / 1000.0d) * getMessagesController().q4.C3.i)) / 100.0d));
    }

    public final boolean i0() {
        return (this.r == this.h && this.n == this.f) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !i0();
    }

    public final /* synthetic */ void j0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        if (tL_error != null) {
            this.e.b(false);
            d51.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().d4(updates.chats, false);
        getMessagesController().Z3(updates, false);
        if (this.isFinished || this.finishing) {
            return;
        }
        bc2 bc2Var = this.s;
        if (bc2Var != null) {
            bc2Var.run(updatepaidmessagesprice.suggestions_allowed ? updatepaidmessagesprice.send_paid_messages_stars : -1L);
        }
        finishFragment();
    }

    public final void k0() {
        if (this.e.y.f) {
            return;
        }
        if (!i0()) {
            finishFragment();
            return;
        }
        this.e.b(true);
        TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
        ep7 messagesController = getMessagesController();
        long j = this.a;
        updatepaidmessagesprice.channel = messagesController.h1(j);
        boolean z = this.n;
        updatepaidmessagesprice.send_paid_messages_stars = z ? this.r : 0L;
        updatepaidmessagesprice.suggestions_allowed = z;
        getConnectionsManager().sendRequest(updatepaidmessagesprice, new ym7(this, updatepaidmessagesprice, (byte) 10));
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
        bc2 bc2Var = this.s;
        if (bc2Var != null) {
            bc2Var.run(this.n ? this.r : -1L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131743357, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131748145, null);
            alertDialog$Builder.j(on6.M0(2131754201, null), new vy8(this, b));
            alertDialog$Builder.g(on6.M0(2131751365, null), new vy8(this, (byte) 1));
            showDialog(eeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ksc kscVar;
        super.onFragmentCreate();
        qsc qscVar = this.d;
        if (qscVar == null || (kscVar = qscVar.k3) == null) {
            return true;
        }
        kscVar.O(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
