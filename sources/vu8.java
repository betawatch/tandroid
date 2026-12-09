// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class vu8 {
    public final kt4 a;
    public final long b;

    public vu8(xu8 xu8Var, kt4 kt4Var) {
        long length;
        this.a = kt4Var;
        long length2 = ((xu8Var.b.length() + xu8Var.a.length()) << 1) + 128;
        c86 c86Var = (c86) kt4Var.b;
        if (c86Var == null) {
            length = 1024;
        } else {
            length = (((int[]) c86Var.c) == null ? 0L : ((int[]) c86Var.c).length << 2) + (((int[]) c86Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
