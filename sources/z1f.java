// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class z1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        s5e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(jze.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, pv4 pv4Var) {
        return list instanceof RandomAccess ? new zd6(list, pv4Var) : new ae6(list, pv4Var);
    }
}
