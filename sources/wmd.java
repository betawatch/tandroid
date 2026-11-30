// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class wmd {
    public static final byte[] a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(ob3 ob3Var) {
        i18 i18Var = new i18(8);
        int i = u0d.a(ob3Var, i18Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ob3Var.d(i18Var.a, 0, 4, false);
        i18Var.N(0);
        int m = i18Var.m();
        if (m == 1463899717) {
            return true;
        }
        xjd.c("WavHeaderReader", "Unsupported form type: " + m);
        return false;
    }

    public static u0d b(int i, ob3 ob3Var, i18 i18Var) {
        u0d a2 = u0d.a(ob3Var, i18Var);
        while (true) {
            int i2 = a2.a;
            if (i2 == i) {
                return a2;
            }
            b00.p(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = a2.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw l18.d("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            ob3Var.m((int) j2, false);
            a2 = u0d.a(ob3Var, i18Var);
        }
    }
}
