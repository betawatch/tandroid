// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zi0 extends wb3 {
    public long r;
    public int s;
    public byte w;

    @Override // wb3, o21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(wb3 wb3Var) {
        ByteBuffer byteBuffer;
        evh.f(!wb3Var.getFlag(TLObject.FLAG_30));
        evh.f(!wb3Var.hasSupplementalData());
        evh.f(!wb3Var.isEndOfStream());
        if (e()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = wb3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = wb3Var.e;
            if (wb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = wb3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = wb3Var.e;
        return true;
    }

    public final boolean e() {
        return this.s > 0;
    }
}
