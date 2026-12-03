// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
