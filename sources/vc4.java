// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vc4 extends wc4 {
    public final fa7 Z;
    public final LogSessionId a0;
    public boolean b0;

    public vc4(fa7 fa7Var, fl2 fl2Var, kz kzVar, LogSessionId logSessionId) {
        super(1, fl2Var, kzVar);
        this.Z = fa7Var;
        this.a0 = logSessionId;
    }

    @Override // wc4
    public final boolean L() {
        se3 b = this.O.b();
        if (b != null) {
            if (!this.b0) {
                if (this.P.e()) {
                    ByteBuffer byteBuffer = b.c;
                    byteBuffer.getClass();
                    byteBuffer.limit(0);
                    b.addFlag(4);
                    this.Q = this.O.g();
                    return false;
                }
                ByteBuffer d = this.P.d();
                if (d != null) {
                    b.b(d.limit());
                    b.c.put(d).flip();
                    qf3 qf3Var = this.P;
                    MediaCodec.BufferInfo bufferInfo = qf3Var.g(false) ? qf3Var.a : null;
                    bufferInfo.getClass();
                    b.e = bufferInfo.presentationTimeUs;
                    b.setFlags(bufferInfo.flags);
                    this.P.j();
                    this.b0 = true;
                }
            }
            if (this.O.g()) {
                this.b0 = false;
                return true;
            }
        }
        return false;
    }

    @Override // wc4
    public final void M(bx4 bx4Var) {
        v2h.f(!U(bx4Var));
        LogSessionId logSessionId = this.a0;
        fa7 fa7Var = this.Z;
        qf3 b = ((om0) fa7Var.b).b(te.d(bx4Var), bx4Var, null, false, logSessionId);
        fa7Var.c = b.c();
        this.P = b;
    }

    @Override // wc4
    public final boolean U(bx4 bx4Var) {
        return Objects.equals(bx4Var.t, "audio/raw") && ufe.P(bx4Var.Q);
    }

    @Override // nj0
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
