// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zrc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public zrc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, zz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        mze.d(1, allocate);
        mze.d(0, allocate);
        mze.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        mze.d(this.f, allocate);
        mze.d(this.h, allocate);
        mze.b(allocate, 72.0d);
        mze.b(allocate, 72.0d);
        allocate.putInt(0);
        mze.d(1, allocate);
        allocate.put((byte) (xbf.b(this.n) & dv7.d4));
        allocate.put(xbf.a(this.n));
        int b = xbf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        mze.d(24, allocate);
        mze.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, zz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
