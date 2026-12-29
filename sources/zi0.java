// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zi0 extends xb3 {
    public long r;
    public int s;
    public byte w;

    @Override // xb3, p21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(xb3 xb3Var) {
        ByteBuffer byteBuffer;
        wyh.f(!xb3Var.getFlag(TLObject.FLAG_30));
        wyh.f(!xb3Var.hasSupplementalData());
        wyh.f(!xb3Var.isEndOfStream());
        if (e()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = xb3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = xb3Var.e;
            if (xb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = xb3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = xb3Var.e;
        return true;
    }

    public final boolean e() {
        return this.s > 0;
    }
}
