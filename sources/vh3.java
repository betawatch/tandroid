// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vh3 implements fx7 {
    public static final String b = r05.a;
    public final j16 a;

    public vh3(j16 j16Var) {
        this.a = j16Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // fx7
    public final void g(ws7 ws7Var) {
        this.a.g(ws7Var);
    }

    @Override // fx7
    public final void h(int i, ByteBuffer byteBuffer, q31 q31Var) {
        this.a.h(i, byteBuffer, q31Var);
    }

    @Override // fx7
    public final int k(bx4 bx4Var) {
        return this.a.k(bx4Var);
    }
}
