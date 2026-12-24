// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vd4 implements u0d, mx8 {
    public u0d a;
    public vd4 b;

    @Override // u0d
    public final void a(long j, long j2, ix4 ix4Var, MediaFormat mediaFormat) {
        u0d u0dVar = this.a;
        if (u0dVar != null) {
            u0dVar.a(j, j2, ix4Var, mediaFormat);
        }
    }

    public final void b() {
        vd4 vd4Var = this.b;
        if (vd4Var != null) {
            vd4Var.b();
        }
    }

    public final void c() {
        vd4 vd4Var = this.b;
        if (vd4Var != null) {
            vd4Var.c();
        }
    }

    @Override // mx8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (u0d) obj;
            return;
        }
        if (i == 8) {
            this.b = (vd4) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            w5c.o();
        }
    }
}
