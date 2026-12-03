// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class ywe {
    public static final Object a(tn7 tn7Var, fp8 fp8Var, Serializable serializable) {
        tn7Var.getClass();
        fp8Var.getClass();
        Object obj = tn7Var.a.get(fp8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        return obj == null ? serializable : obj;
    }
}
