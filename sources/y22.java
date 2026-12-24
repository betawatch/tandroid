// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements r22, aqc, bqc {
    public final /* synthetic */ e32 a;

    public /* synthetic */ y22(e32 e32Var) {
        this.a = e32Var;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        this.a.d0(ykcVar, view);
        return Boolean.TRUE;
    }

    @Override // r22
    public final float get() {
        e32 e32Var = this.a;
        float bottom = e32Var.L.getBottom();
        rm3 rm3Var = e32Var.O;
        if (rm3Var == null) {
            return bottom;
        }
        return Math.max(bottom, bm.V1(bottom, ((rm3Var.getPaddingBottom() + (rm3Var.getPaddingTop() + rm3Var.getTop())) + rm3Var.getMetadata().g.a) - bm.M(14.0f), rm3Var.getMetadata().c.a));
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.d0((ykc) obj, (View) obj2);
    }
}
