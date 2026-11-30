// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class yp9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new yp9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ((aq9) view).d((mk0) accVar.H, (xp9) accVar.I, accVar.s);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        aq9 aq9Var = new aq9(context, trbVar);
        aq9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        return aq9Var;
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
