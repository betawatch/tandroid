// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v91 implements nic, oic, kw7 {
    public final /* synthetic */ ia1 a;

    public /* synthetic */ v91(ia1 ia1Var) {
        this.a = ia1Var;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = becVar.H;
        if (obj instanceof fa1) {
            this.a.a0(((fa1) obj).c, (ea1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((bec) obj, (View) obj2);
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        return this.a.onInsetsInternal(view, d9dVar);
    }
}
