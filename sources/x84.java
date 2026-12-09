// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x84 implements lnc, mo8 {
    public lnc a;
    public x84 b;

    public final void a() {
        x84 x84Var = this.b;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // lnc
    public final void b(long j, long j2, ur4 ur4Var, MediaFormat mediaFormat) {
        lnc lncVar = this.a;
        if (lncVar != null) {
            lncVar.b(j, j2, ur4Var, mediaFormat);
        }
    }

    public final void c() {
        x84 x84Var = this.b;
        if (x84Var != null) {
            x84Var.c();
        }
    }

    @Override // mo8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (lnc) obj;
            return;
        }
        if (i == 8) {
            this.b = (x84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            ffc.d();
        }
    }
}
