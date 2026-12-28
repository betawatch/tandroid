// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xuh {
    public static final void a(int i, int i2, uga ugaVar) {
        ugaVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(ugaVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new xm7(ugaVar.a(), arrayList);
    }
}
