// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class wyg {
    public static final Object a(mx7 mx7Var, x09 x09Var, Serializable serializable) {
        mx7Var.getClass();
        x09Var.getClass();
        Object obj = mx7Var.a.get(x09Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
