// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zt0 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new zt0());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        au0 au0Var = (au0) view;
        r7e r7eVar = (r7e) zaeVar.H;
        au0Var.a.setText(r7eVar.b);
        au0Var.b.setText(r7eVar.c);
        if (au0Var.c != z) {
            au0Var.invalidate();
        }
        au0Var.c = z;
        au0Var.setWillNotDraw(!z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new au0(context);
    }
}
