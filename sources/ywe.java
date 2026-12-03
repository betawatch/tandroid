// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ywe {
    public static final Object a(sn7 sn7Var, ep8 ep8Var, Serializable serializable) {
        sn7Var.getClass();
        ep8Var.getClass();
        Object obj = sn7Var.a.get(ep8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
