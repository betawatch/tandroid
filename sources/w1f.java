// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class w1f {
    public final ch7 a(eh7 eh7Var) {
        ByteBuffer byteBuffer = eh7Var.c;
        byteBuffer.getClass();
        yye.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(eh7Var, byteBuffer);
    }

    public abstract ch7 b(eh7 eh7Var, ByteBuffer byteBuffer);
}
