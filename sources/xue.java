// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class xue {
    public static final Object a(dm7 dm7Var, kn8 kn8Var, Serializable serializable) {
        dm7Var.getClass();
        kn8Var.getClass();
        Object obj = dm7Var.a.get(kn8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
