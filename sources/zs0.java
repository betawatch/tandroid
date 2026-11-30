// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zs0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final hcc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final oz n;
    public final /* synthetic */ at0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs0(at0 at0Var, Context context, int i) {
        super(context);
        int i2;
        kqb kqbVar;
        sz4 sz4Var;
        this.r = at0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new oz(this, (byte) 29);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) at0Var).currentAccount;
        int classGuid = at0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        tg0 tg0Var = new tg0(this, (byte) 12);
        kqbVar = ((e) at0Var).resourceProvider;
        hcc hccVar = new hcc(context, i2, classGuid, true, cVar, tg0Var, null, kqbVar);
        this.c = hccVar;
        hccVar.v1(gl.M(12.0f), gl.M(16.0f), false);
        hccVar.g3.r = false;
        hccVar.setCaptureSectionsDecoratorAllowed(true);
        hccVar.setClipToPadding(false);
        hccVar.setOverScrollMode(0);
        addView(hccVar, que.c(-1.0f, -1));
        sz4Var = ((e) at0Var).glassEngine;
        sz4Var.b(hccVar);
        hccVar.j(new y(this, (byte) 8));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        at0 at0Var = this.r;
        if (at0Var.P || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        int i4 = this.a;
        tL_payments_getStarsTransactions.inbound = i4 == 1;
        tL_payments_getStarsTransactions.outbound = i4 == 2;
        i = ((e) at0Var).currentAccount;
        tL_payments_getStarsTransactions.peer = ce7.s1(i).j1(at0Var.b);
        String str = this.d;
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 20;
        this.c.g3.O(false);
        i2 = ((e) at0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new pl(this, str, (byte) 6));
        i3 = ((e) at0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, at0Var.getClassGuid());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(this.n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.n);
        super.onDetachedFromWindow();
    }
}
