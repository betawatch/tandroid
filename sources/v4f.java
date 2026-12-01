// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class v4f {
    public final gj7 a(ij7 ij7Var) {
        ByteBuffer byteBuffer = ij7Var.c;
        byteBuffer.getClass();
        y1f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ij7Var, byteBuffer);
    }

    public abstract gj7 b(ij7 ij7Var, ByteBuffer byteBuffer);
}
