// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vwe implements View.OnAttachStateChangeListener {
    public final /* synthetic */ es5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ uwe c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jhe e;
    public final /* synthetic */ lz7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public vwe(es5 es5Var, TL_wallet.walletTransaction[] wallettransactionArr, uwe uweVar, int i, jhe jheVar, lz7[] lz7VarArr, String[] strArr, boolean[] zArr) {
        this.a = es5Var;
        this.b = wallettransactionArr;
        this.c = uweVar;
        this.d = i;
        this.e = jheVar;
        this.f = lz7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        uwe uweVar = this.c;
        if (uweVar != null) {
            int i = this.d;
            e38.f(i).b(uweVar, e38.i4);
            e38.f(i).b(uweVar, e38.j4);
        }
        jhe jheVar = this.e;
        if (jheVar != null) {
            this.f[0].m(new yle(jheVar, this.h, this.n, (byte) 13));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        uwe uweVar = this.c;
        if (uweVar != null) {
            int i = this.d;
            e38.f(i).n(uweVar, e38.i4);
            e38.f(i).n(uweVar, e38.j4);
        }
    }
}
