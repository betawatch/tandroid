// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y0a extends bh0 {
    public int d;

    @Override // bh0
    public final void b(ByteBuffer byteBuffer) {
        this.d = k1f.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && y0a.class == obj.getClass() && this.d == ((y0a) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
