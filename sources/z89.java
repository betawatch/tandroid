// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z89 implements elc, flc {
    public final /* synthetic */ e99 a;

    public /* synthetic */ z89(e99 e99Var) {
        this.a = e99Var;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((sgc) obj, (View) obj2);
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (sgcVar.a == 16) {
            Object obj = sgcVar.H;
            if (!(obj instanceof h99) || !((h99) obj).g) {
                this.a.i0(sgcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
