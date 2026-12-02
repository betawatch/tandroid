// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class vnb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public vnb() {
        if (xgf.F == null) {
            xgf.F = new xgf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
