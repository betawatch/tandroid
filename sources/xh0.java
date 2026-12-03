// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xh0 extends rb3 {
    public long r;
    public int s;
    public byte w;

    @Override // rb3, u11
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean h(rb3 rb3Var) {
        ByteBuffer byteBuffer;
        v2f.f(!rb3Var.getFlag(TLObject.FLAG_30));
        v2f.f(!rb3Var.hasSupplementalData());
        v2f.f(!rb3Var.isEndOfStream());
        if (i()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = rb3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = rb3Var.e;
            if (rb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = rb3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = rb3Var.e;
        return true;
    }

    public final boolean i() {
        return this.s > 0;
    }
}
