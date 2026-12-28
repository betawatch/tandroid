// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z22 implements s22, b8f, c8f {
    public final /* synthetic */ f32 a;

    public /* synthetic */ z22(f32 f32Var) {
        this.a = f32Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        this.a.e0(d3fVar, view);
        return Boolean.TRUE;
    }

    @Override // s22
    public final float get() {
        f32 f32Var = this.a;
        float bottom = f32Var.O.getBottom();
        cn3 cn3Var = f32Var.R;
        if (cn3Var == null) {
            return bottom;
        }
        return Math.max(bottom, nm.V1(bottom, ((cn3Var.getPaddingBottom() + (cn3Var.getPaddingTop() + cn3Var.getTop())) + cn3Var.getMetadata().g.a) - nm.M(14.0f), cn3Var.getMetadata().c.a));
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.e0((d3f) obj, (View) obj2);
    }
}
