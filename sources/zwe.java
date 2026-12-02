// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class zwe {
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
