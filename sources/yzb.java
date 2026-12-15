// default package

import android.graphics.Point;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yzb extends h3e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv7 b;

    public /* synthetic */ yzb(kv7 kv7Var, byte b) {
        this.a = b;
        this.b = kv7Var;
    }

    @Override // h3e
    public final void a() {
        switch (this.a) {
            case 1:
                ((ouc) this.b).w.invalidate();
                break;
        }
    }

    @Override // h3e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = bm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((p0c) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
