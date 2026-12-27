// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class w5h {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
        } else {
            iArr[1] = 0;
            iArr[2] = Math.round((i2 * e38.A3) / 480.0f);
        }
    }

    public static egc b(int i, int i2, int i3) {
        egc egcVar = new egc();
        l7c l7cVar = new l7c();
        egcVar.rect = l7cVar;
        l7cVar.x = i * 10;
        l7cVar.y = i2 * 10;
        int i4 = i3 * 10;
        l7cVar.w = i4;
        l7cVar.h = i4;
        return egcVar;
    }
}
