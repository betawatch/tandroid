// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class y9f {
    public final hm7 a(jm7 jm7Var) {
        ByteBuffer byteBuffer = jm7Var.c;
        byteBuffer.getClass();
        a7f.f(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(jm7Var, byteBuffer);
    }

    public abstract hm7 b(jm7 jm7Var, ByteBuffer byteBuffer);
}
