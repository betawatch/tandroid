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
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y93 implements u50 {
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
    public rc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final qg2 b;
    public boolean b0;
    public final bj1 c;
    public long c0;
    public final edf d;
    public long d0;
    public final i0f e;
    public Handler e0;
    public final i0f f;
    public final da9 g;
    public final ArrayDeque h;
    public byte i;
    public w93 j;
    public final tz0 k;
    public final tz0 l;
    public yi8 m;
    public r50 n;
    public bh2 o;
    public bh2 p;
    public f40 q;
    public o20 r;
    public v93 s;
    public h60 t;
    public h10 u;
    public x93 v;
    public x93 w;
    public di8 x;
    public boolean y;
    public long z;

    public y93(x40 x40Var) {
        int deviceId;
        Context context = (Context) x40Var.b;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = h10.i;
        this.b = (qg2) x40Var.d;
        this.i = (byte) 0;
        this.r = (j60) x40Var.f;
        bj1 bj1Var = new bj1();
        this.c = bj1Var;
        edf edfVar = new edf();
        edfVar.m = ojf.b;
        this.d = edfVar;
        this.e = new i0f((byte) 1);
        this.f = new i0f((byte) 0);
        this.g = xp5.v(edfVar, bj1Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new rc0();
        di8 di8Var = di8.d;
        this.w = new x93(di8Var, 0L, 0L);
        this.x = di8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new tz0(this);
        this.l = new tz0(this);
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
            return (int) ((h6i.b(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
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
                    String str = ojf.a;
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
                                        r28.d();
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
                            r28.d();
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
                                    String str2 = ojf.a;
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
                            return vl7.e(new ue1(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            fce.b(dja.j(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return le3.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] << 8;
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

    public final void A(rc0 rc0Var) {
        if (this.V.equals(rc0Var)) {
            return;
        }
        rc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = rc0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00e3, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x017d, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b8, code lost:
    
        if (r9 < 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00eb, code lost:
    
        r9 = r9 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e5, code lost:
    
        r9 = (-r9) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d1, code lost:
    
        if (r9 < 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0184, code lost:
    
        r9 = r9 * 2.1474836E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017f, code lost:
    
        r9 = (-r9) * (-2.1474836E9f);
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        byte b;
        int i2;
        int i3;
        float i4;
        float f;
        double max;
        double d;
        d7i.q(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.d()) {
                int s = (int) ojf.s(((n20) this.p.e).b, ojf.X(20L));
                long l = l();
                long j = s;
                if (l < j) {
                    bh2 bh2Var = this.p;
                    int i5 = ((n20) bh2Var.e).a;
                    int i6 = bh2Var.b;
                    int i7 = (int) l;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < s) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    i4 = ojf.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                } else if (i5 == 21) {
                                    i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i5 != 22) {
                                    if (i5 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i5 == 1342177280) {
                                        i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                        i2 = (byteBuffer.get() & 255) << 8;
                                    } else if (i5 != 1610612736) {
                                        if (i5 == 1879048192) {
                                            max = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        } else if (i5 == 1895825408) {
                                            i4 = ojf.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        } else {
                                            if (i5 != 1912602624) {
                                                fce.a();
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
                            int i8 = (int) ((i3 * i7) / j);
                            if (i5 != 2) {
                                byteBuffer2.put((byte) (i8 >> 16));
                                byteBuffer2.put((byte) (i8 >> 24));
                            } else if (i5 == 3) {
                                byteBuffer2.put((byte) ((i8 >> 24) + 128));
                            } else if (i5 != 4) {
                                if (i5 == 21) {
                                    byteBuffer2.put((byte) (i8 >> 8));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 24));
                                } else if (i5 == 22) {
                                    byteBuffer2.put((byte) i8);
                                    byteBuffer2.put((byte) (i8 >> 8));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 24));
                                } else if (i5 == 268435456) {
                                    byteBuffer2.put((byte) (i8 >> 24));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                } else if (i5 == 1342177280) {
                                    byteBuffer2.put((byte) (i8 >> 24));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 8));
                                } else if (i5 == 1610612736) {
                                    byteBuffer2.put((byte) (i8 >> 24));
                                    byteBuffer2.put((byte) (i8 >> 16));
                                    byteBuffer2.put((byte) (i8 >> 8));
                                    byteBuffer2.put((byte) i8);
                                } else if (i5 != 1879048192) {
                                    if (i5 == 1895825408) {
                                        byteBuffer2.putInt(Integer.reverseBytes(Float.floatToIntBits(i8 < 0 ? (-i8) / (-2.1474836E9f) : i8 / 2.1474836E9f)));
                                    } else {
                                        if (i5 != 1912602624) {
                                            fce.a();
                                            return;
                                        }
                                        byteBuffer2.putLong(Long.reverseBytes(Double.doubleToLongBits(i8 < 0 ? (-i8) / (-2.147483648E9d) : i8 / 2.147483647E9d)));
                                    }
                                } else if (i8 < 0) {
                                    byteBuffer2.putDouble((-i8) / (-2.147483648E9d));
                                } else {
                                    byteBuffer2.putDouble(i8 / 2.147483647E9d);
                                }
                            } else if (i8 < 0) {
                                byteBuffer2.putFloat((-i8) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i8 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != position + i6) {
                                i7++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i82 = (int) ((i3 * i7) / j);
                        if (i5 != 2) {
                        }
                        if (byteBuffer.position() != position + i6) {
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

    public final void C(di8 di8Var) {
        if (E()) {
            this.x = di8Var;
            x();
            return;
        }
        di8 di8Var2 = new di8(ojf.i(di8Var.a, 0.1f, 8.0f), ojf.i(di8Var.b, 0.1f, 8.0f));
        this.x = di8Var2;
        x93 x93Var = new x93(di8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = x93Var;
        } else {
            this.w = x93Var;
        }
    }

    public final void D(long j) {
        long j2;
        bh2 bh2Var = this.p;
        this.q = (f40) bh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((dze) bh2Var.g) != dze.a && bh2Var.h != null) {
                aze azeVar = new aze();
                bh2 bh2Var2 = this.p;
                ((dze) bh2Var2.g).g(bh2Var2.h, azeVar);
                j2 += azeVar.e;
            }
        }
        f40 f40Var = this.q;
        h40 h40Var = new h40((byte) 0);
        bh2 bh2Var3 = this.p;
        h40Var.b = (dze) bh2Var3.g;
        h40Var.c = bh2Var3.h;
        h40Var.a = j2;
        f40Var.b(h40Var.a());
    }

    public final boolean E() {
        bh2 bh2Var = this.p;
        return bh2Var != null && ((n20) bh2Var.e).j;
    }

    public final void a(long j) {
        di8 di8Var;
        boolean E = E();
        boolean z = false;
        qg2 qg2Var = this.b;
        if (E) {
            di8Var = di8.d;
        } else {
            if (this.Y || !this.p.d()) {
                di8Var = di8.d;
            } else {
                int i = ((wo4) this.p.c).Q;
                di8Var = this.x;
                pma pmaVar = (pma) qg2Var.d;
                float f = di8Var.a;
                d7i.f(f > 0.0f);
                if (pmaVar.d != f) {
                    pmaVar.d = f;
                    pmaVar.j = true;
                }
                float f2 = di8Var.b;
                d7i.f(f2 > 0.0f);
                if (pmaVar.e != f2) {
                    pmaVar.e = f2;
                    pmaVar.j = true;
                }
            }
            this.x = di8Var;
        }
        di8 di8Var2 = di8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((wo4) this.p.c).Q;
            z = this.y;
            ((aja) qg2Var.c).j = z;
        }
        this.y = z;
        this.h.add(new x93(di8Var2, Math.max(0L, j), ojf.e0(((n20) this.p.e).b, l())));
        D(j);
        r50 r50Var = this.n;
        if (r50Var != null) {
            r50Var.j(this.y);
        }
    }

    public final h60 b(n20 n20Var) {
        try {
            return ((j60) this.r).a(n20Var);
        } catch (l20 e) {
            q50 q50Var = new q50(n20Var.b, n20Var.c, n20Var.a, n20Var.f, (wo4) this.p.c, n20Var.e, e);
            r50 r50Var = this.n;
            if (r50Var == null) {
                throw q50Var;
            }
            r50Var.y0(q50Var);
            throw q50Var;
        }
    }

    public final void c(o50 o50Var) {
        int i;
        int i2;
        f40 f40Var;
        wo4 wo4Var;
        if (this.s == null && this.a != null) {
            v93 v93Var = new v93(this);
            this.s = v93Var;
            j60 j60Var = (j60) this.r;
            j60Var.f();
            m96 m96Var = j60Var.e;
            if (m96Var == null) {
                m96Var = new m96(Thread.currentThread());
                j60Var.e = m96Var;
            }
            m96Var.a(v93Var);
        }
        wo4 wo4Var2 = o50Var.a;
        String str = wo4Var2.t;
        int i3 = wo4Var2.N;
        int i4 = wo4Var2.Q;
        if ("audio/raw".equals(str)) {
            d7i.f(ojf.P(i4));
            int w = ojf.w(i4) * i3;
            vp5 vp5Var = new vp5(4);
            vp5Var.d(this.g);
            vp5Var.c(this.e);
            vp5Var.f((k40[]) this.b.b);
            f40 f40Var2 = new f40(vp5Var.g());
            if (f40Var2.equals(this.q)) {
                f40Var2 = this.q;
            }
            int i5 = wo4Var2.R;
            int i6 = wo4Var2.S;
            edf edfVar = this.d;
            edfVar.i = i5;
            edfVar.j = i6;
            this.c.i = o50Var.b;
            try {
                g40 a = f40Var2.a(new g40(wo4Var2));
                int i7 = a.b;
                int i8 = a.c;
                vo4 a2 = wo4Var2.a();
                a2.P = i8;
                a2.O = a.a;
                a2.M = i7;
                a2.N = i7 == i3 ? wo4Var2.O : -1;
                wo4 wo4Var3 = new wo4(a2);
                int w2 = ojf.w(i8) * i7;
                i = w;
                i2 = w2;
                f40Var = f40Var2;
                wo4Var = wo4Var3;
            } catch (j40 e) {
                throw new p50(e, wo4Var2);
            }
        } else {
            sn4 sn4Var = xp5.b;
            i = -1;
            i2 = -1;
            f40Var = new f40(da9.e);
            wo4Var = wo4Var2;
        }
        j20 i9 = i(wo4Var);
        wo4 wo4Var4 = (wo4) i9.a;
        try {
            n20 c = ((j60) this.r).c(i9);
            boolean z = c.e;
            if (c.a == 0) {
                throw new p50(wo4Var4, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (c.c == 0) {
                throw new p50(wo4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.a0 = false;
            dze dzeVar = o50Var.c;
            c17 c17Var = o50Var.d;
            bh2 bh2Var = new bh2(wo4Var2, wo4Var, i, i2, c, f40Var, dzeVar, c17Var != null ? c17Var.a : null);
            if (p()) {
                this.o = bh2Var;
            } else {
                this.p = bh2Var;
            }
        } catch (i20 e2) {
            throw new p50(e2, wo4Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(long j) {
        r50 r50Var;
        r50 r50Var2;
        boolean z;
        tz0 tz0Var = this.l;
        if (this.N == null) {
            return;
        }
        if (((Exception) tz0Var.c) != null) {
            ((j60) ((y93) tz0Var.d).r).getClass();
            synchronized (h60.s) {
                z = h60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < tz0Var.b) {
                return;
            }
        }
        int remaining = this.N.remaining();
        try {
            boolean g = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            tz0Var.c = null;
            tz0Var.a = -9223372036854775807L;
            tz0Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (r50Var2 = this.n) != null && !g && !this.b0) {
                    r50Var2.G();
                }
            }
            int remaining2 = remaining - this.N.remaining();
            if (this.p.d()) {
                this.B += remaining2;
            }
            bh2 bh2Var = this.p;
            if (g) {
                if (!bh2Var.d()) {
                    d7i.q(this.N == this.L);
                    this.C = ((this.D * this.M) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (bh2Var.d() || remaining2 <= 0) {
                return;
            }
            d7i.q(this.E > 0);
            long g0 = ojf.g0(this.E - this.N.remaining(), this.M * this.D, this.E, RoundingMode.CEILING);
            this.C += g0 - this.F;
            this.F = g0;
        } catch (h20 e) {
            boolean z2 = e.b;
            if (z2) {
                if (l() <= 0) {
                    if (this.t.c()) {
                        if (((n20) this.p.e).e) {
                            this.a0 = true;
                        }
                    }
                }
                t50 t50Var = new t50(e.a, (wo4) this.p.c, r2);
                r50Var = this.n;
                if (r50Var != null) {
                    r50Var.y0(t50Var);
                }
                if (!z2) {
                    throw t50Var;
                }
                tz0Var.b(t50Var);
                return;
            }
            r2 = false;
            t50 t50Var2 = new t50(e.a, (wo4) this.p.c, r2);
            r50Var = this.n;
            if (r50Var != null) {
            }
            if (!z2) {
            }
        }
    }

    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.q.f()) {
            d(Long.MIN_VALUE);
            return this.N == null;
        }
        this.q.h();
        u(Long.MIN_VALUE);
        return this.q.e() && ((byteBuffer = this.N) == null || !byteBuffer.hasRemaining());
    }

    public final void f() {
        c60 c60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new x93(this.x, 0L, 0L);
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
            bh2 bh2Var = this.o;
            if (bh2Var != null) {
                this.p = bh2Var;
                this.o = null;
            }
            h60 h60Var = this.t;
            if (h60Var.e.d.getPlayState() == 3) {
                h60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && h60Var.c()) {
                g60 g60Var = h60Var.h;
                g60Var.getClass();
                g60Var.a();
            }
            if (i >= 24 && (c60Var = h60Var.d) != null) {
                c60Var.b();
                h60Var.d = null;
            }
            AudioTrack audioTrack = h60Var.a;
            m96 m96Var = h60Var.i;
            Handler r = ojf.r(null);
            synchronized (h60.s) {
                ScheduledExecutorService scheduledExecutorService = h60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new cr2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    h60.t = scheduledExecutorService;
                }
                h60.u++;
                scheduledExecutorService.schedule(new ar6((Object) audioTrack, (Object) r, (Object) m96Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        tz0 tz0Var = this.l;
        tz0Var.c = null;
        tz0Var.a = -9223372036854775807L;
        tz0Var.b = -9223372036854775807L;
        tz0 tz0Var2 = this.k;
        tz0Var2.c = null;
        tz0Var2.a = -9223372036854775807L;
        tz0Var2.b = -9223372036854775807L;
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
            return ojf.e0(((n20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = swh.b(((n20) this.p.e).a);
        d7i.q(b != -2147483647);
        return ojf.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        if (!p() || this.H) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.t.a(), ojf.e0(((n20) this.p.e).b, l()));
        while (true) {
            arrayDeque = this.h;
            if (arrayDeque.isEmpty() || min < ((x93) arrayDeque.getFirst()).c) {
                break;
            }
            this.w = (x93) arrayDeque.remove();
        }
        x93 x93Var = this.w;
        long j2 = min - x93Var.c;
        long F = ojf.F(j2, x93Var.a.a);
        boolean isEmpty = arrayDeque.isEmpty();
        qg2 qg2Var = this.b;
        if (isEmpty) {
            pma pmaVar = (pma) qg2Var.d;
            if (pmaVar.isActive()) {
                if (pmaVar.o >= 1024) {
                    long j3 = pmaVar.n;
                    pmaVar.k.getClass();
                    long o = j3 - (r8.i.o() * (r8.j * r8.b));
                    int i = pmaVar.i.a;
                    int i2 = pmaVar.h.a;
                    long j4 = pmaVar.o;
                    j2 = i == i2 ? ojf.g0(j2, o, j4, RoundingMode.DOWN) : ojf.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                } else {
                    j2 = (long) (pmaVar.d * j2);
                }
            }
            x93 x93Var2 = this.w;
            j = x93Var2.b + j2;
            x93Var2.d = j2 - F;
        } else {
            x93 x93Var3 = this.w;
            j = x93Var3.b + F + x93Var3.d;
        }
        long j5 = ((aja) qg2Var.c).l;
        long e0 = ojf.e0(((n20) this.p.e).b, j5) + j;
        long j6 = this.c0;
        if (j5 > j6) {
            long e02 = ojf.e0(((n20) this.p.e).b, j5 - j6);
            this.c0 = j5;
            this.d0 += e02;
            Handler handler = this.e0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.e0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.e0.postDelayed(new w82(this, (byte) 29), 100L);
        }
        return e0;
    }

    public final j20 i(wo4 wo4Var) {
        j20 j20Var = new j20();
        j20Var.a = wo4Var;
        j20Var.b = h10.i;
        j20Var.e = 0;
        j20Var.f = -1;
        j20Var.b = this.u;
        j20Var.d = this.i != 0;
        j20Var.c = this.W;
        j20Var.e = this.T;
        j20Var.g = this.Y;
        j20Var.f = this.X;
        j20 j20Var2 = new j20();
        j20Var2.a = (wo4) j20Var.a;
        j20Var2.b = (h10) j20Var.b;
        j20Var2.c = (AudioDeviceInfo) j20Var.c;
        j20Var2.d = j20Var.d;
        j20Var2.e = j20Var.e;
        j20Var2.f = j20Var.f;
        j20Var2.g = j20Var.g;
        return j20Var2;
    }

    public final int j(wo4 wo4Var) {
        boolean z;
        if (!ojf.P(wo4Var.Q) || wo4Var.Q == 2) {
            z = false;
        } else {
            vo4 a = wo4Var.a();
            a.P = 2;
            wo4Var = new wo4(a);
            z = true;
        }
        byte b = ((j60) this.r).b(i(wo4Var)).d;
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
        d7i.f(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.o != null) {
            if (e()) {
                if (this.t != null) {
                    n20 n20Var = (n20) this.p.e;
                    i((wo4) this.o.d);
                    if (!((n20) this.o.e).equals(n20Var)) {
                        s();
                        if (!n()) {
                            f();
                            a(j);
                        }
                    }
                }
                this.p = this.o;
                this.o = null;
                h60 h60Var = this.t;
                if (h60Var != null && h60Var.c() && ((n20) this.p.e).k) {
                    this.t.e();
                    h60 h60Var2 = this.t;
                    wo4 wo4Var = (wo4) this.p.c;
                    h60Var2.d(wo4Var.R, wo4Var.S);
                    this.b0 = true;
                }
                a(j);
            }
            return false;
        }
        boolean p = p();
        tz0 tz0Var = this.k;
        if (!p) {
            try {
            } catch (q50 e) {
                if (e.a) {
                    throw e;
                }
                tz0Var.b(e);
                return false;
            }
        }
        tz0Var.c = null;
        tz0Var.a = -9223372036854775807L;
        tz0Var.b = -9223372036854775807L;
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
            d7i.f(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.p.d() && this.D == 0) {
                    int k = k(((n20) this.p.e).a, byteBuffer);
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
                bh2 bh2Var = this.p;
                j2 = -9223372036854775807L;
                long e0 = ojf.e0(((wo4) bh2Var.c).P, (bh2Var.d() ? this.z / this.p.a : this.A) - this.d.o) + j3;
                if (!this.G && Math.abs(e0 - j) > 200000) {
                    r50 r50Var = this.n;
                    if (r50Var != null) {
                        StringBuilder o = qm8.o(e0, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                        o.append(j);
                        r50Var.y0(new s50(o.toString()));
                    }
                    this.G = true;
                }
                if (this.G) {
                    if (e()) {
                        long j4 = j - e0;
                        this.I += j4;
                        this.G = false;
                        a(j);
                        r50 r50Var2 = this.n;
                        if (r50Var2 != null && j4 != 0) {
                            r50Var2.J0();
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
        h60 h60Var3 = this.t;
        k60 k60Var = h60Var3.e;
        long b = h60Var3.b();
        if (k60Var.v != j2 && b > 0) {
            k60Var.b.getClass();
            if (SystemClock.elapsedRealtime() - k60Var.v >= 200) {
                dog.g("DefaultAudioSink", "Resetting stalled audio output");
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
        h60 h60Var = this.t;
        h60Var.getClass();
        return l > ojf.s(h60Var.a.getSampleRate(), a);
    }

    public final boolean o() {
        int b;
        h60 h60Var;
        boolean z;
        tz0 tz0Var = this.k;
        if (((Exception) tz0Var.c) != null) {
            ((j60) ((y93) tz0Var.d).r).getClass();
            synchronized (h60.s) {
                z = h60.u > 0;
            }
            if (z || SystemClock.elapsedRealtime() < tz0Var.b) {
                return false;
            }
        }
        try {
            h60Var = b((n20) this.p.e);
        } catch (q50 e) {
            n20 n20Var = (n20) this.p.e;
            int i = n20Var.f;
            boolean P = ojf.P(n20Var.a);
            bh2 bh2Var = this.p;
            if (P) {
                b = ((n20) bh2Var.e).b * bh2Var.b;
            } else {
                int i2 = ((wo4) bh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = swh.b(((n20) bh2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            n20 n20Var2 = (n20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(n20Var2.b, n20Var2.c, n20Var2.a));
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
                m20 a = ((n20) this.p.e).a();
                a.f = i;
                n20 n20Var3 = new n20(a);
                try {
                    h60 b2 = b(n20Var3);
                    this.p = this.p.c(n20Var3);
                    h60Var = b2;
                } catch (q50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (!((n20) this.p.e).e) {
                throw e;
            }
            this.a0 = true;
            throw e;
        }
        this.t = h60Var;
        w93 w93Var = new w93(this, (n20) this.p.e);
        this.j = w93Var;
        h60Var.i.a(w93Var);
        if (this.t.c()) {
            bh2 bh2Var2 = this.p;
            if (((n20) bh2Var2.e).k) {
                h60 h60Var2 = this.t;
                wo4 wo4Var = (wo4) bh2Var2.c;
                h60Var2.d(wo4Var.R, wo4Var.S);
            }
        }
        yi8 yi8Var = this.m;
        if (yi8Var != null) {
            this.t.f(yi8Var);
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
        r50 r50Var = this.n;
        if (r50Var != null) {
            Object obj = this.p.e;
            r50Var.m0(new hjh((byte) 14));
            if (z2) {
                this.U = true;
                bh2 bh2Var3 = this.p;
                m20 a2 = ((n20) bh2Var3.e).a();
                a2.h = this.T;
                this.p = bh2Var3.c(new n20(a2));
                bh2 bh2Var4 = this.o;
                if (bh2Var4 != null) {
                    m20 a3 = ((n20) bh2Var4.e).a();
                    a3.h = this.T;
                    this.o = bh2Var4.c(new n20(a3));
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
            h60 h60Var = this.t;
            k60 k60Var = h60Var.e;
            k60Var.e();
            if (k60Var.u == -9223372036854775807L) {
                k60Var.h.a(0);
            }
            k60Var.w = k60Var.a();
            if (!h60Var.j || h60Var.c()) {
                h60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            h60 h60Var = this.t;
            k60 k60Var = h60Var.e;
            if (k60Var.u != -9223372036854775807L) {
                k60Var.b.getClass();
                k60Var.u = ojf.X(SystemClock.elapsedRealtime());
            }
            k60Var.j = ojf.e0(k60Var.e, k60Var.a());
            k60Var.h.a(0);
            if (!h60Var.j || h60Var.c()) {
                h60Var.a.play();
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
        h60 h60Var = this.t;
        if (h60Var.j) {
            return;
        }
        h60Var.j = true;
        k60 k60Var = h60Var.e;
        long b = h60Var.b();
        k60Var.w = k60Var.a();
        k60Var.b.getClass();
        k60Var.u = ojf.X(SystemClock.elapsedRealtime());
        k60Var.x = b;
        h60Var.a.stop();
        h60Var.o = 0;
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long j) {
        d(j);
        if (this.N == null) {
            if (!this.q.f()) {
                ByteBuffer byteBuffer = this.L;
                if (byteBuffer != null) {
                    B(byteBuffer);
                    d(j);
                    return;
                }
                return;
            }
            while (!this.q.e()) {
                do {
                    ByteBuffer d = this.q.d();
                    if (d.hasRemaining()) {
                        B(d);
                        d(j);
                    } else {
                        ByteBuffer byteBuffer2 = this.L;
                        if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                            return;
                        } else {
                            this.q.i(this.L);
                        }
                    }
                } while (this.N == null);
                return;
            }
        }
    }

    public final void v() {
        bh2 bh2Var = this.p;
        if (bh2Var != null) {
            bh2 bh2Var2 = this.o;
            if (bh2Var2 != null) {
                this.p = bh2Var2;
                this.o = null;
                bh2Var = bh2Var2;
            }
            try {
                this.p = this.p.c(((j60) this.r).c(i((wo4) bh2Var.d)));
            } catch (i20 e) {
                d7a.q(new p50(e, (wo4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        sn4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((k40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        f40 f40Var = this.q;
        if (f40Var != null) {
            f40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            h60 h60Var = this.t;
            di8 di8Var = this.x;
            AudioTrack audioTrack = h60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ojf.i(di8Var.a, 0.1f, 8.0f)).setPitch(ojf.i(di8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                dog.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            k60 k60Var = h60Var.e;
            k60Var.i = audioTrack.getPlaybackParams().getSpeed();
            k60Var.h.a(0);
            k60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new di8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(o20 o20Var) {
        if (o20Var.equals(this.r)) {
            return;
        }
        ((j60) this.r).d();
        this.r = o20Var;
        v93 v93Var = this.s;
        if (v93Var != null) {
            j60 j60Var = (j60) o20Var;
            j60Var.f();
            m96 m96Var = j60Var.e;
            if (m96Var == null) {
                m96Var = new m96(Thread.currentThread());
                j60Var.e = m96Var;
            }
            m96Var.a(v93Var);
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
