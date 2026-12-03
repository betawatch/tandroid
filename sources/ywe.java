// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
