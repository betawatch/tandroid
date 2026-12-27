// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wh3 implements tx7 {
    public static final String b = s05.a;
    public final l16 a;

    public wh3(l16 l16Var) {
        this.a = l16Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // tx7
    public final void g(kt7 kt7Var) {
        this.a.g(kt7Var);
    }

    @Override // tx7
    public final void h(int i, ByteBuffer byteBuffer, r31 r31Var) {
        this.a.h(i, byteBuffer, r31Var);
    }

    @Override // tx7
    public final int k(cx4 cx4Var) {
        return this.a.k(cx4Var);
    }
}
