// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class v6f {
    public static final void a(int i, int i2, lha lhaVar) {
        lhaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(lhaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new vm7(lhaVar.a(), arrayList);
    }
}
