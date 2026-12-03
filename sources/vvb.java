// default package

import android.graphics.Point;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vvb extends jzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;

    public /* synthetic */ vvb(as7 as7Var, byte b) {
        this.a = b;
        this.b = as7Var;
    }

    @Override // jzd
    public final void a() {
        switch (this.a) {
            case 1:
                ((qqc) this.b).w.invalidate();
                break;
        }
    }

    @Override // jzd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = pl.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((mwb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
