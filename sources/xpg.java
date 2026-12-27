// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xpg implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static xpg d(byte... bArr) {
        bArr.getClass();
        mqg mqgVar = new mqg(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return weh.a(mqgVar);
        } finally {
            try {
                mqgVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final xpg b(Class cls) {
        if (cls.isInstance(this)) {
            return (xpg) cls.cast(this);
        }
        throw new npg(cz6.o("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
