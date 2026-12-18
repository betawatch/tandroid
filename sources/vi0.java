// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vi0 extends xd3 {
    public long r;
    public int s;
    public byte w;

    @Override // xd3, w21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean f(xd3 xd3Var) {
        ByteBuffer byteBuffer;
        nif.f(!xd3Var.getFlag(TLObject.FLAG_30));
        nif.f(!xd3Var.hasSupplementalData());
        nif.f(!xd3Var.isEndOfStream());
        if (g()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = xd3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = xd3Var.e;
            if (xd3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = xd3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = xd3Var.e;
        return true;
    }

    public final boolean g() {
        return this.s > 0;
    }
}
