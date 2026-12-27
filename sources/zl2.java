// default package

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zl2 {
    public final LinkedHashMap a;

    public zl2(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public final void a(yl2 yl2Var) {
        long[] jArr = yl2Var.e;
        if (jArr.length > 0) {
            Long valueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.a;
            if (linkedHashMap.containsKey(valueOf)) {
                return;
            }
            linkedHashMap.put(Long.valueOf(yl2Var.e[0]), yl2Var);
        }
    }

    public final yl2 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (yl2 yl2Var : this.a.values()) {
            arrayList.add(yl2Var.b);
            arrayList2.add(yl2Var.c);
            arrayList3.add(yl2Var.d);
            arrayList4.add(yl2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        v2h.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i));
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new yl2(iArr3, czg.a((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), czg.a((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), czg.a((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }
}
