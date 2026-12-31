// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z74 implements jmf, vl8 {
    public jmf a;
    public z74 b;

    @Override // jmf
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        jmf jmfVar = this.a;
        if (jmfVar != null) {
            jmfVar.a(j, j2, qq4Var, mediaFormat);
        }
    }

    public final void b() {
        z74 z74Var = this.b;
        if (z74Var != null) {
            z74Var.b();
        }
    }

    public final void c() {
        z74 z74Var = this.b;
        if (z74Var != null) {
            z74Var.c();
        }
    }

    @Override // vl8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (jmf) obj;
            return;
        }
        if (i == 8) {
            this.b = (z74) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            v8f.e();
        }
    }
}
