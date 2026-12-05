// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yh0 extends rb3 {
    public long r;
    public int s;
    public byte w;

    @Override // rb3, v11
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(rb3 rb3Var) {
        ByteBuffer byteBuffer;
        q4f.f(!rb3Var.getFlag(TLObject.FLAG_30));
        q4f.f(!rb3Var.hasSupplementalData());
        q4f.f(!rb3Var.isEndOfStream());
        if (e()) {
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
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = rb3Var.e;
        return true;
    }

    public final boolean e() {
        return this.s > 0;
    }
}
