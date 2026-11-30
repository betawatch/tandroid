// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z64 implements ric, vj8 {
    public ric a;
    public z64 b;

    public final void a() {
        z64 z64Var = this.b;
        if (z64Var != null) {
            z64Var.a();
        }
    }

    @Override // ric
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        ric ricVar = this.a;
        if (ricVar != null) {
            ricVar.b(j, j2, np4Var, mediaFormat);
        }
    }

    public final void c() {
        z64 z64Var = this.b;
        if (z64Var != null) {
            z64Var.c();
        }
    }

    @Override // vj8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (ric) obj;
            return;
        }
        if (i == 8) {
            this.b = (z64) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            fhc.d();
        }
    }
}
