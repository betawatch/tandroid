// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class yve {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        qzd.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(ite.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, gt4 gt4Var) {
        return list instanceof RandomAccess ? new ea6(list, gt4Var) : new fa6(list, gt4Var);
    }
}
