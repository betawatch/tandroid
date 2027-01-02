// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class zyg {
    public static void a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            ld6.h(i3, sr2.p("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ld6.l(b50.h(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
