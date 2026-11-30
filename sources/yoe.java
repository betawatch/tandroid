// default package

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yoe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static yoe d(byte... bArr) {
        bArr.getClass();
        npe npeVar = new npe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ubf.a(npeVar);
        } finally {
            try {
                npeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final yoe b(Class cls) {
        if (cls.isInstance(this)) {
            return (yoe) cls.cast(this);
        }
        throw new ooe(se4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
