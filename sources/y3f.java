// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class y3f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        s7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(f1f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, cw4 cw4Var) {
        return list instanceof RandomAccess ? new we6(list, cw4Var) : new xe6(list, cw4Var);
    }
}
