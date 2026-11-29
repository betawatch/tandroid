// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yt0 extends plc {
    public final zt0[] a = new zt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ y99 c;
    public final /* synthetic */ au0 d;

    public yt0(au0 au0Var, Context context, y99 y99Var) {
        this.d = au0Var;
        this.b = context;
        this.c = y99Var;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        this.c.M(view);
    }

    @Override // plc
    public final View d(int i) {
        zt0[] zt0VarArr = this.a;
        if (zt0VarArr[i] == null) {
            zt0VarArr[i] = new zt0(this.d, this.b, i);
        }
        return zt0VarArr[i];
    }

    @Override // plc
    public final int e() {
        return this.a.length;
    }

    @Override // plc
    public final CharSequence g(int i) {
        return nd6.M0(i == 1 ? 2131744544 : i == 2 ? 2131744543 : 2131744545, null);
    }

    @Override // plc
    public final int h(int i) {
        return i;
    }
}
