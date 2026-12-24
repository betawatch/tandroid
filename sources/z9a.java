// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z9a extends ni0 {
    public int d;

    @Override // ni0
    public final void b(ByteBuffer byteBuffer) {
        this.d = qef.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && z9a.class == obj.getClass() && this.d == ((z9a) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
