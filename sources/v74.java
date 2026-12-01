// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v74 implements wjc, zk8 {
    public wjc a;
    public v74 b;

    public final void a() {
        v74 v74Var = this.b;
        if (v74Var != null) {
            v74Var.a();
        }
    }

    @Override // wjc
    public final void b(long j, long j2, kq4 kq4Var, MediaFormat mediaFormat) {
        wjc wjcVar = this.a;
        if (wjcVar != null) {
            wjcVar.b(j, j2, kq4Var, mediaFormat);
        }
    }

    public final void c() {
        v74 v74Var = this.b;
        if (v74Var != null) {
            v74Var.c();
        }
    }

    @Override // zk8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (wjc) obj;
            return;
        }
        if (i == 8) {
            this.b = (v74) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            kic.d();
        }
    }
}
