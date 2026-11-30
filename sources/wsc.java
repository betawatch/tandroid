// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class wsc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ah5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ vsc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ zec e;
    public final /* synthetic */ um7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public wsc(ah5 ah5Var, TL_wallet.walletTransaction[] wallettransactionArr, vsc vscVar, int i, zec zecVar, um7[] um7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ah5Var;
        this.b = wallettransactionArr;
        this.c = vscVar;
        this.d = i;
        this.e = zecVar;
        this.f = um7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        vsc vscVar = this.c;
        if (vscVar != null) {
            int i = this.d;
            ep7.f(i).b(vscVar, ep7.d4);
            ep7.f(i).b(vscVar, ep7.e4);
        }
        zec zecVar = this.e;
        if (zecVar != null) {
            this.f[0].n(new nvb((Object) zecVar, (Object) this.h, (Object) this.n, (byte) 27));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        vsc vscVar = this.c;
        if (vscVar != null) {
            int i = this.d;
            ep7.f(i).n(vscVar, ep7.d4);
            ep7.f(i).n(vscVar, ep7.e4);
        }
    }
}
