// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yr7 {
    public static final long t = lbf.X(500);
    public final String a;
    public final cf3 b;
    public final sw9 c;
    public final SparseArray d;
    public final et4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public ur7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public yr7(String str, cf3 cf3Var, sw9 sw9Var, int i, et4 et4Var) {
        this.a = str;
        this.b = cf3Var;
        this.c = sw9Var;
        boolean z = false;
        wyh.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && et4Var == null) || (i == 1 && et4Var != null)) {
            z = true;
        }
        wyh.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = et4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static xr7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        xr7 xr7Var = (xr7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            xr7 xr7Var2 = (xr7) sparseArray.valueAt(i);
            if (xr7Var2.f < xr7Var.f) {
                xr7Var = xr7Var2;
            }
        }
        return xr7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(et4 et4Var) {
        int i;
        String str = et4Var.t;
        int h = xn7.h(str);
        int i2 = 0;
        wyh.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            dt4 a = et4Var.a();
            a.F = (et4Var.G + this.r) % 360;
            et4Var = new et4(a);
            if (this.m == 1) {
                et4 et4Var2 = this.e;
                et4Var2.getClass();
                boolean c = et4Var.c(et4Var2);
                List list = et4Var.w;
                List list2 = et4Var2.w;
                if (!c) {
                    if (Objects.equals(et4Var2.t, "video/avc") && Objects.equals(et4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = thg.a;
                                        if (i4 < 4) {
                                            if (bArr[i4] != bArr3[i4]) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        } else if ((bArr[4] & 31) == 7 && bArr[5] != 0) {
                                            if (bArr2[7] < bArr[7]) {
                                                list = list2;
                                            }
                                        }
                                    }
                                } else if (i3 != 7 && bArr[i3] != bArr2[i3]) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    list = null;
                }
                if (list == null) {
                    throw new wr7("Switching to MUXER_MODE_APPEND will fail.");
                }
                dt4 a2 = et4Var.a();
                a2.v = list;
                et4Var = new et4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            wyh.p("The track count should be set before the formats are added.", i5 > 0);
            wyh.p("All track formats have already been added.", this.d.size() < i5);
            wyh.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            ur7 ur7Var = this.l;
            if (ur7Var == null) {
                cf3 cf3Var = this.b;
                String str2 = this.a;
                Object obj = cf3Var.b;
                try {
                    df3 df3Var = new df3(new xv5(new rp7(new wg4(new FileOutputStream(str2)))));
                    this.l = df3Var;
                    ur7Var = df3Var;
                } catch (FileNotFoundException e) {
                    throw new vr7("Error creating file output stream", e);
                }
            }
            xr7 xr7Var = new xr7(ur7Var.k(et4Var), et4Var);
            if (h == 1 && (i = et4Var.R) > 0) {
                this.q = lbf.g0(i, 1000000L, et4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, xr7Var);
            lbf.M(h);
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            if (et4Var.m != null) {
                while (true) {
                    mn7[] mn7VarArr = et4Var.m.a;
                    if (i2 >= mn7VarArr.length) {
                        break;
                    }
                    this.l.g(mn7VarArr[i2]);
                    i2++;
                }
            }
            if (this.d.size() == i5) {
                this.f = true;
                return;
            }
            return;
        }
        if (h != 2) {
            if (h == 1) {
                wyh.q(this.d.indexOfKey(1) >= 0);
                et4 et4Var3 = ((xr7) this.d.get(1)).a;
                if (!Objects.equals(et4Var3.t, et4Var.t)) {
                    throw new wr7("Audio format mismatch - sampleMimeType: " + et4Var3.t + " != " + et4Var.t);
                }
                if (et4Var3.N != et4Var.N) {
                    throw new wr7("Audio format mismatch - channelCount: " + et4Var3.N + " != " + et4Var.N);
                }
                if (et4Var3.P == et4Var.P) {
                    if (!et4Var3.c(et4Var)) {
                        throw new wr7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new wr7("Audio format mismatch - sampleRate: " + et4Var3.P + " != " + et4Var.P);
            }
            return;
        }
        wyh.q(this.d.indexOfKey(2) >= 0);
        et4 et4Var4 = ((xr7) this.d.get(2)).a;
        if (!Objects.equals(et4Var4.t, et4Var.t)) {
            throw new wr7("Video format mismatch - sampleMimeType: " + et4Var4.t + " != " + et4Var.t);
        }
        if (et4Var4.A != et4Var.A) {
            throw new wr7("Video format mismatch - width: " + et4Var4.A + " != " + et4Var.A);
        }
        if (et4Var4.B != et4Var.B) {
            throw new wr7("Video format mismatch - height: " + et4Var4.B + " != " + et4Var.B);
        }
        if (et4Var4.G == et4Var.G) {
            et4 et4Var5 = this.e;
            et4Var5.getClass();
            if (!et4Var.c(et4Var5)) {
                throw new wr7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new wr7("Video format mismatch - rotationDegrees: " + et4Var4.G + " != " + et4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        ur7 ur7Var = this.l;
        if (ur7Var != null) {
            try {
                ur7Var.close();
            } catch (vr7 e) {
                if (i == 1) {
                    String message = e.getMessage();
                    message.getClass();
                    if (message.equals("Failed to stop the MediaMuxer")) {
                        return;
                    }
                }
                throw e;
            }
        }
        if (i == 0) {
            long length = new File(this.a).length();
            if (length <= 0) {
                length = -1;
            }
            db4 db4Var = ((sd3) this.c.b).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            wyh.d(length, "Invalid file size = %s", z);
            db4Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((wv5) this.b.b).a(xn7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (xn7.h(r4.a.t) != r11) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if ((r14 - r10.i) <= r6) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(int i, ByteBuffer byteBuffer, boolean z, long j) {
        Object[] objArr;
        wyh.f(this.d.indexOfKey(i) >= 0);
        xr7 xr7Var = (xr7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((xr7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    xr7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    xr7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            lbf.M(i);
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            if (i == 2) {
                if (this.p == -9223372036854775807L) {
                    this.p = j;
                }
            } else if (i == 1) {
                j -= this.q;
            }
            if (objArr != true) {
                return false;
            }
            if (xr7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    wyh.q(this.p != -9223372036854775807L);
                    tgg.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                xr7Var.c = j;
            }
            xr7Var.e++;
            xr7Var.d += byteBuffer.remaining();
            xr7Var.f = Math.max(xr7Var.f, j);
            h1f h1fVar = (h1f) ((sd3) this.c.b).h.b;
            a89 a89Var = h1fVar.t;
            if (a89Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) a89Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                a89Var.d = ((ScheduledExecutorService) a89Var.b).schedule(new wvf((tlb) a89Var.c, (byte) 4), a89Var.a, TimeUnit.MILLISECONDS);
            } else {
                wyh.q(((long) h1fVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(xr7Var.b, byteBuffer, new q21(j, byteBuffer.remaining(), z ? 1 : 0));
            lbf.M(i);
            nb3.b();
            this.h = i;
            return true;
        }
        objArr = false;
        lbf.M(i);
        LinkedHashMap linkedHashMap2 = nb3.a;
        synchronized (nb3.class) {
        }
    }
}
