// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w84 implements anc, co8 {
    public anc a;
    public w84 b;

    public final void a() {
        w84 w84Var = this.b;
        if (w84Var != null) {
            w84Var.a();
        }
    }

    @Override // anc
    public final void b(long j, long j2, sr4 sr4Var, MediaFormat mediaFormat) {
        anc ancVar = this.a;
        if (ancVar != null) {
            ancVar.b(j, j2, sr4Var, mediaFormat);
        }
    }

    public final void c() {
        w84 w84Var = this.b;
        if (w84Var != null) {
            w84Var.c();
        }
    }

    @Override // co8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (anc) obj;
            return;
        }
        if (i == 8) {
            this.b = (w84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            odc.d();
        }
    }
}
