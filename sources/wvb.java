// default package

import android.graphics.Point;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wvb extends kzd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;

    public /* synthetic */ wvb(as7 as7Var, byte b) {
        this.a = b;
        this.b = as7Var;
    }

    @Override // kzd
    public final void a() {
        switch (this.a) {
            case 1:
                ((qqc) this.b).w.invalidate();
                break;
        }
    }

    @Override // kzd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = ol.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((nwb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
