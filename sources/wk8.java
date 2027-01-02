// default package

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wk8 implements Comparator {
    public final /* synthetic */ el8 a;

    public wk8(el8 el8Var) {
        this.a = el8Var;
    }

    public final int a(dl8 dl8Var) {
        aoc aocVar = this.a.r1;
        int size = aocVar.answers.size();
        for (int i = 0; i < size; i++) {
            if (Arrays.equals(aocVar.answers.get(i).option, dl8Var.d)) {
                return i;
            }
        }
        return 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a = a((dl8) obj);
        int a2 = a((dl8) obj2);
        if (a > a2) {
            return 1;
        }
        return a < a2 ? -1 : 0;
    }
}
