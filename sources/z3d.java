// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class z3d implements View.OnAttachStateChangeListener {
    public final /* synthetic */ zm5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ y3d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ vpc e;
    public final /* synthetic */ ct7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public z3d(zm5 zm5Var, TL_wallet.walletTransaction[] wallettransactionArr, y3d y3dVar, int i, vpc vpcVar, ct7[] ct7VarArr, String[] strArr, boolean[] zArr) {
        this.a = zm5Var;
        this.b = wallettransactionArr;
        this.c = y3dVar;
        this.d = i;
        this.e = vpcVar;
        this.f = ct7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        y3d y3dVar = this.c;
        if (y3dVar != null) {
            int i = this.d;
            xw7.f(i).b(y3dVar, xw7.h4);
            xw7.f(i).b(y3dVar, xw7.i4);
        }
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            this.f[0].n(new ptc(vpcVar, this.h, this.n, (byte) 12));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        y3d y3dVar = this.c;
        if (y3dVar != null) {
            int i = this.d;
            xw7.f(i).n(y3dVar, xw7.h4);
            xw7.f(i).n(y3dVar, xw7.i4);
        }
    }
}
