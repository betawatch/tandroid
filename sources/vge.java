// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class vge {
    public static ByteBuffer a(d78 d78Var) {
        ByteBuffer byteBuffer = d78Var.b;
        ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining() + 9);
        allocate.put((byte) ((d78Var.a << 3) | 2));
        int remaining = byteBuffer.remaining();
        alf.f(remaining > 0);
        int i = remaining;
        int i2 = 0;
        do {
            i2++;
            i >>= 7;
        } while (i != 0);
        ByteBuffer allocate2 = ByteBuffer.allocate(i2);
        alf.q(i2 < 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (byte) (remaining & j38.K1);
            remaining >>= 7;
            if (remaining != 0) {
                i4 |= 128;
            }
            allocate2.put((byte) i4);
        }
        allocate2.flip();
        allocate.put(allocate2);
        allocate.put(byteBuffer.duplicate());
        allocate.flip();
        return allocate;
    }
}
