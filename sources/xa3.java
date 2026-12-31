// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xa3 {
    public long a;
    public final h40 b;
    public final lj1 c;
    public final /* synthetic */ ya3 d;

    public xa3(ya3 ya3Var, h40 h40Var, lj1 lj1Var, long j) {
        this.d = ya3Var;
        this.b = h40Var;
        this.a = j;
        this.c = lj1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        a7i.f(j >= this.a);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
