// default package

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class z2i {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        inh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(k1i.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, xs4 xs4Var) {
        return list instanceof RandomAccess ? new o96(list, xs4Var) : new p96(list, xs4Var);
    }
}
