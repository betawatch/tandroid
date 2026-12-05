// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xt0 extends dqc {
    public final yt0[] a = new yt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ wd9 c;
    public final /* synthetic */ zt0 d;

    public xt0(zt0 zt0Var, Context context, wd9 wd9Var) {
        this.d = zt0Var;
        this.b = context;
        this.c = wd9Var;
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override // dqc
    public final View d(int i) {
        yt0[] yt0VarArr = this.a;
        if (yt0VarArr[i] == null) {
            yt0VarArr[i] = new yt0(this.d, this.b, i);
        }
        return yt0VarArr[i];
    }

    @Override // dqc
    public final int e() {
        return this.a.length;
    }

    @Override // dqc
    public final CharSequence g(int i) {
        return ag6.M0(i == 1 ? 2131744517 : i == 2 ? 2131744516 : 2131744518, null);
    }

    @Override // dqc
    public final int h(int i) {
        return i;
    }
}
