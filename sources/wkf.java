// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wkf {
    public static final void a(int i, int i2, fra fraVar) {
        fraVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(fraVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new eu7(fraVar.a(), arrayList);
    }
}
