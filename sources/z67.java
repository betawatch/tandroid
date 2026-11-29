// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z67 extends plc {
    public final /* synthetic */ Context a;
    public final /* synthetic */ t77 b;

    public z67(t77 t77Var, Context context) {
        this.b = t77Var;
        this.a = context;
    }

    @Override // plc
    public final View d(int i) {
        return new n77(this.b, this.a, i);
    }

    @Override // plc
    public final int e() {
        return this.b.e.a.size();
    }

    @Override // plc
    public final int h(int i) {
        return ((q77) this.b.e.a.get(i)).a;
    }
}
