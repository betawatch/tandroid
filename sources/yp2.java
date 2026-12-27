// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yp2 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new yp2());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        view.requestLayout();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        zp2 zp2Var = new zp2(context, bqdVar, (byte) 0);
        zp2Var.setIsSingleCell(true);
        zp2Var.setViewType(35);
        return zp2Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
