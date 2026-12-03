// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yh0 extends sb3 {
    public long r;
    public int s;
    public byte w;

    @Override // sb3, v11
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean h(sb3 sb3Var) {
        ByteBuffer byteBuffer;
        v2f.f(!sb3Var.getFlag(TLObject.FLAG_30));
        v2f.f(!sb3Var.hasSupplementalData());
        v2f.f(!sb3Var.isEndOfStream());
        if (i()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = sb3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = sb3Var.e;
            if (sb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = sb3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = sb3Var.e;
        return true;
    }

    public final boolean i() {
        return this.s > 0;
    }
}
