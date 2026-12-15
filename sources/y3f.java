// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class y3f {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw x4f.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw x4f.a();
            }
        } catch (x4f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static f3f b(Object obj, Object obj2) {
        f3f f3fVar = (f3f) ((ite) obj);
        b3f b3fVar = (b3f) f3fVar.d(5);
        b3fVar.a(f3fVar);
        ite iteVar = (ite) obj2;
        if (b3fVar.a.getClass().isInstance(iteVar)) {
            b3fVar.a((f3f) iteVar);
            return b3fVar.e();
        }
        hi6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
