// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vj0 extends ze3 {
    public long r;
    public int s;
    public byte w;

    @Override // ze3, u31
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(ze3 ze3Var) {
        ByteBuffer byteBuffer;
        tjf.f(!ze3Var.getFlag(TLObject.FLAG_30));
        tjf.f(!ze3Var.hasSupplementalData());
        tjf.f(!ze3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ze3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ze3Var.e;
            if (ze3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ze3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ze3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
