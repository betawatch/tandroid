// default package

import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zi7 {
    public final zc4 a;
    public final f8a b;
    public final z56 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public x39 m = x39.a(0L, 0L);
    public long n = 0;

    public zi7(zc4 zc4Var, f8a f8aVar) {
        this.a = zc4Var;
        this.b = f8aVar;
        z56 z56Var = new z56();
        z56Var.a = ByteBuffer.allocateDirect(0);
        this.f = z56Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = b01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            d7i.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        zc4 zc4Var = this.a;
        zc4Var.a(j2);
        zc4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        d7i.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ojf.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        zc4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = x39.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        zc4Var.b.truncate(j3);
    }

    public final void b() {
        ArrayList arrayList;
        long j;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i >= arrayList2.size()) {
                break;
            }
            g((g8f) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((g8f) arrayList.get(i2));
            i2++;
        }
        if (!this.e.get()) {
            return;
        }
        a();
        if (arrayList.isEmpty()) {
            return;
        }
        byte[] bArr = new byte[8];
        for (int i3 = 7; i3 >= 0; i3--) {
            bArr[i3] = 0;
        }
        yn6 yn6Var = new yn6("auxiliary.tracks.offset", bArr, 0, 78);
        f8a f8aVar = this.b;
        f8aVar.h(yn6Var);
        ByteBuffer g = b01.g();
        f8a f8aVar2 = new f8a((byte) 11);
        f8aVar2.h((yi7) f8aVar.d);
        f8aVar2.h(new yn6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                f8aVar2.h(new yn6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = b01.l(arrayList, f8aVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = ojf.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = b4h.a(allocate, g, l);
                long remaining2 = a.remaining();
                char c = '\b';
                byte[] bArr3 = new byte[8];
                int i6 = 7;
                while (true) {
                    j = 255;
                    if (i6 < 0) {
                        break;
                    }
                    bArr3[i6] = (byte) (255 & remaining2);
                    remaining2 >>= c;
                    i6--;
                    c = '\b';
                }
                f8aVar.h(new yn6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) f8aVar.c).remove(yn6Var);
                zc4 zc4Var = this.a;
                FileChannel fileChannel = zc4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                f8aVar.h(new yn6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                d7i.q(size3 == fileChannel.size());
                zc4Var.a(fileChannel.size());
                zc4Var.write(a);
                return;
            }
            g8f g8fVar = (g8f) arrayList.get(i4);
            int i8 = g8fVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    ig7.h(g8fVar.b.h, "Unsupported auxiliary track type ");
                    return;
                }
                i5 = 3;
            }
            bArr2[i4 + 2] = (byte) i5;
            i4++;
        }
    }

    public final void c(long j) {
        if (this.i) {
            return;
        }
        long j2 = this.l;
        if (j2 + j >= this.k) {
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), b01.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = b01.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        zc4 zc4Var = this.a;
        if (remaining2 <= j3) {
            zc4Var.a(j2);
            zc4Var.write(l);
            zc4Var.write(b4h.c("free", ByteBuffer.allocate((int) ((this.h - zc4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            zc4Var.a(j4);
            zc4Var.write(l);
            this.m = x39.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = b4h.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            zc4Var.a(this.g);
            zc4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        d7i.q(j >= ((Long) this.m.b.d()).longValue());
        d7i.q(j >= this.k);
        zc4 zc4Var = this.a;
        zc4Var.a(j);
        zc4Var.write(b4h.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = x39.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        zc4 zc4Var = this.a;
        zc4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        zc4Var.write(allocate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ec, code lost:
    
        if (((java.lang.Integer) r8.first).intValue() != 10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fd, code lost:
    
        if (r9.equals("video/hevc") == false) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(g8f g8fVar) {
        zc4 zc4Var = this.a;
        FileChannel fileChannel = zc4Var.b;
        ArrayDeque arrayDeque = g8fVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = g8fVar.f;
        d7i.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            zc4Var.a(0L);
            zc4Var.write(b01.g());
            if (this.i) {
                this.g = fileChannel.position();
                zc4Var.write(b4h.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = ojf.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            zc4Var.write(allocate);
            long j2 = this.j + 16;
            this.l = j2;
            if (this.i) {
                j2 = Long.MAX_VALUE;
            }
            this.k = j2;
        }
        while (arrayDeque.iterator().hasNext()) {
            j += ((ByteBuffer) r3.next()).limit();
        }
        c(j);
        g8fVar.d.add(Long.valueOf(this.l));
        g8fVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            z11 z11Var = (z11) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            wo4 wo4Var = g8fVar.b;
            String str2 = wo4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            z56 z56Var = this.f;
            if (equals) {
                Pair h = b01.h(wo4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                cj2 cj2Var = cj2.b;
                if (byteBuffer.hasRemaining()) {
                    da9 a = yzg.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    d7i.f(i >= 0);
                    if (z56Var.a.remaining() < i) {
                        z56Var.a = ByteBuffer.allocateDirect(Math.max(i, z56Var.a.capacity() << 1));
                    }
                    ByteBuffer slice = z56Var.a.slice();
                    ByteBuffer byteBuffer2 = z56Var.a;
                    byteBuffer2.position(byteBuffer2.position() + i);
                    slice.limit(i);
                    for (int i3 = 0; i3 < a.d; i3++) {
                        ByteBuffer byteBuffer3 = (ByteBuffer) a.get(i3);
                        slice.putInt(byteBuffer3.remaining());
                        slice.put(byteBuffer3);
                    }
                    slice.rewind();
                    byteBuffer.position(byteBuffer.limit());
                    byteBuffer = slice;
                }
                z11Var = new z11(z11Var.a, byteBuffer.remaining(), z11Var.c);
            }
            c(byteBuffer.remaining());
            zc4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            z56Var.a.clear();
            g8fVar.c.add(z11Var);
        } while (!arrayDeque2.isEmpty());
        d7i.q(this.l <= this.k);
    }

    public final void h(g8f g8fVar, ByteBuffer byteBuffer, z11 z11Var) {
        bu7 bu7Var;
        int i;
        wo4 wo4Var = g8fVar.b;
        String str = wo4Var.t;
        if (wo4Var.w.isEmpty() && g8fVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = d6i.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    au7 au7Var = (au7) obj;
                    byte b2 = au7Var.a;
                    if (b2 == 5) {
                        arrayList.add(x1h.a(au7Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = x1h.a(au7Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            bu7Var = new bu7(au7Var);
                        } catch (zt7 unused) {
                            bu7Var = null;
                        }
                        d7i.l(bu7Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((bu7Var.g << 5) | bu7Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((bu7Var.i > 0 ? 128 : 0) | (bu7Var.l ? 64 : 0) | (bu7Var.m ? 32 : 0) | (bu7Var.n ? 16 : 0) | (bu7Var.o ? 8 : 0) | (bu7Var.p ? 4 : 0) | bu7Var.q));
                        if (bu7Var.j) {
                            i = bu7Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                d7i.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = b4h.a(byteBuffer2, b4h.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                d7i.l(byteBuffer3, "csdHeader is null.");
                g8fVar.j = b4h.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                g8fVar.j = dk2.b(byteBuffer.duplicate());
            }
        }
        d7i.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", g8fVar.k == -9223372036854775807L);
        int i4 = z11Var.b;
        long j = z11Var.a;
        int i5 = z11Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                g8fVar.i = true;
            }
            if (g8fVar.i || !ch7.m(str)) {
                g8fVar.f.addLast(new z11(j, byteBuffer.remaining(), i5));
                g8fVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            g8fVar.k = j;
        }
        g(g8fVar);
        if (this.c.contains(g8fVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
