// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class vyc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ pl5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ uyc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ zkc e;
    public final /* synthetic */ lr7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public vyc(pl5 pl5Var, TL_wallet.walletTransaction[] wallettransactionArr, uyc uycVar, int i, zkc zkcVar, lr7[] lr7VarArr, String[] strArr, boolean[] zArr) {
        this.a = pl5Var;
        this.b = wallettransactionArr;
        this.c = uycVar;
        this.d = i;
        this.e = zkcVar;
        this.f = lr7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        uyc uycVar = this.c;
        if (uycVar != null) {
            int i = this.d;
            dv7.f(i).b(uycVar, dv7.e4);
            dv7.f(i).b(uycVar, dv7.f4);
        }
        zkc zkcVar = this.e;
        if (zkcVar != null) {
            this.f[0].n(new izb((Object) zkcVar, (Object) this.h, (Object) this.n, (byte) 29));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        uyc uycVar = this.c;
        if (uycVar != null) {
            int i = this.d;
            dv7.f(i).n(uycVar, dv7.e4);
            dv7.f(i).n(uycVar, dv7.f4);
        }
    }
}
