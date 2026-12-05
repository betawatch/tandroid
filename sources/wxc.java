// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class wxc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ fk5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ vxc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ yjc e;
    public final /* synthetic */ xp7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public wxc(fk5 fk5Var, TL_wallet.walletTransaction[] wallettransactionArr, vxc vxcVar, int i, yjc yjcVar, xp7[] xp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = fk5Var;
        this.b = wallettransactionArr;
        this.c = vxcVar;
        this.d = i;
        this.e = yjcVar;
        this.f = xp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        vxc vxcVar = this.c;
        if (vxcVar != null) {
            int i = this.d;
            rt7.f(i).b(vxcVar, rt7.e4);
            rt7.f(i).b(vxcVar, rt7.f4);
        }
        yjc yjcVar = this.e;
        if (yjcVar != null) {
            this.f[0].n(new hyb((Object) yjcVar, (Object) this.h, (Object) this.n, (byte) 29));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        vxc vxcVar = this.c;
        if (vxcVar != null) {
            int i = this.d;
            rt7.f(i).n(vxcVar, rt7.e4);
            rt7.f(i).n(vxcVar, rt7.f4);
        }
    }
}
