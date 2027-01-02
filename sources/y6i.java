// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class y6i {
    public static final void a(int i, int i2, u7a u7aVar) {
        u7aVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(u7aVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new hh7(u7aVar.a(), arrayList);
    }
}
