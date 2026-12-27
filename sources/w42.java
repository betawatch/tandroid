// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w42 implements p42, cge, dge {
    public final /* synthetic */ c52 a;

    public /* synthetic */ w42(c52 c52Var) {
        this.a = c52Var;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(zaeVar, view);
        return Boolean.TRUE;
    }

    @Override // p42
    public final float get() {
        c52 c52Var = this.a;
        float bottom = c52Var.O.getBottom();
        bq3 bq3Var = c52Var.R;
        if (bq3Var == null) {
            return bottom;
        }
        return Math.max(bottom, an.V1(bottom, ((bq3Var.getPaddingBottom() + (bq3Var.getPaddingTop() + bq3Var.getTop())) + bq3Var.getMetadata().g.a) - an.M(14.0f), bq3Var.getMetadata().c.a));
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((zae) obj, (View) obj2);
    }
}
