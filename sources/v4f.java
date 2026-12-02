// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
