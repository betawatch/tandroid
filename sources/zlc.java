// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zlc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public zlc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, ry0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        xse.d(1, allocate);
        xse.d(0, allocate);
        xse.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        xse.d(this.f, allocate);
        xse.d(this.h, allocate);
        xse.b(allocate, 72.0d);
        xse.b(allocate, 72.0d);
        allocate.putInt(0);
        xse.d(1, allocate);
        allocate.put((byte) (h5f.b(this.n) & ep7.d4));
        allocate.put(h5f.a(this.n));
        int b = h5f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        xse.d(24, allocate);
        xse.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, ry0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
