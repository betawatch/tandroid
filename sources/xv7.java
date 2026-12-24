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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xv7 {
    public final vk4 a;
    public final omd b;
    public final up4 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public gk9 m = gk9.a(0L, 0L);
    public long n = 0;

    public xv7(vk4 vk4Var, omd omdVar) {
        this.a = vk4Var;
        this.b = omdVar;
        up4 up4Var = new up4((byte) 14, false);
        up4Var.b = ByteBuffer.allocateDirect(0);
        this.f = up4Var;
    }

    public final void a() {
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = y11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            alf.q(this.k - this.l >= j);
        }
        long j2 = this.l;
        vk4 vk4Var = this.a;
        vk4Var.a(j2);
        vk4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        alf.q(longValue < 2147483647L);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ayc.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        vk4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = gk9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        vk4Var.b.truncate(j3);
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
            g((mmc) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((mmc) arrayList.get(i2));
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
        zz6 zz6Var = new zz6("auxiliary.tracks.offset", bArr, 0, 78);
        omd omdVar = this.b;
        omdVar.b(zz6Var);
        ByteBuffer g = y11.g();
        omd omdVar2 = new omd((byte) 9);
        omdVar2.b((vv7) omdVar.e);
        omdVar2.b(new zz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
        int size = arrayList.size();
        byte[] bArr2 = new byte[size + 2];
        bArr2[0] = 1;
        bArr2[1] = (byte) size;
        int i4 = 0;
        while (true) {
            int i5 = 2;
            if (i4 >= size) {
                omdVar2.b(new zz6("auxiliary.tracks.map", bArr2, 0, 0));
                ByteBuffer l = y11.l(arrayList, omdVar2);
                long remaining = l.remaining() + g.remaining();
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putInt(1);
                String str = ayc.a;
                allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                allocate.putLong(remaining + 16);
                allocate.flip();
                ByteBuffer a = mie.a(allocate, g, l);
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
                omdVar.b(new zz6("auxiliary.tracks.length", bArr3, 0, 78));
                a();
                ((HashSet) omdVar.d).remove(zz6Var);
                vk4 vk4Var = this.a;
                FileChannel fileChannel = vk4Var.b;
                long size2 = fileChannel.size();
                byte[] bArr4 = new byte[8];
                int i7 = 7;
                while (i7 >= 0) {
                    bArr4[i7] = (byte) (size2 & r18);
                    size2 >>= 8;
                    i7--;
                    j = j;
                }
                omdVar.b(new zz6("auxiliary.tracks.offset", bArr4, 0, 78));
                long size3 = fileChannel.size();
                a();
                alf.q(size3 == fileChannel.size());
                vk4Var.a(fileChannel.size());
                vk4Var.write(a);
                return;
            }
            mmc mmcVar = (mmc) arrayList.get(i4);
            int i8 = mmcVar.b.h;
            if (i8 == 1) {
                i5 = 0;
            } else if (i8 == 2) {
                i5 = 1;
            } else if (i8 == 3) {
                continue;
            } else {
                if (i8 != 4) {
                    ft7.g(mmcVar.b.h, "Unsupported auxiliary track type ");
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
            e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, (long) (j2 * 0.2f))) + j, ((Long) this.m.b.d()).longValue()), y11.l(this.c, this.b));
        }
    }

    public final void d() {
        ByteBuffer l = y11.l(this.c, this.b);
        int remaining = l.remaining();
        long remaining2 = l.remaining() + 8;
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        vk4 vk4Var = this.a;
        if (remaining2 <= j3) {
            vk4Var.a(j2);
            vk4Var.write(l);
            vk4Var.write(mie.c("free", ByteBuffer.allocate((int) ((this.h - vk4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j4 = this.l;
            this.k = j4;
            vk4Var.a(j4);
            vk4Var.write(l);
            this.m = gk9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = mie.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            vk4Var.a(this.g);
            vk4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        alf.q(j >= ((Long) this.m.b.d()).longValue());
        alf.q(j >= this.k);
        vk4 vk4Var = this.a;
        vk4Var.a(j);
        vk4Var.write(mie.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = gk9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        long j2 = this.j + 8;
        vk4 vk4Var = this.a;
        vk4Var.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        vk4Var.write(allocate);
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
    public final void g(mmc mmcVar) {
        vk4 vk4Var = this.a;
        FileChannel fileChannel = vk4Var.b;
        ArrayDeque arrayDeque = mmcVar.g;
        int size = arrayDeque.size();
        ArrayDeque arrayDeque2 = mmcVar.f;
        alf.q(size == arrayDeque2.size());
        if (arrayDeque2.isEmpty()) {
            return;
        }
        long j = 0;
        if (!this.e.getAndSet(true)) {
            vk4Var.a(0L);
            vk4Var.write(y11.g());
            if (this.i) {
                this.g = fileChannel.position();
                vk4Var.write(mie.c("free", ByteBuffer.allocate(400000)));
                this.h = fileChannel.position();
            }
            this.j = fileChannel.position();
            ByteBuffer allocate = ByteBuffer.allocate(16);
            allocate.putInt(1);
            String str = ayc.a;
            allocate.put("mdat".getBytes(StandardCharsets.UTF_8));
            allocate.putLong(16L);
            allocate.flip();
            vk4Var.write(allocate);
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
        mmcVar.d.add(Long.valueOf(this.l));
        mmcVar.e.add(Integer.valueOf(arrayDeque2.size()));
        do {
            x31 x31Var = (x31) arrayDeque2.removeFirst();
            ByteBuffer byteBuffer = (ByteBuffer) arrayDeque.removeFirst();
            ix4 ix4Var = mmcVar.b;
            String str2 = ix4Var.t;
            str2.getClass();
            boolean equals = str2.equals("video/dolby-vision");
            up4 up4Var = this.f;
            if (equals) {
                Pair h = y11.h(ix4Var);
                h.getClass();
            } else {
                if (!str2.equals("video/avc")) {
                }
                ho2 ho2Var = ho2.b;
                if (byteBuffer.hasRemaining()) {
                    zq9 a = afe.a(byteBuffer);
                    int i = 0;
                    for (int i2 = 0; i2 < a.d; i2++) {
                        i += ((ByteBuffer) a.get(i2)).remaining() + 4;
                    }
                    alf.f(i >= 0);
                    if (((ByteBuffer) up4Var.b).remaining() < i) {
                        up4Var.b = ByteBuffer.allocateDirect(Math.max(i, ((ByteBuffer) up4Var.b).capacity() << 1));
                    }
                    ByteBuffer slice = ((ByteBuffer) up4Var.b).slice();
                    ByteBuffer byteBuffer2 = (ByteBuffer) up4Var.b;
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
                x31Var = new x31(x31Var.a, byteBuffer.remaining(), x31Var.c);
            }
            c(byteBuffer.remaining());
            vk4Var.a(this.l);
            this.l += fileChannel.write(byteBuffer);
            ((ByteBuffer) up4Var.b).clear();
            mmcVar.c.add(x31Var);
        } while (!arrayDeque2.isEmpty());
        alf.q(this.l <= this.k);
    }

    public final void h(mmc mmcVar, ByteBuffer byteBuffer, x31 x31Var) {
        e78 e78Var;
        int i;
        ix4 ix4Var = mmcVar.b;
        String str = ix4Var.t;
        if (ix4Var.w.isEmpty() && mmcVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = ujf.b(duplicate);
                int size = b.size();
                int i2 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i2 < size) {
                    Object obj = b.get(i2);
                    i2++;
                    d78 d78Var = (d78) obj;
                    byte b2 = d78Var.a;
                    if (b2 == 5) {
                        arrayList.add(vge.a(d78Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = vge.a(d78Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            e78Var = new e78(d78Var);
                        } catch (c78 unused) {
                            e78Var = null;
                        }
                        alf.l(e78Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((e78Var.g << 5) | e78Var.h));
                        int i3 = 16;
                        byteBuffer3.put((byte) ((e78Var.i > 0 ? 128 : 0) | (e78Var.l ? 64 : 0) | (e78Var.m ? 32 : 0) | (e78Var.n ? 16 : 0) | (e78Var.o ? 8 : 0) | (e78Var.p ? 4 : 0) | e78Var.q));
                        if (e78Var.j) {
                            i = e78Var.k & 15;
                        } else {
                            i = 0;
                            i3 = 0;
                        }
                        byteBuffer3.put((byte) (i3 | i));
                        byteBuffer3.flip();
                    }
                }
                alf.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = mie.a(byteBuffer2, mie.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                alf.l(byteBuffer3, "csdHeader is null.");
                mmcVar.j = mie.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                mmcVar.j = ip2.b(byteBuffer.duplicate());
            }
        }
        alf.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", mmcVar.k == -9223372036854775807L);
        int i4 = x31Var.b;
        long j = x31Var.a;
        int i5 = x31Var.c;
        if (i4 != 0 && byteBuffer.remaining() != 0) {
            if ((i5 & 1) > 0) {
                mmcVar.i = true;
            }
            if (mmcVar.i || !zt7.m(str)) {
                mmcVar.f.addLast(new x31(j, byteBuffer.remaining(), i5));
                mmcVar.g.addLast(byteBuffer);
            }
        } else if ((i5 & 4) != 0) {
            mmcVar.k = j;
        }
        g(mmcVar);
        if (this.c.contains(mmcVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
