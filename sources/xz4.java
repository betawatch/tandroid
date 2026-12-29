// default package

import java.nio.ShortBuffer;
import org.telegram.messenger.video.AudioBufferConverter;
import org.telegram.messenger.video.AudioConversions;
import org.telegram.messenger.video.AudioDecoder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xz4 extends i20 {
    public final AudioDecoder b;
    public final AudioBufferConverter c = new AudioBufferConverter();
    public long d;
    public int e;
    public int f;
    public int g;
    public int h;
    public ShortBuffer i;
    public boolean j;

    public xz4(String str) {
        this.b = new AudioDecoder(str);
    }

    @Override // i20
    public final short a() {
        if (!this.j) {
            gn4.h("Audio input has no remaining value.");
            return (short) 0;
        }
        int i = this.f;
        if (i < this.e) {
            this.f = i + 1;
            return (short) 0;
        }
        f();
        ShortBuffer shortBuffer = this.i;
        short s = (shortBuffer == null || shortBuffer.remaining() <= 0) ? (short) 0 : this.i.get();
        f();
        ShortBuffer shortBuffer2 = this.i;
        if (shortBuffer2 != null && shortBuffer2.remaining() >= 1) {
            return s;
        }
        this.j = false;
        return s;
    }

    @Override // i20
    public final int b() {
        return this.b.getSampleRate();
    }

    @Override // i20
    public final boolean c() {
        return this.j;
    }

    @Override // i20
    public final void d() {
        this.i = null;
        this.j = false;
        AudioDecoder audioDecoder = this.b;
        audioDecoder.stop();
        audioDecoder.release();
    }

    @Override // i20
    public final void e(int i, int i2) {
        this.g = i;
        this.h = i2;
        this.j = true;
        this.b.start();
        this.e = AudioConversions.usToShorts(this.d, this.g, this.h);
        this.f = 0;
    }

    public final void f() {
        ShortBuffer shortBuffer = this.i;
        if (shortBuffer == null || shortBuffer.remaining() <= 0) {
            AudioDecoder audioDecoder = this.b;
            AudioDecoder.DecodedBufferData decode = audioDecoder.decode();
            if (decode.index < 0) {
                this.i = null;
                return;
            }
            this.i = this.c.convert(decode.byteBuffer.asShortBuffer(), audioDecoder.getSampleRate(), audioDecoder.getChannelCount(), this.g, this.h);
            audioDecoder.releaseOutputBuffer(decode.index);
        }
    }

    public xz4(String str, int i) {
        this.b = new AudioDecoder(str, i);
    }
}
