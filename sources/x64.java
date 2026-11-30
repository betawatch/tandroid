// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x64 implements jhc, ni8 {
    public jhc a;
    public x64 b;

    public final void a() {
        x64 x64Var = this.b;
        if (x64Var != null) {
            x64Var.a();
        }
    }

    @Override // jhc
    public final void b(long j, long j2, ip4 ip4Var, MediaFormat mediaFormat) {
        jhc jhcVar = this.a;
        if (jhcVar != null) {
            jhcVar.b(j, j2, ip4Var, mediaFormat);
        }
    }

    public final void c() {
        x64 x64Var = this.b;
        if (x64Var != null) {
            x64Var.c();
        }
    }

    @Override // ni8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (jhc) obj;
            return;
        }
        if (i == 8) {
            this.b = (x64) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            wtb.o();
        }
    }
}
