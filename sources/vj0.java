// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vj0 extends bf3 {
    public long r;
    public int s;
    public byte w;

    @Override // bf3, w31
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(bf3 bf3Var) {
        ByteBuffer byteBuffer;
        alf.f(!bf3Var.getFlag(TLObject.FLAG_30));
        alf.f(!bf3Var.hasSupplementalData());
        alf.f(!bf3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = bf3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = bf3Var.e;
            if (bf3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = bf3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = bf3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
