// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class yng {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ji6.i(i3, du2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ji6.l(h50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
