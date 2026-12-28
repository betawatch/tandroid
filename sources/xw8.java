// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xw8 implements l59 {
    public final /* synthetic */ byte a = 1;
    public final l59 b;
    public final yd3 c;

    public xw8(yd3 yd3Var, l59 l59Var) {
        this.c = yd3Var;
        this.b = l59Var;
    }

    @Override // m59
    public final Object get() {
        byte b = this.a;
        yd3 yd3Var = this.c;
        l59 l59Var = this.b;
        switch (b) {
            case 0:
                return new ww8((Context) yd3Var.b, (j8f) l59Var.get());
            default:
                return new hi9((dt) l59Var.get(), (hz2) yd3Var.b);
        }
    }

    public xw8(l59 l59Var, yd3 yd3Var) {
        this.b = l59Var;
        this.c = yd3Var;
    }
}
