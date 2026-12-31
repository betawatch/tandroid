// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w12 implements p12, wjf, xjf {
    public final /* synthetic */ c22 a;

    public /* synthetic */ w12(c22 c22Var) {
        this.a = c22Var;
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(affVar, view);
        return Boolean.TRUE;
    }

    @Override // p12
    public final float get() {
        c22 c22Var = this.a;
        float bottom = c22Var.O.getBottom();
        ml3 ml3Var = c22Var.R;
        if (ml3Var == null) {
            return bottom;
        }
        return Math.max(bottom, pm.V1(bottom, ((ml3Var.getPaddingBottom() + (ml3Var.getPaddingTop() + ml3Var.getTop())) + ml3Var.getMetadata().g.a) - pm.M(14.0f), ml3Var.getMetadata().c.a));
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((aff) obj, (View) obj2);
    }
}
