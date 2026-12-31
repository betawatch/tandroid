// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class w2i {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        knh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(h1i.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, ru4 ru4Var) {
        return list instanceof RandomAccess ? new rb6(list, ru4Var) : new sb6(list, ru4Var);
    }
}
