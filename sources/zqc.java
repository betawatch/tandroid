// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zqc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public zqc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, pz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        nye.d(1, allocate);
        nye.d(0, allocate);
        nye.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        nye.d(this.f, allocate);
        nye.d(this.h, allocate);
        nye.b(allocate, 72.0d);
        nye.b(allocate, 72.0d);
        allocate.putInt(0);
        nye.d(1, allocate);
        allocate.put((byte) (xaf.b(this.n) & rt7.d4));
        allocate.put(xaf.a(this.n));
        int b = xaf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        nye.d(24, allocate);
        nye.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, pz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
