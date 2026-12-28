// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zqh {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        ebh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(eph.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, gx4 gx4Var) {
        return list instanceof RandomAccess ? new bf6(list, gx4Var) : new cf6(list, gx4Var);
    }
}
