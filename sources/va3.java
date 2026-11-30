// default package

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class va3 implements x30 {
    public long A;
    public long B;
    public long C;
    public int D;
    public int E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public va0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final wz6 b;
    public boolean b0;
    public final mi1 c;
    public long c0;
    public final bac d;
    public long d0;
    public final zwb e;
    public Handler e0;
    public final zwb f;
    public final yc9 g;
    public final ArrayDeque h;
    public byte i;
    public ta3 j;
    public final uy0 k;
    public final uy0 l;
    public sj8 m;
    public u30 n;
    public xh2 o;
    public xh2 p;
    public k20 q;
    public s00 r;
    public sa3 s;
    public k40 t;
    public nz u;
    public ua3 v;
    public ua3 w;
    public yi8 x;
    public boolean y;
    public long z;

    public va3(c30 c30Var) {
        int deviceId;
        Context context = (Context) c30Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = nz.i;
        this.b = (wz6) c30Var.d;
        this.i = (byte) 0;
        this.r = (m40) c30Var.f;
        mi1 mi1Var = new mi1();
        this.c = mi1Var;
        bac bacVar = new bac();
        bacVar.m = egc.b;
        this.d = bacVar;
        this.e = new zwb((byte) 1);
        this.f = new zwb((byte) 0);
        this.g = sq5.v(bacVar, mi1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new va0();
        yi8 yi8Var = yi8.d;
        this.w = new ua3(yi8Var, 0L, 0L);
        this.x = yi8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new uy0(this);
        this.l = new uy0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int k(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((tze.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int position = byteBuffer.position();
                    String str = egc.a;
                    int i14 = byteBuffer.getInt(position);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        i14 = Integer.reverseBytes(i14);
                    }
                    if ((i14 & (-2097152)) == -2097152 && (i6 = (i14 >>> 19) & 3) != 1 && (i7 = (i14 >>> 17) & 3) != 0) {
                        int i15 = (i14 >>> 12) & 15;
                        int i16 = (i14 >>> 10) & 3;
                        if (i15 != 0 && i15 != 15 && i16 != 3) {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        vd8.d();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                            if (i5 == -1) {
                                return i5;
                            }
                            vd8.d();
                            return 0;
                        }
                    }
                    i5 = -1;
                    if (i5 == -1) {
                    }
                    break;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int position2 = byteBuffer.position();
                            int limit = byteBuffer.limit() - 10;
                            int i17 = position2;
                            while (true) {
                                if (i17 <= limit) {
                                    String str2 = egc.a;
                                    int i18 = byteBuffer.getInt(i17 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        i18 = Integer.reverseBytes(i18);
                                    }
                                    if ((i18 & (-2)) == -126718022) {
                                        i8 = i17 - position2;
                                    } else {
                                        i17++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) << 4;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int position3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(position3);
                            return bn7.e(new ae1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            llb.g(jl9.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ge3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return TLObject.FLAG_12;
        }
        int position4 = byteBuffer.position();
        byte b5 = byteBuffer.get(position4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(position4 + 4) & 7) << 4;
                b2 = byteBuffer.get(position4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(position4 + 4) & 1) << 6;
                b = byteBuffer.get(position4 + 5);
            } else {
                i3 = (byteBuffer.get(position4 + 5) & 7) << 4;
                b2 = byteBuffer.get(position4 + 6);
            }
            i4 = b2 & 60;
            return ((i3 | (i4 >> 2)) + 1) << 5;
        }
        i3 = (byteBuffer.get(position4 + 5) & 1) << 6;
        b = byteBuffer.get(position4 + 4);
        i4 = b & 252;
        return ((i3 | (i4 >> 2)) + 1) << 5;
    }

    public final void A(va0 va0Var) {
        if (this.V.equals(va0Var)) {
            return;
        }
        va0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = va0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00e9, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0183, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f1, code lost:
    
        r9 = r9 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00eb, code lost:
    
        r9 = (-r9) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d7, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x018a, code lost:
    
        r9 = r9 * 2.1474836E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0185, code lost:
    
        r9 = (-r9) * (-2.1474836E9f);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        byte b;
        int i2;
        int i3;
        float h;
        float f;
        double max;
        double d;
        u0f.p(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int b0 = (int) egc.b0(egc.T(20L), ((r00) this.p.e).b, 1000000L, RoundingMode.UP);
                long l = l();
                long j = b0;
                if (l < j) {
                    xh2 xh2Var = this.p;
                    int i4 = ((r00) xh2Var.e).a;
                    int i5 = xh2Var.b;
                    int i6 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < b0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    h = egc.h(byteBuffer.getFloat(), -1.0f, 1.0f);
                                } else if (i4 == 21) {
                                    i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i4 != 22) {
                                    if (i4 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i4 == 1342177280) {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                        i2 = (byteBuffer.get() & 255) << 8;
                                    } else if (i4 != 1610612736) {
                                        if (i4 == 1879048192) {
                                            max = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        } else if (i4 == 1895825408) {
                                            h = egc.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i4 != 1912602624) {
                                                llb.c();
                                                return;
                                            }
                                            max = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                        }
                                        i3 = (int) d;
                                    } else {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                        i2 = byteBuffer.get() & 255;
                                    }
                                    i3 = i | i2;
                                } else {
                                    i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                }
                                i3 = (int) f;
                            } else {
                                i3 = ((byteBuffer.get() & 255) - 128) << 24;
                            }
                            int i7 = (int) ((i3 * i6) / j);
                            if (i4 != 2) {
                                byteBuffer2.put((byte) (i7 >> 16));
                                byteBuffer2.put((byte) (i7 >> 24));
                            } else if (i4 == 3) {
                                byteBuffer2.put((byte) ((i7 >> 24) + 128));
                            } else if (i4 != 4) {
                                if (i4 == 21) {
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 24));
                                } else if (i4 == 22) {
                                    byteBuffer2.put((byte) i7);
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 24));
                                } else if (i4 == 268435456) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                } else if (i4 == 1342177280) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 8));
                                } else if (i4 == 1610612736) {
                                    byteBuffer2.put((byte) (i7 >> 24));
                                    byteBuffer2.put((byte) (i7 >> 16));
                                    byteBuffer2.put((byte) (i7 >> 8));
                                    byteBuffer2.put((byte) i7);
                                } else if (i4 != 1879048192) {
                                    if (i4 == 1895825408) {
                                        byteBuffer2.putInt(Integer.reverseBytes(Float.floatToIntBits(i7 < 0 ? (-i7) / (-2.1474836E9f) : i7 / 2.1474836E9f)));
                                    } else {
                                        if (i4 != 1912602624) {
                                            llb.c();
                                            return;
                                        }
                                        byteBuffer2.putLong(Long.reverseBytes(Double.doubleToLongBits(i7 < 0 ? (-i7) / (-2.147483648E9d) : i7 / 2.147483647E9d)));
                                    }
                                } else if (i7 < 0) {
                                    byteBuffer2.putDouble((-i7) / (-2.147483648E9d));
                                } else {
                                    byteBuffer2.putDouble(i7 / 2.147483647E9d);
                                }
                            } else if (i7 < 0) {
                                byteBuffer2.putFloat((-i7) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i7 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != position + i5) {
                                i6++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i72 = (int) ((i3 * i6) / j);
                        if (i4 != 2) {
                        }
                        if (byteBuffer.position() != position + i5) {
                        }
                    }
                    byteBuffer2.put(byteBuffer);
                    byteBuffer2.flip();
                    this.N = byteBuffer2;
                }
            }
            byteBuffer2 = byteBuffer;
            this.N = byteBuffer2;
        }
    }

    public final void C(yi8 yi8Var) {
        if (E()) {
            this.x = yi8Var;
            x();
            return;
        }
        yi8 yi8Var2 = new yi8(egc.h(yi8Var.a, 0.1f, 8.0f), egc.h(yi8Var.b, 0.1f, 8.0f));
        this.x = yi8Var2;
        ua3 ua3Var = new ua3(yi8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ua3Var;
        } else {
            this.w = ua3Var;
        }
    }

    public final void D(long j) {
        long j2;
        xh2 xh2Var = this.p;
        this.q = (k20) xh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((xvb) xh2Var.g) != xvb.a && xh2Var.h != null) {
                uvb uvbVar = new uvb();
                xh2 xh2Var2 = this.p;
                ((xvb) xh2Var2.g).g(xh2Var2.h, uvbVar);
                j2 += uvbVar.e;
            }
        }
        k20 k20Var = this.q;
        m20 m20Var = new m20();
        xh2 xh2Var3 = this.p;
        m20Var.b = (xvb) xh2Var3.g;
        m20Var.c = xh2Var3.h;
        m20Var.a = j2;
        n20 a = m20Var.a();
        yc9 yc9Var = k20Var.a;
        ArrayList arrayList = k20Var.b;
        arrayList.clear();
        k20Var.d = false;
        for (int i = 0; i < yc9Var.d; i++) {
            p20 p20Var = (p20) yc9Var.get(i);
            p20Var.c(a);
            if (p20Var.isActive()) {
                m20 m20Var2 = new m20();
                long j3 = a.a;
                m20Var2.a = j3;
                m20Var2.b = a.b;
                m20Var2.c = a.c;
                m20Var2.a = p20Var.g(j3);
                a = m20Var2.a();
                arrayList.add(p20Var);
            }
        }
        k20Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= k20Var.a(); i2++) {
            k20Var.c[i2] = ((p20) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        xh2 xh2Var = this.p;
        return xh2Var != null && ((r00) xh2Var.e).j;
    }

    public final void a(long j) {
        yi8 yi8Var;
        boolean E = E();
        boolean z = false;
        wz6 wz6Var = this.b;
        if (E) {
            yi8Var = yi8.d;
        } else {
            if (this.Y || !this.p.d()) {
                yi8Var = yi8.d;
            } else {
                int i = ((np4) this.p.c).Q;
                yi8Var = this.x;
                bsa bsaVar = (bsa) wz6Var.d;
                float f = yi8Var.a;
                u0f.f(f > 0.0f);
                if (bsaVar.b != f) {
                    bsaVar.b = f;
                    bsaVar.h = true;
                }
                float f2 = yi8Var.b;
                u0f.f(f2 > 0.0f);
                if (bsaVar.c != f2) {
                    bsaVar.c = f2;
                    bsaVar.h = true;
                }
            }
            this.x = yi8Var;
        }
        yi8 yi8Var2 = yi8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((np4) this.p.c).Q;
            z = this.y;
            ((xoa) wz6Var.c).j = z;
        }
        this.y = z;
        this.h.add(new ua3(yi8Var2, Math.max(0L, j), egc.Z(((r00) this.p.e).b, l())));
        D(j);
        u30 u30Var = this.n;
        if (u30Var != null) {
            u30Var.h(this.y);
        }
    }

    public final k40 b(r00 r00Var) {
        try {
            return ((m40) this.r).a(r00Var);
        } catch (p00 e) {
            t30 t30Var = new t30(r00Var.b, r00Var.c, r00Var.a, r00Var.f, (np4) this.p.c, r00Var.e, e);
            u30 u30Var = this.n;
            if (u30Var == null) {
                throw t30Var;
            }
            u30Var.g0(t30Var);
            throw t30Var;
        }
    }

    public final void c(r30 r30Var) {
        int i;
        k20 k20Var;
        np4 np4Var;
        int i2;
        if (this.s == null && this.a != null) {
            sa3 sa3Var = new sa3(this);
            this.s = sa3Var;
            m40 m40Var = (m40) this.r;
            m40Var.f();
            ka6 ka6Var = m40Var.e;
            if (ka6Var == null) {
                ka6Var = new ka6(Thread.currentThread());
                m40Var.e = ka6Var;
            }
            ka6Var.a(sa3Var);
        }
        np4 np4Var2 = r30Var.a;
        String str = np4Var2.t;
        int i3 = np4Var2.N;
        int i4 = np4Var2.Q;
        if ("audio/raw".equals(str)) {
            u0f.f(egc.N(i4));
            int u = egc.u(i4) * i3;
            pq5 pq5Var = new pq5(4);
            pq5Var.d(this.g);
            pq5Var.c(this.e);
            p20[] p20VarArr = (p20[]) this.b.b;
            int length = p20VarArr.length;
            jze.a(length, p20VarArr);
            pq5Var.e(length);
            System.arraycopy(p20VarArr, 0, pq5Var.a, pq5Var.b, length);
            pq5Var.b += length;
            k20 k20Var2 = new k20(pq5Var.f());
            if (k20Var2.equals(this.q)) {
                k20Var2 = this.q;
            }
            int i5 = np4Var2.R;
            int i6 = np4Var2.S;
            bac bacVar = this.d;
            bacVar.i = i5;
            bacVar.j = i6;
            this.c.i = r30Var.b;
            l20 l20Var = new l20(np4Var2.P, i3, i4);
            try {
                yc9 yc9Var = k20Var2.a;
                if (l20Var.equals(l20.e)) {
                    throw new o20(l20Var);
                }
                for (int i7 = 0; i7 < yc9Var.d; i7++) {
                    p20 p20Var = (p20) yc9Var.get(i7);
                    l20 e = p20Var.e(l20Var);
                    if (p20Var.isActive()) {
                        u0f.p(!e.equals(l20.e));
                        l20Var = e;
                    }
                }
                int i8 = l20Var.b;
                int i9 = l20Var.c;
                mp4 a = np4Var2.a();
                a.P = i9;
                a.O = l20Var.a;
                a.M = i8;
                a.N = i8 == i3 ? np4Var2.O : -1;
                np4 np4Var3 = new np4(a);
                i = u;
                k20Var = k20Var2;
                i2 = egc.u(i9) * i8;
                np4Var = np4Var3;
            } catch (o20 e2) {
                throw new s30(e2, np4Var2);
            }
        } else {
            qq5 qq5Var = sq5.b;
            i = -1;
            k20Var = new k20(yc9.e);
            np4Var = np4Var2;
            i2 = -1;
        }
        n00 i10 = i(np4Var);
        np4 np4Var4 = (np4) i10.a;
        try {
            r00 c = ((m40) this.r).c(i10);
            boolean z = c.e;
            if (c.a == 0) {
                throw new s30("Invalid output encoding (isOffload=" + z + ")", np4Var4);
            }
            if (c.c == 0) {
                throw new s30("Invalid output channel config (isOffload=" + z + ")", np4Var4);
            }
            this.a0 = false;
            xvb xvbVar = r30Var.c;
            a27 a27Var = r30Var.d;
            xh2 xh2Var = new xh2(np4Var2, np4Var, i, i2, c, k20Var, xvbVar, a27Var != null ? a27Var.a : null);
            if (p()) {
                this.o = xh2Var;
            } else {
                this.p = xh2Var;
            }
        } catch (m00 e3) {
            throw new s30(e3, np4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        u30 u30Var;
        u30 u30Var2;
        boolean z;
        uy0 uy0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) uy0Var.c) != null) {
            ((m40) ((va3) uy0Var.d).r).getClass();
            synchronized (k40.s) {
                z = k40.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < uy0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            uy0Var.c = null;
            uy0Var.a = -9223372036854775807L;
            uy0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (u30Var2 = this.n) != null && !g && !this.b0) {
                    u30Var2.C();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            xh2 xh2Var = this.p;
            if (g) {
                if (!xh2Var.d()) {
                    u0f.p(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (xh2Var.d() || remaining2 <= 0) {
                return;
            }
            u0f.p(this.E > 0);
            long b0 = egc.b0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += b0 - this.F;
            this.F = b0;
        } catch (l00 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((r00) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                w30 w30Var = new w30(e.a, (np4) this.p.c, r2);
                u30Var = this.n;
                if (u30Var != null) {
                    u30Var.g0(w30Var);
                }
                if (!z2) {
                    throw w30Var;
                }
                uy0Var.b(w30Var);
                return;
            }
            r2 = false;
            w30 w30Var2 = new w30(e.a, (np4) this.p.c, r2);
            u30Var = this.n;
            if (u30Var != null) {
            }
            if (!z2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.q.c()) {
            d(Long.MIN_VALUE);
            return this.N == null;
        }
        k20 k20Var = this.q;
        if (k20Var.c() && !k20Var.d) {
            k20Var.d = true;
            ((p20) k20Var.b.get(0)).f();
        }
        u(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void f() {
        f40 f40Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new ua3(this.x, 0L, 0L);
            this.I = 0L;
            this.v = null;
            this.h.clear();
            this.L = null;
            this.M = 0;
            this.N = null;
            this.P = false;
            this.O = false;
            this.Q = false;
            this.d.o = 0L;
            D(-9223372036854775807L);
            this.j = null;
            xh2 xh2Var = this.o;
            if (xh2Var != null) {
                this.p = xh2Var;
                this.o = null;
            }
            k40 k40Var = this.t;
            if (k40Var.e.d.getPlayState() == 3) {
                k40Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && k40Var.c()) {
                j40 j40Var = k40Var.h;
                j40Var.getClass();
                j40Var.a();
            }
            if (i >= 24 && (f40Var = k40Var.d) != null) {
                f40Var.b();
                k40Var.d = null;
            }
            AudioTrack audioTrack = k40Var.a;
            ka6 ka6Var = k40Var.i;
            Handler q = egc.q(null);
            synchronized (k40.s) {
                ScheduledExecutorService scheduledExecutorService = k40.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new x20((byte) 9));
                    k40.t = scheduledExecutorService;
                }
                k40.u++;
                scheduledExecutorService.schedule(new ju6((Object) audioTrack, (Object) q, (Object) ka6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        uy0 uy0Var = this.l;
        uy0Var.c = null;
        uy0Var.a = -9223372036854775807L;
        uy0Var.b = -9223372036854775807L;
        uy0 uy0Var2 = this.k;
        uy0Var2.c = null;
        uy0Var2.a = -9223372036854775807L;
        uy0Var2.b = -9223372036854775807L;
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final long g() {
        if (!p()) {
            return -9223372036854775807L;
        }
        if (this.p.d()) {
            return egc.Z(((r00) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = kpe.b(((r00) this.p.e).a);
        u0f.p(b != -2147483647);
        return egc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), egc.Z(((r00) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((ua3) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (ua3) arrayDeque.remove();
        }
        ua3 ua3Var = this.w;
        long j2 = min - ua3Var.c;
        long D = egc.D(j2, ua3Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        wz6 wz6Var = this.b;
        if (isEmpty) {
            bsa bsaVar = (bsa) wz6Var.d;
            if (bsaVar.isActive()) {
                if (bsaVar.m >= 1024) {
                    long j3 = bsaVar.l;
                    bsaVar.i.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = bsaVar.g.a;
                    int i2 = bsaVar.f.a;
                    long j4 = bsaVar.m;
                    j2 = i == i2 ? egc.b0(j2, o, j4, RoundingMode.DOWN) : egc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (bsaVar.b * j2);
                }
            }
            ua3 ua3Var2 = this.w;
            j = ua3Var2.b + j2;
            ua3Var2.d = j2 - D;
        } else {
            ua3 ua3Var3 = this.w;
            j = ua3Var3.b + D + ua3Var3.d;
        }
        long j5 = ((xoa) wz6Var.c).l;
        long Z = egc.Z(((r00) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long Z2 = egc.Z(((r00) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += Z2;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new fe2(this, (byte) 25), 100L);
        }
        return Z;
    }

    public final n00 i(np4 np4Var) {
        n00 n00Var = new n00();
        n00Var.a = np4Var;
        n00Var.b = nz.i;
        n00Var.e = 0;
        n00Var.f = -1;
        n00Var.b = this.u;
        n00Var.d = this.i != 0;
        n00Var.c = this.W;
        n00Var.e = this.T;
        n00Var.g = this.Y;
        n00Var.f = this.X;
        n00 n00Var2 = new n00();
        n00Var2.a = (np4) n00Var.a;
        n00Var2.b = (nz) n00Var.b;
        n00Var2.c = (AudioDeviceInfo) n00Var.c;
        n00Var2.d = n00Var.d;
        n00Var2.e = n00Var.e;
        n00Var2.f = n00Var.f;
        n00Var2.g = n00Var.g;
        return n00Var2;
    }

    public final int j(np4 np4Var) {
        boolean z;
        if (!egc.N(np4Var.Q) || np4Var.Q == 2) {
            z = false;
        } else {
            mp4 a = np4Var.a();
            a.P = 2;
            np4Var = new np4(a);
            z = true;
        }
        byte b = ((m40) this.r).b(i(np4Var)).d;
        if (b != 1) {
            if (b != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long l() {
        if (!this.p.d()) {
            return this.C;
        }
        long j = this.B;
        long j2 = this.p.b;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fa, code lost:
    
        if (r5 == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x008c, code lost:
    
        if (o() == false) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(long j, int i, ByteBuffer byteBuffer) {
        long j2;
        ByteBuffer byteBuffer2 = this.L;
        u0f.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    r00 r00Var = (r00) this.p.e;
                    i((np4) this.o.d);
                    if (!((r00) this.o.e).equals(r00Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                k40 k40Var = this.t;
                if (k40Var != null && k40Var.c() && ((r00) this.p.e).k) {
                    this.t.e();
                    k40 k40Var2 = this.t;
                    np4 np4Var = (np4) this.p.c;
                    k40Var2.d(np4Var.R, np4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        uy0 uy0Var = this.k;
        if (!p) {
            try {
            } catch (t30 e) {
                if (e.a) {
                    throw e;
                }
                uy0Var.b(e);
                return false;
            }
        }
        uy0Var.c = null;
        uy0Var.a = -9223372036854775807L;
        uy0Var.b = -9223372036854775807L;
        if (this.H) {
            this.I = Math.max(0L, j);
            this.G = false;
            this.H = false;
            if (E()) {
                x();
            }
            a(j);
            if (this.R) {
                r();
            }
        }
        if (this.L == null) {
            u0f.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((r00) this.p.e).a, byteBuffer);
                    this.D = k;
                }
                if (this.v != null) {
                    if (e()) {
                        a(j);
                        this.v = null;
                    }
                    return false;
                }
                long j3 = this.I;
                xh2 xh2Var = this.p;
                j2 = -9223372036854775807L;
                long Z = egc.Z(((np4) xh2Var.c).P, (xh2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(Z - j) > 200000) {
                    u30 u30Var = this.n;
                    if (u30Var != null) {
                        StringBuilder o = tn8.o(Z, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        u30Var.g0(new v30(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - Z;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        u30 u30Var2 = this.n;
                        if (u30Var2 != null && j4 != 0) {
                            u30Var2.j0();
                        }
                    }
                    return false;
                }
                if (this.p.d()) {
                    this.z += byteBuffer.remaining();
                } else {
                    this.A = (this.D * i) + this.A;
                }
                this.L = byteBuffer;
                this.M = i;
                this.E = byteBuffer.remaining();
                this.F = 0L;
            }
            return true;
        }
        j2 = -9223372036854775807L;
        u(j);
        if (!this.L.hasRemaining()) {
            this.L = null;
            this.M = 0;
            return true;
        }
        k40 k40Var3 = this.t;
        n40 n40Var = k40Var3.e;
        long b = k40Var3.b();
        if (n40Var.v != j2 && b > 0) {
            n40Var.b.getClass();
            if (SystemClock.elapsedRealtime() - n40Var.v >= 200) {
                xjd.f("DefaultAudioSink", "Resetting stalled audio output");
                f();
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        if (!p()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.t.c() && this.Q) {
            return false;
        }
        long l = l();
        long a = this.t.a();
        k40 k40Var = this.t;
        k40Var.getClass();
        return l > egc.b0(a, (long) k40Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean o() {
        int b;
        k40 k40Var;
        boolean z;
        uy0 uy0Var = this.k;
        if (((Exception) uy0Var.c) != null) {
            ((m40) ((va3) uy0Var.d).r).getClass();
            synchronized (k40.s) {
                z = k40.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < uy0Var.b) {
                return false;
            }
        }
        try {
            k40Var = b((r00) this.p.e);
        } catch (t30 e) {
            r00 r00Var = (r00) this.p.e;
            int i = r00Var.f;
            boolean N = egc.N(r00Var.a);
            xh2 xh2Var = this.p;
            if (N) {
                b = ((r00) xh2Var.e).b * xh2Var.b;
            } else {
                int i2 = ((np4) xh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = kpe.b(((r00) xh2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            r00 r00Var2 = (r00) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(r00Var2.b, r00Var2.c, r00Var2.a));
            int i3 = this.p.b;
            if (i3 == -1) {
                i3 = 1;
            }
            while (i > max) {
                i = Math.max(max, i / 2);
                int i4 = i % i3;
                if (i4 != 0) {
                    i = (i3 - i4) + i;
                }
                q00 a = ((r00) this.p.e).a();
                a.f = i;
                r00 r00Var3 = new r00(a);
                try {
                    k40 b2 = b(r00Var3);
                    this.p = this.p.c(r00Var3);
                    k40Var = b2;
                } catch (t30 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((r00) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = k40Var;
        ta3 ta3Var = new ta3(this, (r00) this.p.e);
        this.j = ta3Var;
        k40Var.i.a(ta3Var);
        if (this.t.c()) {
            xh2 xh2Var2 = this.p;
            if (((r00) xh2Var2.e).k) {
                k40 k40Var2 = this.t;
                np4 np4Var = (np4) xh2Var2.c;
                k40Var2.d(np4Var.R, np4Var.S);
            }
        }
        sj8 sj8Var = this.m;
        if (sj8Var != null) {
            this.t.f(sj8Var);
        }
        if (p()) {
            this.t.a.setVolume(this.K);
        }
        this.V.getClass();
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        boolean z2 = audioSessionId != this.T;
        this.T = audioSessionId;
        u30 u30Var = this.n;
        if (u30Var != null) {
            Object obj = this.p.e;
            u30Var.L(new sh5((byte) 14));
            if (z2) {
                this.U = true;
                xh2 xh2Var3 = this.p;
                q00 a2 = ((r00) xh2Var3.e).a();
                a2.h = this.T;
                this.p = xh2Var3.c(new r00(a2));
                xh2 xh2Var4 = this.o;
                if (xh2Var4 != null) {
                    q00 a3 = ((r00) xh2Var4.e).a();
                    a3.h = this.T;
                    this.o = xh2Var4.c(new r00(a3));
                }
                this.n.d(this.T);
            }
        }
        return true;
    }

    public final boolean p() {
        return this.t != null;
    }

    public final void q() {
        this.R = false;
        if (p()) {
            k40 k40Var = this.t;
            n40 n40Var = k40Var.e;
            n40Var.e();
            if (n40Var.u == -9223372036854775807L) {
                n40Var.h.a(0);
            }
            n40Var.w = n40Var.a();
            if (!k40Var.j || k40Var.c()) {
                k40Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            k40 k40Var = this.t;
            n40 n40Var = k40Var.e;
            if (n40Var.u != -9223372036854775807L) {
                n40Var.b.getClass();
                n40Var.u = egc.T(SystemClock.elapsedRealtime());
            }
            n40Var.j = egc.Z(n40Var.e, n40Var.a());
            n40Var.h.a(0);
            if (!k40Var.j || k40Var.c()) {
                k40Var.a.play();
            }
        }
    }

    public final void s() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.t.c()) {
            this.Q = false;
        }
        k40 k40Var = this.t;
        if (k40Var.j) {
            return;
        }
        k40Var.j = true;
        n40 n40Var = k40Var.e;
        long b = k40Var.b();
        n40Var.w = n40Var.a();
        n40Var.b.getClass();
        n40Var.u = egc.T(SystemClock.elapsedRealtime());
        n40Var.x = b;
        k40Var.a.stop();
        k40Var.o = 0;
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long j) {
        ByteBuffer byteBuffer;
        d(j);
        if (this.N == null) {
            if (!this.q.c()) {
                ByteBuffer byteBuffer2 = this.L;
                if (byteBuffer2 != null) {
                    B(byteBuffer2);
                    d(j);
                    return;
                }
                return;
            }
            while (!this.q.b()) {
                do {
                    k20 k20Var = this.q;
                    if (k20Var.c()) {
                        ByteBuffer byteBuffer3 = k20Var.c[k20Var.a()];
                        if (byteBuffer3.hasRemaining()) {
                            byteBuffer = byteBuffer3;
                        } else {
                            k20Var.d(p20.a);
                            byteBuffer = k20Var.c[k20Var.a()];
                        }
                    } else {
                        byteBuffer = p20.a;
                    }
                    if (byteBuffer.hasRemaining()) {
                        B(byteBuffer);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer4 = this.L;
                        if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                            return;
                        }
                        k20 k20Var2 = this.q;
                        ByteBuffer byteBuffer5 = this.L;
                        if (k20Var2.c() && !k20Var2.d) {
                            k20Var2.d(byteBuffer5);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        xh2 xh2Var = this.p;
        if (xh2Var != null) {
            xh2 xh2Var2 = this.o;
            if (xh2Var2 != null) {
                this.p = xh2Var2;
                this.o = null;
                xh2Var = xh2Var2;
            }
            try {
                this.p = this.p.c(((m40) this.r).c(i((np4) xh2Var.d)));
            } catch (m00 e) {
                qja.k(new s30(e, (np4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        qq5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((p20) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        k20 k20Var = this.q;
        if (k20Var != null) {
            yc9 yc9Var = k20Var.a;
            for (int i = 0; i < yc9Var.d; i++) {
                p20 p20Var = (p20) yc9Var.get(i);
                p20Var.c(n20.d);
                p20Var.reset();
            }
            k20Var.b.clear();
            k20Var.c = new ByteBuffer[0];
            l20 l20Var = l20.e;
            k20Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            k40 k40Var = this.t;
            yi8 yi8Var = this.x;
            AudioTrack audioTrack = k40Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(egc.h(yi8Var.a, 0.1f, 8.0f)).setPitch(egc.h(yi8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                xjd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            n40 n40Var = k40Var.e;
            n40Var.i = audioTrack.getPlaybackParams().getSpeed();
            n40Var.h.a(0);
            n40Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new yi8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(s00 s00Var) {
        if (s00Var.equals(this.r)) {
            return;
        }
        ((m40) this.r).d();
        this.r = s00Var;
        sa3 sa3Var = this.s;
        if (sa3Var != null) {
            m40 m40Var = (m40) s00Var;
            m40Var.f();
            ka6 ka6Var = m40Var.e;
            if (ka6Var == null) {
                ka6Var = new ka6(Thread.currentThread());
                m40Var.e = ka6Var;
            }
            ka6Var.a(sa3Var);
        }
        v();
    }

    public final void z(int i) {
        if (this.U) {
            if (this.T != i) {
                return;
            } else {
                this.U = false;
            }
        }
        if (this.T != i) {
            this.T = i;
            this.S = i != 0;
            v();
        }
    }
}
