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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xx7 {
    public static final long t = ghe.X(500);
    public final String a;
    public final kb5 b;
    public final kb5 c;
    public final SparseArray d;
    public final cx4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public tx7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    /* JADX WARN: Multi-variable type inference failed */
    public xx7(String str, kb5 kb5Var, kb5 kb5Var2, int i, cx4 cx4Var) {
        this.a = str;
        this.b = kb5Var;
        this.c = kb5Var2;
        boolean z = false;
        i4h.f(i == 0 || i == 1);
        this.m = i;
        if ((i == 0 && cx4Var == null) || (i == 1 && cx4Var != null)) {
            z = true;
        }
        i4h.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z);
        this.e = cx4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static wx7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        wx7 wx7Var = (wx7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            wx7 wx7Var2 = (wx7) sparseArray.valueAt(i);
            if (wx7Var2.f < wx7Var.f) {
                wx7Var = wx7Var2;
            }
        }
        return wx7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(cx4 cx4Var) {
        int i;
        String str = cx4Var.t;
        int h = vt7.h(str);
        int i2 = 0;
        i4h.h(h == 1 || h == 2, "Unsupported track format: %s", str);
        if (h == 2) {
            bx4 a = cx4Var.a();
            a.F = (cx4Var.G + this.r) % 360;
            cx4Var = new cx4(a);
            if (this.m == 1) {
                cx4 cx4Var2 = this.e;
                cx4Var2.getClass();
                boolean c = cx4Var.c(cx4Var2);
                List list = cx4Var.w;
                List list2 = cx4Var2.w;
                if (!c) {
                    if (Objects.equals(cx4Var2.t, "video/avc") && Objects.equals(cx4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= bArr.length) {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = rnf.a;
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
                    throw new vx7("Switching to MUXER_MODE_APPEND will fail.");
                }
                bx4 a2 = cx4Var.a();
                a2.v = list;
                cx4Var = new cx4(a2);
            }
        }
        if (this.m != 2) {
            int i5 = this.s;
            i4h.p("The track count should be set before the formats are added.", i5 > 0);
            i4h.p("All track formats have already been added.", this.d.size() < i5);
            i4h.o(h, "There is already a track of type %s", !(this.d.indexOfKey(h) >= 0));
            tx7 tx7Var = this.l;
            if (tx7Var == null) {
                kb5 kb5Var = this.b;
                String str2 = this.a;
                Object obj = kb5Var.a;
                try {
                    wh3 wh3Var = new wh3(new l16(new pv7(new ok4(new FileOutputStream(str2)))));
                    this.l = wh3Var;
                    tx7Var = wh3Var;
                } catch (FileNotFoundException e) {
                    throw new ux7("Error creating file output stream", e);
                }
            }
            wx7 wx7Var = new wx7(tx7Var.k(cx4Var), cx4Var);
            if (h == 1 && (i = cx4Var.R) > 0) {
                this.q = ghe.g0(i, 1000000L, cx4Var.P, RoundingMode.FLOOR);
            }
            this.d.put(h, wx7Var);
            ghe.M(h);
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
            if (cx4Var.m != null) {
                while (true) {
                    kt7[] kt7VarArr = cx4Var.m.a;
                    if (i2 >= kt7VarArr.length) {
                        break;
                    }
                    this.l.g(kt7VarArr[i2]);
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
                i4h.q(this.d.indexOfKey(1) >= 0);
                cx4 cx4Var3 = ((wx7) this.d.get(1)).a;
                if (!Objects.equals(cx4Var3.t, cx4Var.t)) {
                    throw new vx7("Audio format mismatch - sampleMimeType: " + cx4Var3.t + " != " + cx4Var.t);
                }
                if (cx4Var3.N != cx4Var.N) {
                    throw new vx7("Audio format mismatch - channelCount: " + cx4Var3.N + " != " + cx4Var.N);
                }
                if (cx4Var3.P == cx4Var.P) {
                    if (!cx4Var3.c(cx4Var)) {
                        throw new vx7("Audio format mismatch - initializationData.");
                    }
                    return;
                }
                throw new vx7("Audio format mismatch - sampleRate: " + cx4Var3.P + " != " + cx4Var.P);
            }
            return;
        }
        i4h.q(this.d.indexOfKey(2) >= 0);
        cx4 cx4Var4 = ((wx7) this.d.get(2)).a;
        if (!Objects.equals(cx4Var4.t, cx4Var.t)) {
            throw new vx7("Video format mismatch - sampleMimeType: " + cx4Var4.t + " != " + cx4Var.t);
        }
        if (cx4Var4.A != cx4Var.A) {
            throw new vx7("Video format mismatch - width: " + cx4Var4.A + " != " + cx4Var.A);
        }
        if (cx4Var4.B != cx4Var.B) {
            throw new vx7("Video format mismatch - height: " + cx4Var4.B + " != " + cx4Var.B);
        }
        if (cx4Var4.G == cx4Var.G) {
            cx4 cx4Var5 = this.e;
            cx4Var5.getClass();
            if (!cx4Var.c(cx4Var5)) {
                throw new vx7("The initialization data of the newly added track format doesn't match appendVideoFormat.");
            }
            return;
        }
        throw new vx7("Video format mismatch - rotationDegrees: " + cx4Var4.G + " != " + cx4Var.G);
    }

    public final void b(int i) {
        boolean z = true;
        if (i == 0 && this.m == 1) {
            return;
        }
        this.f = false;
        tx7 tx7Var = this.l;
        if (tx7Var != null) {
            try {
                tx7Var.close();
            } catch (ux7 e) {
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
            re4 re4Var = ((og3) this.c.a).o;
            if (length <= 0 && length != -1) {
                z = false;
            }
            i4h.d(length, "Invalid file size = %s", z);
            re4Var.c = length;
        }
    }

    public final boolean d(String str) {
        return ((k16) this.b.a).a(vt7.h(str)).contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (vt7.h(r4.a.t) != r11) goto L14;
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
        i4h.f(this.d.indexOfKey(i) >= 0);
        wx7 wx7Var = (wx7) this.d.get(i);
        SparseArray sparseArray = this.d;
        if (this.f) {
            if (sparseArray.size() != 1) {
                long j2 = j - ((wx7) sparseArray.get(i)).f;
                long j3 = t;
                if (j2 > j3) {
                    wx7 c = c(sparseArray);
                    c.getClass();
                }
                if (i != this.h) {
                    wx7 c2 = c(sparseArray);
                    c2.getClass();
                    this.i = c2.f;
                }
            }
            objArr = true;
            ghe.M(i);
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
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
            if (wx7Var.e == 0) {
                if (i == 2 && this.d.indexOfKey(1) >= 0 && j > 0) {
                    i4h.q(this.p != -9223372036854775807L);
                    rmf.g("MuxerWrapper", "Shifting first video timestamp from " + j + " to zero.");
                    j = 0L;
                }
                wx7Var.c = j;
            }
            wx7Var.e++;
            wx7Var.d += byteBuffer.remaining();
            wx7Var.f = Math.max(wx7Var.f, j);
            c7e c7eVar = (c7e) ((og3) this.c.a).h.b;
            hf9 hf9Var = c7eVar.t;
            if (hf9Var != null) {
                ScheduledFuture scheduledFuture = (ScheduledFuture) hf9Var.d;
                scheduledFuture.getClass();
                scheduledFuture.cancel(false);
                hf9Var.d = ((ScheduledExecutorService) hf9Var.b).schedule(new mre((ryb) hf9Var.c, (byte) 23), hf9Var.a, TimeUnit.MILLISECONDS);
            } else {
                i4h.q(((long) c7eVar.e) == -9223372036854775807L);
            }
            this.l.getClass();
            this.l.h(wx7Var.b, byteBuffer, new r31(j, byteBuffer.remaining(), z ? 1 : 0));
            ghe.M(i);
            je3.b();
            this.h = i;
            return true;
        }
        objArr = false;
        ghe.M(i);
        LinkedHashMap linkedHashMap2 = je3.a;
        synchronized (je3.class) {
        }
    }
}
