// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wyg {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        l4g.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(lwg.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, f15 f15Var) {
        return list instanceof RandomAccess ? new el6(list, f15Var) : new fl6(list, f15Var);
    }
}
