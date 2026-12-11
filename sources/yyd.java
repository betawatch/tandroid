// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class yyd {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ih6.g(i3, ku2.o("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ih6.i(j10.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
