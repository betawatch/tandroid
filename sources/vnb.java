// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class vnb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public vnb() {
        if (wgf.F == null) {
            wgf.F = new wgf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
