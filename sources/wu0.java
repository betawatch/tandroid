// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wu0 extends FrameLayout {
    public final int a;
    public final ArrayList b;
    public final qsc c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final rt0 n;
    public final /* synthetic */ xu0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu0(xu0 xu0Var, Context context, int i) {
        super(context);
        int i2;
        f6c f6cVar;
        b95 b95Var;
        this.r = xu0Var;
        this.b = new ArrayList();
        this.d = "";
        this.n = new rt0(this, (byte) 1);
        this.a = i;
        setClipChildren(false);
        setClipToPadding(false);
        i2 = ((e) xu0Var).currentAccount;
        int classGuid = xu0Var.getClassGuid();
        c cVar = new c(this, (byte) 18);
        xh0 xh0Var = new xh0(this, (byte) 13);
        f6cVar = ((e) xu0Var).resourceProvider;
        qsc qscVar = new qsc(context, i2, classGuid, true, cVar, xh0Var, null, f6cVar);
        this.c = qscVar;
        qscVar.z1(cm.M(12.0f), cm.M(16.0f), false);
        qscVar.k3.r = false;
        qscVar.setCaptureSectionsDecoratorAllowed(true);
        qscVar.setClipToPadding(false);
        qscVar.setOverScrollMode(0);
        addView(qscVar, zdf.c(-1.0f, -1));
        b95Var = ((e) xu0Var).glassEngine;
        b95Var.b(qscVar);
        qscVar.l(new x(this, (byte) 8));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        xu0 xu0Var = this.r;
        if (xu0Var.S || this.e || this.f || this.h) {
            return;
        }
        this.e = true;
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        int i4 = this.a;
        tL_payments_getStarsTransactions.inbound = i4 == 1;
        tL_payments_getStarsTransactions.outbound = i4 == 2;
        i = ((e) xu0Var).currentAccount;
        tL_payments_getStarsTransactions.peer = ep7.s1(i).j1(xu0Var.b);
        String str = this.d;
        tL_payments_getStarsTransactions.offset = str;
        tL_payments_getStarsTransactions.limit = 20;
        this.c.k3.O(false);
        i2 = ((e) xu0Var).currentAccount;
        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tL_payments_getStarsTransactions, new lm(this, str, (byte) 6));
        i3 = ((e) xu0Var).currentAccount;
        ConnectionsManager.getInstance(i3).bindRequestToGuid(sendRequest, xu0Var.getClassGuid());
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
