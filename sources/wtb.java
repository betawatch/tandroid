// default package

import android.graphics.Point;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wtb extends gxd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ wtb(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // gxd
    public final void a() {
        switch (this.a) {
            case 1:
                ((noc) this.b).w.invalidate();
                break;
        }
    }

    @Override // gxd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = hl.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((nub) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
