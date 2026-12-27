// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wc4 extends xc4 {
    public final ta7 Z;
    public final LogSessionId a0;
    public boolean b0;

    public wc4(ta7 ta7Var, gl2 gl2Var, kz kzVar, LogSessionId logSessionId) {
        super(1, gl2Var, kzVar);
        this.Z = ta7Var;
        this.a0 = logSessionId;
    }

    @Override // xc4
    public final boolean L() {
        te3 b = this.O.b();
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
                    rf3 rf3Var = this.P;
                    MediaCodec.BufferInfo bufferInfo = rf3Var.g(false) ? rf3Var.a : null;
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

    @Override // xc4
    public final void M(cx4 cx4Var) {
        i4h.f(!U(cx4Var));
        LogSessionId logSessionId = this.a0;
        ta7 ta7Var = this.Z;
        rf3 b = ((om0) ta7Var.b).b(te.d(cx4Var), cx4Var, null, false, logSessionId);
        ta7Var.c = b.c();
        this.P = b;
    }

    @Override // xc4
    public final boolean U(cx4 cx4Var) {
        return Objects.equals(cx4Var.t, "audio/raw") && ghe.P(cx4Var.Q);
    }

    @Override // nj0
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
