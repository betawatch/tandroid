// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wt0 extends ooc {
    public final xt0[] a = new xt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ qc9 c;
    public final /* synthetic */ yt0 d;

    public wt0(yt0 yt0Var, Context context, qc9 qc9Var) {
        this.d = yt0Var;
        this.b = context;
        this.c = qc9Var;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override // ooc
    public final View d(int i) {
        xt0[] xt0VarArr = this.a;
        if (xt0VarArr[i] == null) {
            xt0VarArr[i] = new xt0(this.d, this.b, i);
        }
        return xt0VarArr[i];
    }

    @Override // ooc
    public final int e() {
        return this.a.length;
    }

    @Override // ooc
    public final CharSequence g(int i) {
        return pf6.M0(i == 1 ? 2131744562 : i == 2 ? 2131744561 : 2131744563, null);
    }

    @Override // ooc
    public final int h(int i) {
        return i;
    }
}
