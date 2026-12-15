// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class w3f {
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
                throw v4f.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw v4f.a();
            }
        } catch (v4f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static d3f b(Object obj, Object obj2) {
        d3f d3fVar = (d3f) ((gte) obj);
        z2f z2fVar = (z2f) d3fVar.d(5);
        z2fVar.a(d3fVar);
        gte gteVar = (gte) obj2;
        if (z2fVar.a.getClass().isInstance(gteVar)) {
            z2fVar.a((d3f) gteVar);
            return z2fVar.e();
        }
        gi6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
