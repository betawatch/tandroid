// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x42 implements q42, ohe, phe {
    public final /* synthetic */ d52 a;

    public /* synthetic */ x42(d52 d52Var) {
        this.a = d52Var;
    }

    @Override // phe
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(lceVar, view);
        return Boolean.TRUE;
    }

    @Override // q42
    public final float get() {
        d52 d52Var = this.a;
        float bottom = d52Var.O.getBottom();
        cq3 cq3Var = d52Var.R;
        if (cq3Var == null) {
            return bottom;
        }
        return Math.max(bottom, an.V1(bottom, ((cq3Var.getPaddingBottom() + (cq3Var.getPaddingTop() + cq3Var.getTop())) + cq3Var.getMetadata().g.a) - an.M(14.0f), cq3Var.getMetadata().c.a));
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((lce) obj, (View) obj2);
    }
}
