// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
