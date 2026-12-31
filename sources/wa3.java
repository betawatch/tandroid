// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wa3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public wa3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public wa3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
