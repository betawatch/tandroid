// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class xt9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new xt9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((yt9) view).g((vl0) ykcVar.H, (wt9) ykcVar.I);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new yt9(i, k0cVar, context);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
