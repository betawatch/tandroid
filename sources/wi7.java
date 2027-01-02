// default package

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wi7 implements al7 {
    public static final da9 h;
    public static final da9 n;
    public final zc4 a;
    public final f8a b;
    public final zi7 c;
    public final ArrayList d;
    public final ArrayList e;
    public int f;

    static {
        sn4 sn4Var = xp5.b;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        s5i.a(8, objArr);
        h = xp5.o(8, objArr);
        Object[] objArr2 = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw", "audio/iamf"};
        s5i.a(7, objArr2);
        n = xp5.o(7, objArr2);
    }

    public wi7(zc4 zc4Var) {
        this.a = zc4Var;
        f8a f8aVar = new f8a((byte) 11);
        this.b = f8aVar;
        this.c = new zi7(zc4Var, f8aVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        bl7 bl7Var;
        try {
            byte[] bArr = new byte[8];
            int i = 7;
            while (true) {
                if (i < 0) {
                    break;
                }
                bArr[i] = 0;
                i--;
            }
            d7i.f(bArr.length == 8);
            this.c.b();
            bl7Var = null;
        } catch (IOException e) {
            bl7Var = new bl7("Failed to finish writing data", e);
        }
        try {
            this.a.close();
        } catch (IOException e2) {
            if (bl7Var == null) {
                bl7Var = new bl7("Failed to close output stream", e2);
            } else {
                dog.e("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (bl7Var != null) {
            throw bl7Var;
        }
    }

    @Override // al7
    public final void g(rg7 rg7Var) {
        d7i.e("Unsupported metadata", x4i.a(rg7Var));
        this.b.h(rg7Var);
    }

    @Override // al7
    public final void h(int i, ByteBuffer byteBuffer, z11 z11Var) {
        ArrayList arrayList = this.d;
        d7i.e("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = z11Var.b;
        d7i.f(byteBuffer.remaining() == i2);
        g8f g8fVar = (g8f) arrayList.get(i);
        try {
            if (this.e.contains(g8fVar)) {
                throw null;
            }
            this.c.h(g8fVar, byteBuffer, z11Var);
        } catch (IOException e) {
            throw new bl7("Failed to write sample for presentationTimeUs=" + z11Var.a + ", size=" + i2, e);
        }
    }

    @Override // al7
    public final int k(wo4 wo4Var) {
        int i = this.f;
        this.f = i + 1;
        g8f g8fVar = new g8f(i, wo4Var);
        ArrayList arrayList = this.c.c;
        arrayList.add(g8fVar);
        Collections.sort(arrayList, new pe7((byte) 4));
        this.d.add(g8fVar);
        return i;
    }
}
