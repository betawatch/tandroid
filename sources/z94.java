// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z94 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new z94());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        aa4 aa4Var = (aa4) view;
        aa4Var.n = (ege) zaeVar.H;
        aa4Var.r = zaeVar;
        aa4Var.b(zaeVar.A, false);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new aa4(context, bqdVar);
    }
}
