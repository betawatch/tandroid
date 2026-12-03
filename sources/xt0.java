// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xt0 extends ooc {
    public final yt0[] a = new yt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ qc9 c;
    public final /* synthetic */ zt0 d;

    public xt0(zt0 zt0Var, Context context, qc9 qc9Var) {
        this.d = zt0Var;
        this.b = context;
        this.c = qc9Var;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override // ooc
    public final View d(int i) {
        yt0[] yt0VarArr = this.a;
        if (yt0VarArr[i] == null) {
            yt0VarArr[i] = new yt0(this.d, this.b, i);
        }
        return yt0VarArr[i];
    }

    @Override // ooc
    public final int e() {
        return this.a.length;
    }

    @Override // ooc
    public final CharSequence g(int i) {
        return qf6.M0(i == 1 ? 2131744560 : i == 2 ? 2131744559 : 2131744561, null);
    }

    @Override // ooc
    public final int h(int i) {
        return i;
    }
}
