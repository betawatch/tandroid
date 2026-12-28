// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z94 implements kaf, xo8 {
    public kaf a;
    public z94 b;

    @Override // kaf
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
        kaf kafVar = this.a;
        if (kafVar != null) {
            kafVar.a(j, j2, dt4Var, mediaFormat);
        }
    }

    public final void b() {
        z94 z94Var = this.b;
        if (z94Var != null) {
            z94Var.b();
        }
    }

    public final void c() {
        z94 z94Var = this.b;
        if (z94Var != null) {
            z94Var.c();
        }
    }

    @Override // xo8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (kaf) obj;
            return;
        }
        if (i == 8) {
            this.b = (z94) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            wte.g();
        }
    }
}
