// default package

import android.graphics.Point;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vvb extends jzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr7 b;

    public /* synthetic */ vvb(zr7 zr7Var, byte b) {
        this.a = b;
        this.b = zr7Var;
    }

    @Override // jzd
    public final void a() {
        switch (this.a) {
            case 1:
                ((pqc) this.b).w.invalidate();
                break;
        }
    }

    @Override // jzd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = ol.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((mwb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
