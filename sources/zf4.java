// default package

import android.graphics.Typeface;
import android.util.Pair;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zf4 {
    public static vu5 i1;
    public File A;
    public boolean A0;
    public final boolean B;
    public boolean B0;
    public long C;
    public final ArrayList C0;
    public long D;
    public ArrayList D0;
    public long E;
    public ArrayList E0;
    public long F;
    public ArrayList F0;
    public byte G;
    public File G0;
    public final byte[] H;
    public File H0;
    public int I;
    public File I0;
    public final int J;
    public File J0;
    public boolean K;
    public File K0;
    public long L;
    public boolean L0;
    public ArrayList M;
    public final String M0;
    public volatile ArrayList N;
    public RandomAccessFile N0;
    public ArrayList O;
    public RandomAccessFile O0;
    public long P;
    public RandomAccessFile P0;
    public int Q;
    public File Q0;
    public boolean R;
    public File R0;
    public int S;
    public boolean S0;
    public final int T;
    public int T0;
    public q3c U;
    public final ah4 U0;
    public final r9c V;
    public volatile boolean V0;
    public final zuf W;
    public volatile boolean W0;
    public volatile byte X;
    public boolean X0;
    public volatile boolean Y;
    public final int Y0;
    public long Z;
    public iz Z0;
    public boolean a;
    public long a0;
    public long a1;
    public ag4 b;
    public final long b0;
    public qg4 b1;
    public boolean c;
    public long c0;
    public final Runnable c1;
    public long d;
    public long d0;
    public long d1;
    public boolean e;
    public yf4 e0;
    public long e1;
    public boolean f;
    public mg4 f0;
    public long f1;
    public byte g;
    public final byte[] g0;
    public int g1;
    public final Runnable h;
    public final byte[] h0;
    public b04 i;
    public int i0;
    public boolean j;
    public int j0;
    public final boolean k;
    public int k0;
    public volatile boolean l;
    public int l0;
    public boolean m;
    public boolean m0;
    public ArrayList n;
    public boolean n0;
    public int o;
    public Object o0;
    public byte p;
    public HashMap p0;
    public byte q;
    public final boolean q0;
    public String r;
    public byte[] r0;
    public String s;
    public byte[] s0;
    public HashMap t;
    public boolean t0;
    public HashMap u;
    public byte[] u0;
    public RandomAccessFile v;
    public byte[] v0;
    public int w;
    public byte[] w0;
    public int x;
    public int x0;
    public boolean y;
    public boolean y0;
    public boolean z;
    public boolean z0;
    public static volatile is3 h1 = new is3("writeFileQueue");
    public static final Object j1 = new Object();

    public zf4(Object obj, TLRPC.Document document) {
        int lastIndexOf;
        this.g = (byte) 2;
        byte b = 0;
        this.h = new pf4(this, b);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new pf4(this, (byte) 4);
        this.k = xa7.X4(document);
        if (document != null && !xa7.Y2(document)) {
            "application/x-tgwallpattern".equals(document.mime_type);
        }
        u();
        try {
            this.o0 = obj;
            this.j = obj instanceof TL_stories.TL_storyItem;
            this.U0 = og4.G(obj);
            String str = "";
            if (document instanceof TLRPC.TL_documentEncrypted) {
                s3c s3cVar = new s3c(b);
                this.U = s3cVar;
                s3cVar.id = document.id;
                s3cVar.access_hash = document.access_hash;
                int i = document.dc_id;
                this.S = i;
                this.T = i;
                byte[] bArr = new byte[32];
                this.h0 = bArr;
                System.arraycopy(document.iv, 0, bArr, 0, 32);
                this.g0 = document.key;
            } else if (document instanceof TLRPC.TL_document) {
                r3c r3cVar = new r3c();
                this.U = r3cVar;
                r3cVar.id = document.id;
                r3cVar.access_hash = document.access_hash;
                byte[] bArr2 = document.file_reference;
                r3cVar.file_reference = bArr2;
                r3cVar.thumb_size = "";
                if (bArr2 == null) {
                    r3cVar.file_reference = new byte[0];
                }
                int i2 = document.dc_id;
                this.S = i2;
                this.T = i2;
                this.n0 = true;
                int size = document.attributes.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    if (document.attributes.get(i3) instanceof TLRPC.TL_documentAttributeVideo) {
                        this.B = true;
                        this.J = document.attributes.get(i3).preload_prefix_size;
                        break;
                    }
                    i3++;
                }
                if (this.j && this.B && this.J <= 0) {
                    this.J = TLObject.FLAG_19;
                }
            }
            this.X0 = "application/x-tgsticker".equals(document.mime_type) || "application/x-tgwallpattern".equals(document.mime_type);
            long j = document.size;
            this.a0 = j;
            if (this.g0 != null && j % 16 != 0) {
                long j2 = 16 - (j % 16);
                this.b0 = j2;
                this.a0 = j + j2;
            }
            String D = og4.D(document);
            this.M0 = D;
            if (D == null || (lastIndexOf = D.lastIndexOf(46)) == -1) {
                this.M0 = "";
            } else {
                str = D.substring(lastIndexOf);
                this.M0 = str;
            }
            if ("audio/ogg".equals(document.mime_type)) {
                this.Y0 = ConnectionsManager.FileTypeAudio;
            } else {
                String str2 = document.mime_type;
                if ("video/mp4".equals(str2) || (fna.x0 && "video/x-matroska".equals(str2))) {
                    this.Y0 = 33554432;
                } else {
                    this.Y0 = 67108864;
                }
            }
            if (str.length() <= 1) {
                this.M0 = og4.E(document.mime_type);
            }
        } catch (Exception e) {
            tg4.g(e, true);
            j(0, true);
        }
    }

    public static void o(long j, long j2, ArrayList arrayList) {
        boolean z;
        if (arrayList == null || j2 < j) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            xf4 xf4Var = (xf4) arrayList.get(i2);
            if (j == xf4Var.b) {
                xf4Var.b = j2;
            } else if (j2 == xf4Var.a) {
                xf4Var.a = j;
            }
            z = true;
        }
        z = false;
        Collections.sort(arrayList, new a23((byte) 17));
        while (i < arrayList.size() - 1) {
            xf4 xf4Var2 = (xf4) arrayList.get(i);
            int i3 = i + 1;
            xf4 xf4Var3 = (xf4) arrayList.get(i3);
            if (xf4Var2.b == xf4Var3.a) {
                xf4Var2.b = xf4Var3.b;
                arrayList.remove(i3);
                i--;
            }
            i++;
        }
        if (z) {
            return;
        }
        arrayList.add(new xf4(j, j2));
    }

    public final void a(long j, long j2, ArrayList arrayList, boolean z) {
        if (arrayList == null || j2 < j) {
            return;
        }
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            xf4 xf4Var = (xf4) arrayList.get(i);
            long j3 = xf4Var.a;
            long j4 = xf4Var.b;
            if (j > j3) {
                if (j2 < j4) {
                    arrayList.add(0, new xf4(j3, j));
                    xf4Var.a = j2;
                } else if (j < j4) {
                    xf4Var.b = j;
                }
                z2 = true;
                break;
            }
            if (j2 >= j4) {
                arrayList.remove(i);
            } else if (j2 > j3) {
                xf4Var.a = j2;
            }
            z2 = true;
            break;
        }
        if (z) {
            if (!z2) {
                if (y21.a) {
                    tg4.d(this.I0 + " downloaded duplicate file part " + j + " - " + j2);
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            if (this.i != null) {
                h1.a(this.i);
            }
            synchronized (this) {
                this.V0 = true;
            }
            is3 is3Var = h1;
            b04 b04Var = new b04(this, arrayList2, (byte) 19);
            this.i = b04Var;
            is3Var.b(b04Var);
            i();
        }
    }

    public final void b() {
        if (this.M == null) {
            long j = (this.Z / 131072) << 17;
            this.Z = j;
            this.P = j;
            this.N0.seek(j);
            return;
        }
        ArrayList arrayList = new ArrayList(this.M);
        Collections.sort(arrayList, new a23((byte) 18));
        this.M.clear();
        this.O.clear();
        this.Z = this.a0;
        xf4 xf4Var = null;
        for (int i = 0; i < arrayList.size(); i++) {
            xf4 xf4Var2 = (xf4) arrayList.get(i);
            long j2 = (xf4Var2.a / 131072) << 17;
            long min = Math.min(this.a0, ((xf4Var2.b + 131071) / 131072) << 17);
            if (min > j2) {
                if (xf4Var != null) {
                    long j3 = xf4Var.b;
                    if (j2 <= j3) {
                        xf4Var.b = Math.max(j3, min);
                    }
                }
                ArrayList arrayList2 = this.M;
                xf4 xf4Var3 = new xf4(j2, min);
                arrayList2.add(xf4Var3);
                xf4Var = xf4Var3;
            }
        }
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            xf4 xf4Var4 = (xf4) this.M.get(i2);
            this.O.add(new xf4(xf4Var4.a, xf4Var4.b));
            this.Z -= xf4Var4.b - xf4Var4.a;
        }
        this.P = this.Z;
        if (this.M == null) {
            return;
        }
        this.N = new ArrayList(this.M);
    }

    public final boolean c(yf4 yf4Var) {
        if (!yf4Var.j) {
            return true;
        }
        if (this.a0 > 0) {
            return false;
        }
        HashMap hashMap = this.p0;
        return hashMap == null || !hashMap.containsKey(Long.valueOf(yf4Var.e));
    }

    public final void d() {
        try {
            RandomAccessFile randomAccessFile = this.N0;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.getChannel().close();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                this.N0.close();
                this.N0 = null;
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        try {
            RandomAccessFile randomAccessFile2 = this.v;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.getChannel().close();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                this.v.close();
                this.v = null;
            }
        } catch (Exception e4) {
            tg4.g(e4, true);
        }
        try {
            if (this.P0 != null) {
                synchronized (this) {
                    if (this.V0) {
                        this.W0 = true;
                    } else {
                        try {
                            this.P0.getChannel().close();
                        } catch (Exception e5) {
                            tg4.g(e5, true);
                        }
                        this.P0.close();
                        this.P0 = null;
                    }
                }
            }
        } catch (Exception e6) {
            tg4.g(e6, true);
        }
        try {
            RandomAccessFile randomAccessFile3 = this.O0;
            if (randomAccessFile3 != null) {
                randomAccessFile3.close();
                this.O0 = null;
            }
        } catch (Exception e7) {
            tg4.g(e7, true);
        }
        if (this.F0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.F0.size();
            ArrayList arrayList = this.F0;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            yf4 yf4Var = (yf4) arrayList.get(i);
            pid pidVar = yf4Var.f;
            if (pidVar != null) {
                pidVar.disableFree = false;
                pidVar.freeResources();
            } else {
                rid ridVar = yf4Var.g;
                if (ridVar != null) {
                    ridVar.disableFree = false;
                    ridVar.freeResources();
                } else {
                    mid midVar = yf4Var.h;
                    if (midVar != null) {
                        midVar.disableFree = false;
                        midVar.freeResources();
                    }
                }
            }
            i++;
        }
    }

    public final void e(yf4 yf4Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j = Long.MAX_VALUE;
        int i = 0;
        while (true) {
            int size = this.D0.size();
            arrayList = this.D0;
            if (i >= size) {
                break;
            }
            yf4 yf4Var2 = (yf4) arrayList.get(i);
            j = Math.min(yf4Var2.e, j);
            if (this.y) {
                this.u.remove(Long.valueOf(yf4Var2.e));
            } else {
                ArrayList arrayList3 = this.O;
                long j2 = yf4Var2.e;
                o(j2, yf4Var2.c + j2, arrayList3);
            }
            if (yf4Var != yf4Var2 && yf4Var2.a != 0) {
                byte b = 1;
                yf4Var2.k = true;
                if (z2) {
                    this.E0.add(yf4Var2);
                    yf4Var2.m = new sf4(this, yf4Var2, b);
                    ConnectionsManager.getInstance(this.Q).cancelRequest(yf4Var2.a, true, new tf4(yf4Var2, (byte) 0));
                } else {
                    ConnectionsManager.getInstance(this.Q).cancelRequest(yf4Var2.a, true);
                    yf4Var2.l = true;
                }
            }
            i++;
        }
        arrayList.clear();
        nm.h3(new pf4(this, (byte) 3));
        int i2 = 0;
        while (true) {
            int size2 = this.F0.size();
            arrayList2 = this.F0;
            if (i2 >= size2) {
                break;
            }
            yf4 yf4Var3 = (yf4) arrayList2.get(i2);
            if (this.y) {
                this.u.remove(Long.valueOf(yf4Var3.e));
            } else {
                ArrayList arrayList4 = this.O;
                long j3 = yf4Var3.e;
                o(j3, yf4Var3.c + j3, arrayList4);
            }
            pid pidVar = yf4Var3.f;
            if (pidVar != null) {
                pidVar.disableFree = false;
                pidVar.freeResources();
            } else {
                rid ridVar = yf4Var3.g;
                if (ridVar != null) {
                    ridVar.disableFree = false;
                    ridVar.freeResources();
                } else {
                    mid midVar = yf4Var3.h;
                    if (midVar != null) {
                        midVar.disableFree = false;
                        midVar.freeResources();
                    }
                }
            }
            j = Math.min(yf4Var3.e, j);
            i2++;
        }
        arrayList2.clear();
        this.k0 = 0;
        if (!z && this.y) {
            this.P = this.x;
        } else if (this.M == null) {
            this.Z = j;
            this.P = j;
        }
    }

    public final long f(long j, long j2, NativeByteBuffer nativeByteBuffer) {
        long j3;
        int limit = nativeByteBuffer.limit();
        long j4 = j;
        while (j4 >= j2 - 16) {
            long j5 = j2 + limit;
            if (j4 >= j5) {
                break;
            }
            long j6 = j5 - 16;
            byte[] bArr = this.H;
            if (j4 >= j6) {
                long j7 = j5 - j4;
                if (j7 > 2147483647L) {
                    fn4.g("!!!");
                    return 0L;
                }
                this.I = (int) j7;
                nativeByteBuffer.position(nativeByteBuffer.limit() - this.I);
                nativeByteBuffer.readBytes(bArr, 0, this.I, false);
                return j5;
            }
            if (this.I != 0) {
                nativeByteBuffer.position(0);
                int i = this.I;
                nativeByteBuffer.readBytes(bArr, i, 16 - i, false);
                this.I = 0;
                j3 = 0;
            } else {
                j3 = 0;
                long j8 = j4 - j2;
                if (j8 > 2147483647L) {
                    fn4.g("!!!");
                    return 0L;
                }
                nativeByteBuffer.position((int) j8);
                nativeByteBuffer.readBytes(bArr, 0, 16, false);
            }
            int i2 = ((bArr[0] & 255) << 24) + ((bArr[1] & 255) << 16) + ((bArr[2] & 255) << 8) + (bArr[3] & 255);
            if (i2 == 0) {
                return j3;
            }
            if (i2 == 1) {
                i2 = ((bArr[12] & 255) << 24) + ((bArr[13] & 255) << 16) + ((bArr[14] & 255) << 8) + (bArr[15] & 255);
            }
            if (bArr[4] == 109 && bArr[5] == 111 && bArr[6] == 111 && bArr[7] == 118) {
                return -i2;
            }
            j4 += i2;
            if (j4 >= j5) {
                return j4;
            }
        }
        return 0L;
    }

    public final File g() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        File[] fileArr = new File[1];
        Utilities.d.b(new u03(this, fileArr, countDownLatch, (byte) 25));
        try {
            countDownLatch.await();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        return fileArr[0];
    }

    public final long h(long j, long j2, ArrayList arrayList) {
        long j3;
        if (arrayList != null && this.X != 3 && !arrayList.isEmpty()) {
            int size = arrayList.size();
            xf4 xf4Var = null;
            int i = 0;
            while (true) {
                if (i >= size) {
                    j3 = j2;
                    break;
                }
                xf4 xf4Var2 = (xf4) arrayList.get(i);
                long j4 = xf4Var2.a;
                if (j <= j4 && (xf4Var == null || j4 < xf4Var.a)) {
                    xf4Var = xf4Var2;
                }
                if (j4 <= j && xf4Var2.b > j) {
                    j3 = 0;
                    break;
                }
                i++;
            }
            if (j3 != 0) {
                return xf4Var != null ? Math.min(j2, xf4Var.a - j) : Math.min(j2, Math.max(this.a0 - j, 0L));
            }
        } else {
            if (this.X == 3) {
                return j2;
            }
            long j5 = this.Z;
            if (j5 != 0) {
                return Math.min(j2, Math.max(j5 - j, 0L));
            }
        }
        return 0L;
    }

    public final void i() {
        ArrayList arrayList = this.n;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ag4) this.n.get(i)).a();
            }
        }
    }

    public final void j(int i, boolean z) {
        d();
        this.X = i == 1 ? (byte) 4 : (byte) 2;
        byte b = 0;
        if (this.f0 != null && y21.a) {
            long currentTimeMillis = this.a1 != 0 ? System.currentTimeMillis() - this.a1 : 0L;
            File file = this.I0;
            if (i == 1) {
                tg4.b("cancel downloading file to " + file + " time = " + currentTimeMillis + " dc = " + this.S + " size = " + nm.j0(this.a0, false, false));
            } else {
                tg4.b("failed downloading file to " + file + " reason = " + i + " time = " + currentTimeMillis + " dc = " + this.S + " size = " + nm.j0(this.a0, false, false));
            }
        }
        if (z) {
            Utilities.d.b(new rf4(this, i, b));
            return;
        }
        mg4 mg4Var = this.f0;
        if (mg4Var != null) {
            mg4Var.b(this, i);
        }
        i();
    }

    public final void k(int i, boolean z, boolean z2) {
        if (this.X == 1 || this.X == 5) {
            this.X = (byte) 3;
            i();
            d();
            byte b = 24;
            if (!this.y && !z2) {
                h1.b(new qea((Object) this, (Object) this.J0, (Object) this.K0, (Object) this.A, (Serializable) this.G0, z, (byte) 9));
                this.J0 = null;
                this.K0 = null;
                this.A = null;
                this.f0.getClass();
                og4.N.b(new b04(this, this.b1, b));
                return;
            }
            this.z = true;
            boolean z3 = y21.a;
            File file = this.G0;
            if (i == 1) {
                tg4.b("file already exist " + file);
            } else {
                StringBuilder sb = new StringBuilder("finished preloading file to ");
                sb.append(file);
                sb.append(" loaded ");
                sb.append(this.Z);
                sb.append(" of ");
                sb.append(this.a0);
                sb.append(" prefSize=");
                h50.q(this.J, sb);
            }
            if (this.U0 != null) {
                byte b2 = 26;
                if (this.G0 != null) {
                    bh4 bh4Var = og4.I(this.Q).d;
                    List singletonList = Collections.singletonList(new v81(this.G0));
                    bh4Var.getClass();
                    bh4Var.i(new b04(bh4Var, singletonList, b2));
                }
                if (this.K0 != null) {
                    bh4 bh4Var2 = og4.I(this.Q).d;
                    List singletonList2 = Collections.singletonList(new v81(this.K0));
                    bh4Var2.getClass();
                    bh4Var2.i(new b04(bh4Var2, singletonList2, b2));
                }
            }
            this.f0.getClass();
            og4.N.b(new b04(this, this.b1, b));
            this.f0.c(this, this.I0);
        }
    }

    public final void l(yf4 yf4Var) {
        if (y21.a) {
            tg4.d("invalid cdn response " + this.r + " offset = " + yf4Var.e);
        }
        j(0, false);
        this.G0.delete();
    }

    public final void m() {
        if (this.X != 1) {
            return;
        }
        this.Y = true;
        this.d1 = 0L;
        Utilities.d.b(new pf4(this, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x032a, code lost:
    
        if (r42.D0.isEmpty() != false) goto L143;
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04a4 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04aa A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0358 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03a3 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03d8 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0427 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0444 A[Catch: Exception -> 0x04cd, TryCatch #1 {Exception -> 0x04cd, blocks: (B:74:0x0071, B:76:0x0075, B:78:0x007f, B:80:0x0088, B:82:0x008b, B:84:0x008f, B:86:0x0092, B:88:0x0096, B:90:0x009e, B:92:0x00a2, B:94:0x00b6, B:96:0x00bc, B:98:0x00c4, B:100:0x00c8, B:102:0x00cc, B:103:0x00d2, B:105:0x00d8, B:107:0x00dc, B:109:0x00e6, B:114:0x00f5, B:116:0x00fe, B:117:0x010e, B:120:0x0113, B:122:0x0101, B:124:0x0105, B:125:0x0108, B:127:0x010c, B:128:0x013f, B:130:0x0151, B:132:0x019b, B:134:0x01c1, B:136:0x01c9, B:140:0x01dc, B:142:0x01ea, B:144:0x01ee, B:146:0x0235, B:147:0x023c, B:149:0x025b, B:151:0x026c, B:153:0x027b, B:154:0x0291, B:155:0x029a, B:156:0x0287, B:157:0x0296, B:158:0x029c, B:160:0x02bd, B:162:0x02c1, B:164:0x02c7, B:166:0x02cd, B:170:0x02d9, B:173:0x0458, B:175:0x0460, B:177:0x046c, B:179:0x0474, B:181:0x0477, B:183:0x0482, B:185:0x0486, B:186:0x048d, B:188:0x0491, B:189:0x0498, B:191:0x049c, B:193:0x04a4, B:195:0x04aa, B:197:0x04af, B:199:0x04b4, B:203:0x02e7, B:205:0x02eb, B:207:0x02f7, B:211:0x030c, B:213:0x0310, B:215:0x0315, B:217:0x0319, B:221:0x0324, B:225:0x0330, B:228:0x0352, B:230:0x0358, B:232:0x0371, B:234:0x0379, B:236:0x0388, B:237:0x038d, B:238:0x039e, B:239:0x039f, B:241:0x03a3, B:242:0x03d4, B:244:0x03d8, B:245:0x040e, B:247:0x0427, B:248:0x0433, B:250:0x043b, B:252:0x0440, B:254:0x0444, B:255:0x044d, B:259:0x033b, B:263:0x0343, B:275:0x04bc, B:277:0x04c2, B:279:0x04c7, B:281:0x00a5, B:283:0x00a9, B:284:0x00ac, B:286:0x00b0), top: B:73:0x0071 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(yf4 yf4Var, TLRPC.TL_error tL_error) {
        long j;
        NativeByteBuffer nativeByteBuffer;
        long j2;
        String str;
        char c;
        boolean z;
        char c2;
        char c3;
        boolean z2;
        boolean z3;
        boolean z4;
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        boolean z5;
        boolean z6;
        long j3;
        byte b = 3;
        boolean z7 = false;
        byte b2 = 1;
        if (this.X == 1 || this.X == 5) {
            int i = yf4Var.a;
            this.D0.remove(yf4Var);
            nm.h3(new rf4(this, i, b));
            Integer num = null;
            if (tL_error == null) {
                try {
                    if (this.M == null) {
                        j = 0;
                        if (this.Z != yf4Var.e) {
                            this.F0.add(yf4Var);
                            pid pidVar = yf4Var.f;
                            if (pidVar != null) {
                                pidVar.disableFree = true;
                                return false;
                            }
                            rid ridVar = yf4Var.g;
                            if (ridVar != null) {
                                ridVar.disableFree = true;
                                return false;
                            }
                            mid midVar = yf4Var.h;
                            if (midVar != null) {
                                midVar.disableFree = true;
                                return false;
                            }
                        }
                    } else {
                        j = 0;
                    }
                    pid pidVar2 = yf4Var.f;
                    if (pidVar2 != null) {
                        nativeByteBuffer = pidVar2.bytes;
                    } else {
                        rid ridVar2 = yf4Var.g;
                        if (ridVar2 != null) {
                            nativeByteBuffer = ridVar2.bytes;
                        } else {
                            mid midVar2 = yf4Var.h;
                            nativeByteBuffer = midVar2 != null ? midVar2.bytes : null;
                        }
                    }
                    if (nativeByteBuffer == null || nativeByteBuffer.limit() == 0) {
                        if (c(yf4Var)) {
                            k(0, true, false);
                            return false;
                        }
                        l(yf4Var);
                        return false;
                    }
                    int limit = nativeByteBuffer.limit();
                    if (!yf4Var.j) {
                        j2 = -1;
                    } else {
                        if (limit > yf4Var.c) {
                            l(yf4Var);
                            return false;
                        }
                        long j4 = yf4Var.e;
                        j2 = -1;
                        for (long j5 = j4; j5 < limit + j4; j5 += 131072) {
                            HashMap hashMap = this.p0;
                            if (hashMap == null || !hashMap.containsKey(Long.valueOf(j5))) {
                                j3 = j5;
                                break;
                            }
                        }
                        j3 = -1;
                        if (j3 >= j) {
                            this.F0.add(yf4Var);
                            pid pidVar3 = yf4Var.f;
                            if (pidVar3 != null) {
                                pidVar3.disableFree = true;
                            } else {
                                rid ridVar3 = yf4Var.g;
                                if (ridVar3 != null) {
                                    ridVar3.disableFree = true;
                                } else {
                                    mid midVar3 = yf4Var.h;
                                    if (midVar3 != null) {
                                        midVar3.disableFree = true;
                                    }
                                }
                            }
                            if (this.B0) {
                                return true;
                            }
                            this.B0 = true;
                            hbe hbeVar = new hbe();
                            hbeVar.file_token = this.w0;
                            hbeVar.offset = j3;
                            ConnectionsManager.getInstance(this.Q).sendRequest(hbeVar, new vw2(this, j3, b2), null, null, 0, this.S, 1, true);
                            return true;
                        }
                    }
                    char c4 = '\f';
                    if (yf4Var.h != null) {
                        c2 = '\r';
                        long j6 = yf4Var.e / 16;
                        c3 = '\b';
                        byte[] bArr2 = this.u0;
                        str = " offset ";
                        bArr2[15] = (byte) (j6 & 255);
                        bArr2[14] = (byte) ((j6 >> 8) & 255);
                        bArr2[13] = (byte) ((j6 >> 16) & 255);
                        bArr2[12] = (byte) ((j6 >> 24) & 255);
                        Utilities.aesCtrDecryption(nativeByteBuffer.buffer, this.v0, bArr2, 0, nativeByteBuffer.limit());
                        ByteBuffer byteBuffer = nativeByteBuffer.buffer;
                        long j7 = yf4Var.e;
                        byte[] bArr3 = new byte[limit];
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        duplicate.position(0);
                        duplicate.get(bArr3);
                        int i2 = 0;
                        while (i2 < limit) {
                            c = c4;
                            z = z7;
                            byte[] o = Utilities.o(Math.min(131072, limit - i2), bArr3, i2);
                            long j8 = j7;
                            o0c o0cVar = (o0c) this.p0.remove(Long.valueOf(j8 + i2));
                            if (o0cVar == null || !Arrays.equals(o, o0cVar.hash)) {
                                z6 = z;
                                break;
                            }
                            i2 += 131072;
                            c4 = c;
                            z7 = z;
                            j7 = j8;
                        }
                        c = c4;
                        z = z7;
                        z6 = true;
                        if (!z6) {
                            l(yf4Var);
                            return z;
                        }
                    } else {
                        str = " offset ";
                        c = '\f';
                        z = false;
                        c2 = '\r';
                        c3 = '\b';
                    }
                    if (this.y) {
                        this.v.writeLong(yf4Var.e);
                        long j9 = limit;
                        this.v.writeLong(j9);
                        this.w += 16;
                        this.v.getChannel().write(nativeByteBuffer.buffer);
                        boolean z8 = y21.a;
                        tg4.b("save preload file part " + this.A + str + yf4Var.e + " size " + limit);
                        HashMap hashMap2 = this.t;
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                            this.t = hashMap2;
                        }
                        hashMap2.put(Long.valueOf(yf4Var.e), new wf4(this.w, j9));
                        this.x += limit;
                        this.w += limit;
                        if (this.G == 0) {
                            long f = f(this.D, yf4Var.e, nativeByteBuffer);
                            long j10 = this.C;
                            int i3 = this.i0;
                            if (f < j) {
                                f *= j2;
                                long j11 = j10 + i3;
                                this.C = j11;
                                if (j11 < this.a0 / 2) {
                                    long j12 = 1048576 + f;
                                    this.E = j12;
                                    this.F = j12;
                                    this.G = (byte) 1;
                                } else {
                                    this.E = 2097152L;
                                    this.F = 2097152L;
                                    this.G = (byte) 2;
                                }
                                this.C = j2;
                            } else {
                                this.C = j10 + i3;
                            }
                            this.D = f;
                        }
                        this.v.writeLong(this.E);
                        this.v.writeLong(this.C);
                        this.v.writeLong(this.D);
                        this.w += 24;
                        long j13 = this.C;
                        z5 = (j13 == j || (this.G != 0 && this.E < j) || this.x > 2097152 || j13 >= this.a0) ? true : z;
                        if (z5) {
                            this.v.seek(j);
                            this.v.write(1);
                        } else if (this.G != 0) {
                            this.E -= this.i0;
                        }
                        z4 = z;
                    } else {
                        NativeByteBuffer nativeByteBuffer2 = nativeByteBuffer;
                        long j14 = limit;
                        long j15 = this.Z + j14;
                        this.Z = j15;
                        long j16 = this.a0;
                        if (j16 > 0) {
                            if (j15 < j16) {
                                int i4 = this.J;
                                if (i4 > 0 && j15 >= i4) {
                                    if ((!this.j || this.T0 >= 3) ? z : true) {
                                    }
                                }
                                z2 = z;
                                if (this.Z < this.a0) {
                                    z3 = z2;
                                    z4 = true;
                                    boolean z9 = y21.a;
                                    bArr = this.g0;
                                    if (bArr != null) {
                                        Utilities.c(nativeByteBuffer2.buffer, bArr, this.h0, false, true, 0, nativeByteBuffer2.limit());
                                        if (z3 && this.b0 != 0) {
                                            long limit2 = nativeByteBuffer2.limit() - this.b0;
                                            if (limit2 > 2147483647L) {
                                                throw new RuntimeException("Out of limit" + limit2);
                                            }
                                            nativeByteBuffer2.limit((int) limit2);
                                        }
                                    }
                                    if (this.m0) {
                                        long j17 = yf4Var.e / 16;
                                        byte[] bArr4 = this.s0;
                                        bArr4[15] = (byte) (j17 & 255);
                                        bArr4[14] = (byte) ((j17 >> c3) & 255);
                                        bArr4[c2] = (byte) ((j17 >> 16) & 255);
                                        bArr4[c] = (byte) ((j17 >> 24) & 255);
                                        Utilities.aesCtrDecryption(nativeByteBuffer2.buffer, this.r0, bArr4, z ? 1 : 0, nativeByteBuffer2.limit());
                                    }
                                    if (this.M != null) {
                                        this.N0.seek(yf4Var.e);
                                        tg4.b("save file part " + this.r + " offset=" + yf4Var.e + " chunk_size=" + this.i0 + " isCdn=" + this.t0);
                                    }
                                    this.N0.getChannel().write(nativeByteBuffer2.buffer);
                                    ArrayList arrayList = this.M;
                                    long j18 = yf4Var.e;
                                    a(j18, j18 + j14, arrayList, true);
                                    randomAccessFile = this.O0;
                                    if (randomAccessFile != null) {
                                        randomAccessFile.seek(0L);
                                        this.O0.write(this.h0);
                                    }
                                    if (this.a0 > 0 && this.X == 1) {
                                        if (this.M != null) {
                                            this.N = new ArrayList(this.M);
                                        }
                                        this.f0.a(this, this.Z, this.a0);
                                    }
                                    z5 = z3;
                                }
                            }
                            z2 = true;
                            if (this.Z < this.a0) {
                            }
                        } else {
                            int i5 = yf4Var.c;
                            z2 = (limit == i5 && j16 != j15 && j15 % ((long) i5) == 0) ? z : true;
                        }
                        z3 = z2;
                        z4 = z;
                        boolean z92 = y21.a;
                        bArr = this.g0;
                        if (bArr != null) {
                        }
                        if (this.m0) {
                        }
                        if (this.M != null) {
                        }
                        this.N0.getChannel().write(nativeByteBuffer2.buffer);
                        ArrayList arrayList2 = this.M;
                        long j182 = yf4Var.e;
                        a(j182, j182 + j14, arrayList2, true);
                        randomAccessFile = this.O0;
                        if (randomAccessFile != null) {
                        }
                        if (this.a0 > 0) {
                            if (this.M != null) {
                            }
                            this.f0.a(this, this.Z, this.a0);
                        }
                        z5 = z3;
                    }
                    for (int i6 = 0; i6 < this.F0.size(); i6++) {
                        yf4 yf4Var2 = (yf4) this.F0.get(i6);
                        if (this.M != null || this.Z == yf4Var2.e) {
                            this.F0.remove(i6);
                            if (!n(yf4Var2, null)) {
                                pid pidVar4 = yf4Var2.f;
                                if (pidVar4 != null) {
                                    pidVar4.disableFree = false;
                                    pidVar4.freeResources();
                                } else {
                                    rid ridVar4 = yf4Var2.g;
                                    if (ridVar4 != null) {
                                        ridVar4.disableFree = false;
                                        ridVar4.freeResources();
                                    } else {
                                        mid midVar4 = yf4Var2.h;
                                        if (midVar4 != null) {
                                            midVar4.disableFree = false;
                                            midVar4.freeResources();
                                        }
                                    }
                                }
                            }
                            if (!z5) {
                                k(0, true, z4);
                                return false;
                            }
                            if (this.X != 4 && this.X != 5) {
                                s(yf4Var.d);
                                return false;
                            }
                        }
                    }
                    if (!z5) {
                    }
                } catch (Exception e) {
                    tg4.g(e, ((e instanceof FileNotFoundException) || (e instanceof EOFException) || nm.H1(e)) ? false : true);
                    if (nm.H1(e)) {
                        j(-1, false);
                    } else if (nm.I1(e)) {
                        fna.h(this.I0);
                        j(-1, true);
                    } else {
                        j(0, false);
                    }
                }
            } else {
                if (tL_error.text.contains("LIMIT_INVALID") && !yf4Var.i) {
                    Runnable runnable = yf4Var.m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ArrayList arrayList3 = this.O;
                    long j19 = yf4Var.e;
                    o(j19, yf4Var.c + j19, arrayList3);
                    if (!this.e) {
                        this.e = true;
                        this.i0 = 32768;
                        this.j0 = 4;
                    }
                    s(yf4Var.d);
                    return false;
                }
                if (yf4Var.j || !tL_error.text.contains("FILE_MIGRATE_")) {
                    if (tL_error.text.contains("OFFSET_INVALID")) {
                        if (this.Z % this.i0 != 0 || !c(yf4Var)) {
                            j(0, false);
                            return false;
                        }
                        try {
                            k(0, true, false);
                            return false;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            j(0, false);
                            return false;
                        }
                    }
                    if (tL_error.text.contains("RETRY_LIMIT")) {
                        j(2, false);
                        return false;
                    }
                    if (y21.a) {
                        q3c q3cVar = this.U;
                        if (q3cVar != null) {
                            boolean z10 = q3cVar instanceof v3c;
                            String str2 = tL_error.text;
                            if (z10) {
                                tg4.d(str2 + " " + this.U + " peer_did = " + fj3.m(((v3c) this.U).peer) + " peer_access_hash=" + ((v3c) this.U).peer.access_hash + " photo_id=" + ((v3c) this.U).photo_id + " big=" + ((v3c) this.U).big);
                            } else {
                                tg4.d(str2 + " " + this.U + " id = " + this.U.id + " local_id = " + this.U.local_id + " access_hash = " + this.U.access_hash + " volume_id = " + this.U.volume_id + " secret = " + this.U.secret);
                            }
                        } else if (this.V != null) {
                            tg4.d(tL_error.text + " " + this.V + " id = " + this.r);
                        }
                    }
                    j(0, false);
                    return false;
                }
                Scanner scanner = new Scanner(tL_error.text.replace("FILE_MIGRATE_", ""));
                scanner.useDelimiter("");
                try {
                    num = Integer.valueOf(scanner.nextInt());
                } catch (Exception unused) {
                }
                if (num == null) {
                    j(0, false);
                } else {
                    this.S = num.intValue();
                    this.Z = 0L;
                    this.P = 0L;
                    s(yf4Var.d);
                }
            }
            return false;
        }
        boolean z11 = y21.a;
        if (this.X == 3) {
            StringBuilder sb = new StringBuilder("trying to write to finished file ");
            sb.append(this.r);
            sb.append(" offset ");
            sb.append(yf4Var.e);
            sb.append(" ");
            sb.append(this.a0);
            sb.append(" reqToken=");
            sb.append(yf4Var.a);
            sb.append(" (state=");
            tg4.g(new sg4(emb.k(sb, this.X, ")")), true);
            return false;
        }
        return false;
    }

    public final void p(yf4 yf4Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar;
        if (this.z0) {
            return;
        }
        e(null, false, false);
        this.z0 = true;
        this.A0 = true;
        Object obj = this.o0;
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            if (xa7Var.j1() < 0 && (message = xa7Var.k) != null && (messageMedia = message.media) != null && (j2dVar = messageMedia.webpage) != null) {
                this.o0 = j2dVar;
                this.j = false;
            }
        }
        if (y21.a) {
            tg4.b("debug_loading: " + this.I0.getName() + " file reference expired ");
        }
        qh4.n(this.Q).u(new Object[]{this.U, this, yf4Var}, this.o0);
    }

    public final void q(boolean z) {
        if (this.y != z) {
            if (!z || this.a0 > 2097152) {
                tg4.d("setIsPreloadVideoOperation " + z + " file=" + this.r);
                if (z || !this.y) {
                    this.y = z;
                    return;
                }
                if (this.X != 3) {
                    if (this.X == 1) {
                        Utilities.d.b(new uf4(this, z, (byte) 2));
                        return;
                    } else {
                        this.y = z;
                        return;
                    }
                }
                this.y = z;
                if (this.i0 != 0 && !this.e && !this.j && !this.q0) {
                    t();
                }
                this.X = (byte) 0;
                this.z = false;
                r();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0388, code lost:
    
        if (r9 != r33.I0.length()) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0623 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x089b A[Catch: Exception -> 0x08a1, TRY_LEAVE, TryCatch #15 {Exception -> 0x08a1, blocks: (B:273:0x088a, B:275:0x089b), top: B:272:0x088a }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0433  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        long j;
        String r;
        String str;
        String str2;
        String str3;
        String r2;
        String r3;
        String k;
        String r4;
        String str4;
        String str5;
        String str6;
        Object obj;
        File file;
        boolean exists;
        int i;
        int i2;
        boolean z;
        boolean[] zArr;
        boolean z2;
        boolean[] zArr2;
        String str7;
        long j2;
        ArrayList arrayList;
        mg4 mg4Var;
        int i3;
        boolean z3;
        long j3;
        RandomAccessFile randomAccessFile;
        String str8;
        final ag4 ag4Var = this.b;
        final long j4 = this.d;
        final boolean z4 = this.c;
        this.a1 = System.currentTimeMillis();
        u();
        if (this.i0 == 0) {
            if (this.e) {
                if (y21.a) {
                    tg4.b("debug_loading: restart with small chunk");
                }
                this.i0 = 32768;
                this.j0 = 4;
            } else if (this.j) {
                this.i0 = this.o;
                this.j0 = this.q;
            } else if (this.q0) {
                this.i0 = 131072;
                this.j0 = 4;
            } else {
                boolean z5 = this.a0 >= 10485760;
                this.i0 = z5 ? this.o : 32768;
                this.j0 = z5 ? this.q : this.p;
                t();
            }
        }
        final boolean z6 = this.X != 0;
        this.Y = false;
        if (ag4Var != null) {
            Utilities.d.b(new Runnable() { // from class: vf4
                @Override // java.lang.Runnable
                public final void run() {
                    zf4 zf4Var = zf4.this;
                    boolean z7 = z4;
                    long j5 = j4;
                    ag4 ag4Var2 = ag4Var;
                    boolean z8 = z6;
                    if (zf4Var.n == null) {
                        zf4Var.n = new ArrayList();
                    }
                    long j6 = zf4Var.i0;
                    if (z7) {
                        long j7 = (j5 / j6) * j6;
                        if (zf4Var.t0) {
                            j7 = (j7 / 131072) << 17;
                        }
                        yf4 yf4Var = zf4Var.e0;
                        if (yf4Var != null && yf4Var.e != j7) {
                            int i4 = yf4Var.a;
                            zf4Var.D0.remove(yf4Var);
                            nm.h3(new rf4(zf4Var, i4, (byte) 2));
                            long j8 = zf4Var.P;
                            yf4 yf4Var2 = zf4Var.e0;
                            long j9 = yf4Var2.c;
                            zf4Var.P = j8 - j9;
                            ArrayList arrayList2 = zf4Var.O;
                            long j10 = yf4Var2.e;
                            zf4.o(j10, j9 + j10, arrayList2);
                            if (zf4Var.e0.a != 0) {
                                ConnectionsManager.getInstance(zf4Var.Q).cancelRequest(zf4Var.e0.a, true);
                                zf4Var.k0--;
                            }
                            boolean z9 = y21.a;
                            vs8.r(zf4Var.e0.e, new StringBuilder("frame get cancel request at offset "));
                            yf4Var = null;
                            zf4Var.e0 = null;
                        }
                        if (yf4Var == null) {
                            zf4Var.d0 = j7;
                        }
                    } else {
                        zf4Var.c0 = (j5 / j6) * j6;
                    }
                    if (!zf4Var.n.contains(ag4Var2)) {
                        zf4Var.n.add(ag4Var2);
                        tg4.d("FileLoadOperation " + zf4Var.r + " start, adding stream " + ag4Var2);
                    }
                    if (!zf4Var.n.isEmpty()) {
                        Utilities.d.a(zf4Var.c1);
                    }
                    if (z8) {
                        if (zf4Var.t != null) {
                            if (zf4Var.h(zf4Var.c0, 1L, zf4Var.M) == 0 && zf4Var.t.get(Long.valueOf(zf4Var.c0)) != null) {
                                zf4Var.K = true;
                            }
                        }
                        zf4Var.s(-1);
                        zf4Var.K = false;
                    }
                    if (zf4Var.M != null) {
                        zf4Var.i();
                    }
                }
            });
        } else if (z6) {
            Utilities.d.b(new pf4(this, (byte) 6));
        }
        if (z6) {
            return;
        }
        if (this.U == null && this.V == null) {
            boolean z7 = y21.a;
            tg4.b("loadOperation: no location, failing");
            j(0, true);
            return;
        }
        long j5 = this.i0;
        this.c0 = (j4 / j5) * j5;
        this.t0 = false;
        if (this.n0) {
            long j6 = this.a0;
            if (j6 > 0 && j6 > j5) {
                this.M = new ArrayList();
                this.O = new ArrayList();
            }
        }
        if (this.V != null) {
            String a = Utilities.a(this.W.a);
            if (this.m0) {
                r3 = rh4.q(a, ".temp.enc");
                StringBuilder sb = new StringBuilder();
                sb.append(a);
                sb.append(".");
                str8 = h50.k(sb, this.M0, ".enc");
                if (this.g0 != null) {
                    r4 = rh4.q(a, "_64.iv.enc");
                    str5 = str8;
                    j = 0;
                }
                r4 = null;
                str5 = str8;
                j = 0;
            } else {
                String q = rh4.q(a, ".temp");
                String str9 = a + "." + this.M0;
                if (this.g0 != null) {
                    r4 = rh4.q(a, "_64.iv");
                    r3 = q;
                    str8 = str9;
                    str5 = str8;
                    j = 0;
                } else {
                    r3 = q;
                    str8 = str9;
                    r4 = null;
                    str5 = str8;
                    j = 0;
                }
            }
            this.D0 = new ArrayList(this.j0);
            this.E0 = new ArrayList();
            this.F0 = new ArrayList(this.j0 - 1);
            this.X = (byte) 1;
            obj = this.o0;
            if (!(obj instanceof TLRPC.TL_theme)) {
                file = new File(a.h(), ss6.r(new StringBuilder("remote"), ((TLRPC.TL_theme) obj).id, ".attheme"));
                this.I0 = file;
            } else if (this.m0) {
                file = new File(this.Q0, str5);
                this.I0 = file;
            } else {
                file = new File(this.Q0, this.s);
                this.I0 = file;
            }
            exists = file.exists();
            this.L0 = exists;
            if (exists) {
                if (!(this.o0 instanceof TLRPC.TL_theme)) {
                    long j7 = this.a0;
                    if (j7 != j) {
                        if (!this.X0) {
                        }
                    }
                }
                mg4 mg4Var2 = this.f0;
                final String file2 = this.I0.toString();
                final bh4 bh4Var = mg4Var2.e.d;
                bh4Var.getClass();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final boolean[] zArr3 = {false};
                final byte b = 0;
                bh4Var.i(new Runnable() { // from class: xg4
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
                    
                        if (r1 == null) goto L9;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
                    
                        if (r1 == null) goto L29;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        byte b2 = b;
                        SQLiteCursor sQLiteCursor = null;
                        CountDownLatch countDownLatch2 = countDownLatch;
                        boolean[] zArr4 = zArr3;
                        String str10 = file2;
                        bh4 bh4Var2 = bh4Var;
                        switch (b2) {
                            case 0:
                                bh4Var2.c();
                                try {
                                    try {
                                        sQLiteCursor = bh4Var2.c.queryFinalized("SELECT flags FROM paths WHERE path = ?", str10);
                                        if (sQLiteCursor.next()) {
                                            zArr4[0] = (sQLiteCursor.intValue(0) & 1) != 0;
                                        }
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    break;
                                }
                                sQLiteCursor.dispose();
                                countDownLatch2.countDown();
                                return;
                            default:
                                bh4Var2.c();
                                try {
                                    try {
                                        sQLiteCursor = bh4Var2.c.queryFinalized("SELECT document_id FROM paths WHERE path = ?", str10);
                                        if (sQLiteCursor.next()) {
                                            zArr4[0] = true;
                                        }
                                    } catch (Exception e2) {
                                        tg4.g(e2, true);
                                        break;
                                    }
                                    sQLiteCursor.dispose();
                                    countDownLatch2.countDown();
                                    return;
                                } finally {
                                }
                        }
                    }
                });
                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    tg4.g(e, true);
                }
                if (!zArr3[0]) {
                    if (y21.a) {
                        tg4.b("debug_loading: delete existing file cause file size mismatch " + this.I0.getName() + " totalSize=" + this.a0 + " existingFileSize=" + this.I0.length());
                    }
                    mg4 mg4Var3 = this.f0;
                    final String file3 = this.I0.toString();
                    final bh4 bh4Var2 = mg4Var3.e.d;
                    bh4Var2.getClass();
                    final CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    final boolean[] zArr4 = {false};
                    final byte b2 = 1;
                    bh4Var2.i(new Runnable() { // from class: xg4
                        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
                        
                            if (r1 == null) goto L9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
                        
                            if (r1 == null) goto L29;
                         */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            byte b22 = b2;
                            SQLiteCursor sQLiteCursor = null;
                            CountDownLatch countDownLatch22 = countDownLatch2;
                            boolean[] zArr42 = zArr4;
                            String str10 = file3;
                            bh4 bh4Var22 = bh4Var2;
                            switch (b22) {
                                case 0:
                                    bh4Var22.c();
                                    try {
                                        try {
                                            sQLiteCursor = bh4Var22.c.queryFinalized("SELECT flags FROM paths WHERE path = ?", str10);
                                            if (sQLiteCursor.next()) {
                                                zArr42[0] = (sQLiteCursor.intValue(0) & 1) != 0;
                                            }
                                        } finally {
                                        }
                                    } catch (Exception e2) {
                                        tg4.g(e2, true);
                                        break;
                                    }
                                    sQLiteCursor.dispose();
                                    countDownLatch22.countDown();
                                    return;
                                default:
                                    bh4Var22.c();
                                    try {
                                        try {
                                            sQLiteCursor = bh4Var22.c.queryFinalized("SELECT document_id FROM paths WHERE path = ?", str10);
                                            if (sQLiteCursor.next()) {
                                                zArr42[0] = true;
                                            }
                                        } catch (Exception e22) {
                                            tg4.g(e22, true);
                                            break;
                                        }
                                        sQLiteCursor.dispose();
                                        countDownLatch22.countDown();
                                        return;
                                    } finally {
                                    }
                            }
                        }
                    });
                    try {
                        countDownLatch2.await();
                    } catch (InterruptedException e2) {
                        tg4.g(e2, true);
                    }
                    if (!zArr4[0]) {
                        this.I0.delete();
                    }
                    exists = false;
                }
            }
            if (!exists) {
                this.R = true;
                try {
                    k(1, false, false);
                    iz izVar = this.Z0;
                    if (izVar != null) {
                        mg4 mg4Var4 = this.f0;
                        File file4 = this.I0;
                        bh4 bh4Var3 = mg4Var4.e.d;
                        long j8 = izVar.b;
                        int i4 = izVar.c;
                        byte b3 = izVar.d;
                        String file5 = file4 != null ? file4.toString() : null;
                        bh4Var3.getClass();
                        bh4Var3.i(new yg4(bh4Var3, j8, i4, b3, file5, 0));
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, false);
                    if (nm.H1(e3)) {
                        LaunchActivity.E(1);
                        i = -1;
                        j(-1, true);
                    } else {
                        i = -1;
                    }
                    if (!nm.I1(e3)) {
                        j(0, true);
                        return;
                    } else {
                        fna.h(this.I0);
                        j(i, true);
                        return;
                    }
                }
            }
            this.G0 = new File(this.R0, str6);
            if (this.X0) {
                this.H0 = new File(this.R0, str6.concat(".gz"));
            }
            if (this.m0) {
                File file6 = new File(a.b.getCacheDir(), str5.concat(".key"));
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file6, "rws");
                    long length = file6.length();
                    byte[] bArr = new byte[32];
                    this.r0 = bArr;
                    this.s0 = new byte[16];
                    if (length <= j || length % 48 != j) {
                        SecureRandom secureRandom = Utilities.b;
                        secureRandom.nextBytes(bArr);
                        secureRandom.nextBytes(this.s0);
                        randomAccessFile2.write(this.r0);
                        randomAccessFile2.write(this.s0);
                        z = true;
                    } else {
                        randomAccessFile2.read(bArr, 0, 32);
                        randomAccessFile2.read(this.s0, 0, 16);
                        z = false;
                    }
                    try {
                        try {
                            randomAccessFile2.getChannel().close();
                        } catch (Exception e4) {
                            tg4.g(e4, true);
                        }
                        randomAccessFile2.close();
                        i2 = 1;
                    } catch (Exception e5) {
                        e = e5;
                        i2 = 1;
                        if (nm.H1(e)) {
                            LaunchActivity.E(1);
                            tg4.g(e, false);
                        } else if (nm.I1(e)) {
                            fna.h(this.I0);
                            tg4.g(e, false);
                        } else {
                            tg4.g(e, true);
                        }
                        zArr = new boolean[i2];
                        zArr[0] = false;
                        if (this.B) {
                        }
                        z2 = z;
                        zArr2 = zArr;
                        str7 = str4;
                        j2 = 2;
                        if (str7 != null) {
                        }
                        if (this.U0 != null) {
                        }
                        if (this.G0.exists()) {
                        }
                        arrayList = this.M;
                        if (arrayList != null) {
                        }
                        if (y21.a) {
                        }
                        if (str2 != null) {
                        }
                        if (!this.y) {
                        }
                        mg4Var = this.f0;
                        if (mg4Var != null) {
                        }
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.G0, "rws");
                        this.N0 = randomAccessFile3;
                        j3 = this.Z;
                        if (j3 != 0) {
                        }
                        z3 = true;
                        i3 = 0;
                        if (this.N0 != null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    z = false;
                }
            } else {
                i2 = 1;
                z = false;
            }
            zArr = new boolean[i2];
            zArr[0] = false;
            if (this.B || r2 == null) {
                z2 = z;
                zArr2 = zArr;
                str7 = str4;
                j2 = 2;
            } else {
                this.A = new File(this.R0, r2);
                try {
                    RandomAccessFile randomAccessFile4 = new RandomAccessFile(this.A, "rws");
                    this.v = randomAccessFile4;
                    long length2 = randomAccessFile4.length();
                    this.w = 1;
                    if (length2 > 1) {
                        zArr[0] = this.v.readByte() != 0;
                        long j9 = 1;
                        while (j9 < length2) {
                            if (length2 - j9 < 8) {
                                break;
                            }
                            long readLong = this.v.readLong();
                            if (length2 - (j9 + 8) < 8 || readLong < j) {
                                break;
                            }
                            j2 = 2;
                            try {
                                if (readLong <= this.a0) {
                                    long readLong2 = this.v.readLong();
                                    long j10 = j9 + 16;
                                    if (length2 - j10 >= readLong2) {
                                        zArr2 = zArr;
                                        if (readLong2 <= this.i0) {
                                            try {
                                                wf4 wf4Var = new wf4(j10, readLong2);
                                                long j11 = j10 + readLong2;
                                                this.v.seek(j11);
                                                if (length2 - j11 >= 24) {
                                                    long readLong3 = this.v.readLong();
                                                    this.E = readLong3;
                                                    if (readLong3 != j) {
                                                        z2 = z;
                                                        try {
                                                            str7 = str4;
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            str7 = str4;
                                                            tg4.g(e, false);
                                                            if (!this.y) {
                                                                this.A = null;
                                                                try {
                                                                    randomAccessFile = this.v;
                                                                    if (randomAccessFile != null) {
                                                                    }
                                                                } catch (Exception e8) {
                                                                    tg4.g(e8, true);
                                                                }
                                                            }
                                                            if (str7 != null) {
                                                            }
                                                            if (this.U0 != null) {
                                                            }
                                                            if (this.G0.exists()) {
                                                            }
                                                            arrayList = this.M;
                                                            if (arrayList != null) {
                                                            }
                                                            if (y21.a) {
                                                            }
                                                            if (str2 != null) {
                                                            }
                                                            if (!this.y) {
                                                                this.N = new ArrayList(this.M);
                                                            }
                                                            mg4Var = this.f0;
                                                            if (mg4Var != null) {
                                                            }
                                                            RandomAccessFile randomAccessFile32 = new RandomAccessFile(this.G0, "rws");
                                                            this.N0 = randomAccessFile32;
                                                            j3 = this.Z;
                                                            if (j3 != 0) {
                                                            }
                                                            z3 = true;
                                                            i3 = 0;
                                                            if (this.N0 != null) {
                                                            }
                                                        }
                                                        try {
                                                            this.G = this.C > this.a0 / 2 ? (byte) 2 : (byte) 1;
                                                            this.F = readLong3;
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            tg4.g(e, false);
                                                            if (!this.y) {
                                                            }
                                                            if (str7 != null) {
                                                            }
                                                            if (this.U0 != null) {
                                                            }
                                                            if (this.G0.exists()) {
                                                            }
                                                            arrayList = this.M;
                                                            if (arrayList != null) {
                                                            }
                                                            if (y21.a) {
                                                            }
                                                            if (str2 != null) {
                                                            }
                                                            if (!this.y) {
                                                            }
                                                            mg4Var = this.f0;
                                                            if (mg4Var != null) {
                                                            }
                                                            RandomAccessFile randomAccessFile322 = new RandomAccessFile(this.G0, "rws");
                                                            this.N0 = randomAccessFile322;
                                                            j3 = this.Z;
                                                            if (j3 != 0) {
                                                            }
                                                            z3 = true;
                                                            i3 = 0;
                                                            if (this.N0 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        z2 = z;
                                                        str7 = str4;
                                                    }
                                                    this.C = this.v.readLong();
                                                    this.D = this.v.readLong();
                                                    j9 = j11 + 24;
                                                    if (this.t == null) {
                                                        this.t = new HashMap();
                                                    }
                                                    if (this.u == null) {
                                                        this.u = new HashMap();
                                                    }
                                                    this.t.put(Long.valueOf(readLong), wf4Var);
                                                    this.u.put(Long.valueOf(readLong), 1);
                                                    this.x = (int) (this.x + readLong2);
                                                    this.w = (int) (readLong2 + 36 + this.w);
                                                    z = z2;
                                                    zArr = zArr2;
                                                    str4 = str7;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                                z2 = z;
                                            }
                                        }
                                        z2 = z;
                                        str7 = str4;
                                        break;
                                    }
                                }
                                z2 = z;
                                zArr2 = zArr;
                                str7 = str4;
                                break;
                            } catch (Exception e11) {
                                e = e11;
                                z2 = z;
                                zArr2 = zArr;
                            }
                        }
                    }
                    z2 = z;
                    zArr2 = zArr;
                    str7 = str4;
                    j2 = 2;
                    this.v.seek(this.w);
                } catch (Exception e12) {
                    e = e12;
                    z2 = z;
                    zArr2 = zArr;
                    str7 = str4;
                    j2 = 2;
                }
                if (!this.y && this.t == null) {
                    this.A = null;
                    randomAccessFile = this.v;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.getChannel().close();
                        } catch (Exception e13) {
                            tg4.g(e13, true);
                        }
                        this.v.close();
                        this.v = null;
                    }
                }
            }
            if (str7 != null) {
                this.K0 = new File(this.R0, str7);
                if (!this.G0.exists()) {
                    this.K0.delete();
                }
                try {
                    RandomAccessFile randomAccessFile5 = new RandomAccessFile(this.K0, "rws");
                    this.P0 = randomAccessFile5;
                    long length3 = randomAccessFile5.length();
                    if (length3 % 8 == 4) {
                        int readInt = this.P0.readInt();
                        if (readInt <= (length3 - 4) / j2) {
                            for (int i5 = 0; i5 < readInt; i5++) {
                                long readLong4 = this.P0.readLong();
                                long readLong5 = this.P0.readLong();
                                this.M.add(new xf4(readLong4, readLong5));
                                this.O.add(new xf4(readLong4, readLong5));
                            }
                        }
                    }
                } catch (Exception e14) {
                    Typeface typeface = nm.a;
                    tg4.g(e14, !((e14 instanceof FileNotFoundException) || (e14 instanceof EOFException)));
                }
            }
            if (this.U0 != null) {
                bh4 bh4Var4 = og4.I(this.Q).d;
                File file7 = this.K0;
                ah4 ah4Var = this.U0;
                bh4Var4.getClass();
                byte b4 = 28;
                if (file7 != null && ah4Var != null) {
                    bh4Var4.i(new u03(bh4Var4, file7, ah4Var, b4));
                }
                bh4 bh4Var5 = og4.I(this.Q).d;
                File file8 = this.G0;
                ah4 ah4Var2 = this.U0;
                bh4Var5.getClass();
                if (file8 != null && ah4Var2 != null) {
                    bh4Var5.i(new u03(bh4Var5, file8, ah4Var2, b4));
                }
            }
            if (this.G0.exists()) {
                ArrayList arrayList2 = this.M;
                if (arrayList2 != null && arrayList2.isEmpty()) {
                    this.M.add(new xf4(0L, this.a0));
                    this.O.add(new xf4(0L, this.a0));
                }
            } else {
                File file9 = this.G0;
                if (z2) {
                    file9.delete();
                } else {
                    long length4 = file9.length();
                    if (str2 == null || length4 % this.i0 == j) {
                        long j12 = j;
                        long length5 = this.G0.length();
                        int i6 = this.i0;
                        long j13 = i6;
                        long j14 = length5 / j13;
                        if ((length5 ^ j13) < j12 && j13 * j14 != length5) {
                            j14--;
                        }
                        long j15 = j14 * i6;
                        this.Z = j15;
                        this.P = j15;
                    } else {
                        this.P = j;
                    }
                    ArrayList arrayList3 = this.M;
                    if (arrayList3 != null && arrayList3.isEmpty()) {
                        this.M.add(new xf4(this.Z, this.a0));
                        this.O.add(new xf4(this.Z, this.a0));
                    }
                }
            }
            arrayList = this.M;
            if (arrayList != null) {
                this.Z = this.a0;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    xf4 xf4Var = (xf4) this.M.get(i7);
                    this.Z -= xf4Var.b - xf4Var.a;
                }
                this.P = this.Z;
            }
            if (y21.a) {
                boolean z8 = this.y;
                File file10 = this.G0;
                if (z8) {
                    tg4.b("start preloading file to temp = " + file10);
                } else {
                    StringBuilder sb2 = new StringBuilder("start loading file to temp = ");
                    sb2.append(file10);
                    sb2.append(" final = ");
                    sb2.append(this.I0);
                    sb2.append(" priority");
                    h50.q(this.T0, sb2);
                }
            }
            if (str2 != null) {
                this.J0 = new File(this.R0, str2);
                try {
                    this.O0 = new RandomAccessFile(this.J0, "rws");
                    if (this.Z != 0 && !z2) {
                        long length6 = this.J0.length();
                        if (length6 <= 0 || length6 % 64 != 0) {
                            this.Z = 0L;
                            this.P = 0L;
                        } else {
                            this.O0.read(this.h0, 0, 64);
                        }
                    }
                } catch (Exception e15) {
                    this.Z = 0L;
                    this.P = 0L;
                    if (nm.H1(e15)) {
                        LaunchActivity.E(1);
                        tg4.g(e15, false);
                    } else if (nm.I1(e15)) {
                        fna.h(this.I0);
                        tg4.g(e15, false);
                    } else {
                        tg4.g(e15, true);
                    }
                }
            }
            if (!this.y && this.Z != 0 && this.a0 > 0 && this.M != null) {
                this.N = new ArrayList(this.M);
            }
            mg4Var = this.f0;
            if (mg4Var != null) {
                long j16 = this.Z;
                long j17 = this.a0;
                if (j16 != j17 && j17 > 0) {
                    mg4Var.a(this, j16, j17);
                }
            }
            try {
                RandomAccessFile randomAccessFile3222 = new RandomAccessFile(this.G0, "rws");
                this.N0 = randomAccessFile3222;
                j3 = this.Z;
                if (j3 != 0) {
                    randomAccessFile3222.seek(j3);
                }
                z3 = true;
                i3 = 0;
            } catch (Exception e16) {
                i3 = 0;
                tg4.g(e16, false);
                z3 = true;
                if (nm.H1(e16)) {
                    LaunchActivity.E(1);
                    j(-1, true);
                    return;
                } else if (nm.I1(e16)) {
                    fna.h(this.I0);
                    tg4.g(e16, false);
                    j(-1, true);
                    return;
                }
            }
            if (this.N0 != null) {
                j(i3, z3);
                return;
            } else {
                this.R = z3;
                Utilities.d.b(new b04(this, zArr2, (byte) 20));
                return;
            }
        }
        q3c q3cVar = this.U;
        long j18 = q3cVar.volume_id;
        j = 0;
        if (j18 == 0 || q3cVar.local_id == 0) {
            int i8 = this.S;
            if (i8 == 0 || q3cVar.id == 0) {
                j(0, true);
                return;
            }
            if (this.m0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(i8);
                sb3.append("_");
                r3 = ss6.r(sb3, this.U.id, ".temp.enc");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.S);
                sb4.append("_");
                sb4.append(this.U.id);
                k = h50.k(sb4, this.M0, ".enc");
                if (this.g0 != null) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.S);
                    sb5.append("_");
                    r4 = ss6.r(sb5, this.U.id, "_64.iv.enc");
                    str5 = k;
                }
                str5 = k;
                r2 = null;
                str4 = null;
                str6 = r3;
                str2 = null;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i8);
                sb6.append("_");
                r = ss6.r(sb6, this.U.id, ".temp");
                str = this.S + "_" + this.U.id + this.M0;
                if (this.g0 != null) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(this.S);
                    sb7.append("_");
                    str2 = ss6.r(sb7, this.U.id, "_64.iv");
                } else {
                    str2 = null;
                }
                if (this.M != null) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(this.S);
                    sb8.append("_");
                    str3 = ss6.r(sb8, this.U.id, "_64.pt");
                } else {
                    str3 = null;
                }
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.S);
                sb9.append("_");
                r2 = ss6.r(sb9, this.U.id, "_64.preload");
                str4 = str3;
                str5 = str;
                str6 = r;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            }
        } else {
            int i9 = this.S;
            if (i9 == Integer.MIN_VALUE || j18 == -2147483648L || i9 == 0) {
                j(0, true);
                return;
            }
            boolean z9 = this.m0;
            long j19 = q3cVar.volume_id;
            if (z9) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(j19);
                sb10.append("_");
                r3 = emb.k(sb10, this.U.local_id, ".temp.enc");
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.U.volume_id);
                sb11.append("_");
                sb11.append(this.U.local_id);
                sb11.append(".");
                k = h50.k(sb11, this.M0, ".enc");
                if (this.g0 != null) {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.U.volume_id);
                    sb12.append("_");
                    r4 = emb.k(sb12, this.U.local_id, "_64.iv.enc");
                    str5 = k;
                }
                str5 = k;
                r2 = null;
                str4 = null;
                str6 = r3;
                str2 = null;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            } else {
                StringBuilder sb13 = new StringBuilder();
                sb13.append(j19);
                sb13.append("_");
                r = emb.k(sb13, this.U.local_id, ".temp");
                str = this.U.volume_id + "_" + this.U.local_id + "." + this.M0;
                if (this.g0 != null) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(this.U.volume_id);
                    sb14.append("_");
                    str2 = emb.k(sb14, this.U.local_id, "_64.iv");
                } else {
                    str2 = null;
                }
                if (this.M != null) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(this.U.volume_id);
                    sb15.append("_");
                    str3 = emb.k(sb15, this.U.local_id, "_64.pt");
                } else {
                    str3 = null;
                }
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.U.volume_id);
                sb16.append("_");
                r2 = emb.k(sb16, this.U.local_id, "_64.preload");
                str4 = str3;
                str5 = str;
                str6 = r;
                this.D0 = new ArrayList(this.j0);
                this.E0 = new ArrayList();
                this.F0 = new ArrayList(this.j0 - 1);
                this.X = (byte) 1;
                obj = this.o0;
                if (!(obj instanceof TLRPC.TL_theme)) {
                }
                exists = file.exists();
                this.L0 = exists;
                if (exists) {
                }
                if (!exists) {
                }
            }
        }
        r2 = null;
        str4 = null;
        str6 = r3;
        str2 = r4;
        this.D0 = new ArrayList(this.j0);
        this.E0 = new ArrayList();
        this.F0 = new ArrayList(this.j0 - 1);
        this.X = (byte) 1;
        obj = this.o0;
        if (!(obj instanceof TLRPC.TL_theme)) {
        }
        exists = file.exists();
        this.L0 = exists;
        if (exists) {
        }
        if (!exists) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        if ("speech_model".equals(r2) != false) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(int i) {
        int i2;
        int max;
        int i3;
        byte b;
        long j;
        int i4;
        long j2;
        long j3;
        TLMethod<?> tLMethod;
        byte b2;
        long j4;
        q3c q3cVar;
        byte b3;
        HashMap hashMap;
        wf4 wf4Var;
        ArrayList arrayList;
        long j5;
        boolean z;
        Pair m;
        Pair m2;
        zf4 zf4Var = this;
        Utilities.d.a(zf4Var.h);
        boolean z2 = y21.a;
        byte b4 = 1;
        if (zf4Var.X == 5) {
            zf4Var.X = (byte) 1;
        }
        if (zf4Var.Y || zf4Var.y0 || zf4Var.X != 1 || zf4Var.z0) {
            return;
        }
        long j6 = 0;
        if (zf4Var.j || zf4Var.d0 != 0 || zf4Var.K || zf4Var.F0.size() + zf4Var.D0.size() < zf4Var.j0) {
            if (zf4Var.y) {
                if (zf4Var.P > 2097152) {
                    return;
                }
                if (zf4Var.G != 0 && zf4Var.D0.size() > 0) {
                    return;
                }
            }
            ?? r10 = 0;
            if (zf4Var.j) {
                max = Math.max(0, zf4Var.j0 - zf4Var.D0.size());
            } else {
                if (zf4Var.d0 != 0 || zf4Var.K || ((zf4Var.y && zf4Var.G == 0) || zf4Var.a0 <= 0)) {
                    i2 = 1;
                    if (!zf4Var.A0) {
                        qh4 n = qh4.n(zf4Var.Q);
                        Object obj = zf4Var.o0;
                        Object[] objArr = {zf4Var.U, zf4Var};
                        Pair p = qh4.p(objArr, obj);
                        if (p != null) {
                            q3c q3cVar2 = (q3c) p.first;
                            String str = (String) p.second;
                            String o = qh4.o(obj);
                            if (o != null) {
                                if (obj instanceof String) {
                                    String str2 = (String) obj;
                                    String str3 = "wallpaper";
                                    if (!"wallpaper".equals(str2)) {
                                        str3 = "gif";
                                        if (!str2.startsWith("gif")) {
                                            str3 = "recent";
                                            if (!"recent".equals(str2)) {
                                                str3 = "fav";
                                                if (!"fav".equals(str2)) {
                                                    str3 = "update";
                                                    if (!"update".equals(str2)) {
                                                        str3 = "speech_model";
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str = str3;
                                }
                                nh4 b5 = n.b(str);
                                if (b5 == null || (m2 = n.m(q3cVar2, o, b5.a, objArr)) == null) {
                                    nh4 b6 = n.b(o);
                                    if (b6 != null && (m = n.m(q3cVar2, null, b6.a, objArr)) != null) {
                                        z = qh4.w((byte[]) m.first, (q3c) m.second, q3cVar2, objArr);
                                    }
                                } else {
                                    z = qh4.w((byte[]) m2.first, (q3c) m2.second, q3cVar2, objArr);
                                }
                                if (z) {
                                    tg4.b(zf4Var.r + " before download updated file ref from file ref cache!");
                                }
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                    i3 = 0;
                    zf4 zf4Var2 = zf4Var;
                    while (i3 < i2) {
                        if (!zf4Var2.y) {
                            b = b4;
                            j = j6;
                            ArrayList arrayList2 = zf4Var2.O;
                            if (arrayList2 != null) {
                                long j7 = zf4Var2.d0;
                                if (j7 == j) {
                                    j7 = zf4Var2.c0;
                                }
                                if (zf4Var2.t0) {
                                    j7 = (j7 / 131072) << 17;
                                }
                                int size = arrayList2.size();
                                int i5 = r10;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                while (true) {
                                    if (i5 >= size) {
                                        i4 = i2;
                                        j3 = Long.MAX_VALUE;
                                        j7 = j8;
                                        break;
                                    }
                                    xf4 xf4Var = (xf4) zf4Var2.O.get(i5);
                                    if (j7 != j) {
                                        j3 = Long.MAX_VALUE;
                                        long j10 = xf4Var.a;
                                        i4 = i2;
                                        if (j10 <= j7 && xf4Var.b > j7) {
                                            j9 = Long.MAX_VALUE;
                                            break;
                                        } else if (j7 < j10 && j10 < j8) {
                                            j8 = j10;
                                        }
                                    } else {
                                        i4 = i2;
                                    }
                                    j9 = Math.min(j9, xf4Var.a);
                                    i5++;
                                    i2 = i4;
                                }
                                if (j7 != j3) {
                                    j2 = j7;
                                } else {
                                    if (j9 == j3) {
                                        boolean z3 = y21.a;
                                        return;
                                    }
                                    j2 = j9;
                                }
                            } else {
                                i4 = i2;
                                j2 = zf4Var2.P;
                            }
                        } else {
                            if (zf4Var2.G != 0 && zf4Var2.F <= j6) {
                                boolean z4 = y21.a;
                                return;
                            }
                            j2 = zf4Var2.C;
                            if (j2 == -1) {
                                int i6 = (TLObject.FLAG_21 / zf4Var2.i0) + 2;
                                long j11 = j6;
                                while (true) {
                                    if (i6 == 0) {
                                        b = b4;
                                        j = j6;
                                        j2 = j11;
                                        break;
                                    }
                                    if (!zf4Var2.u.containsKey(Long.valueOf(j11))) {
                                        j2 = j11;
                                        b = b4;
                                        j = j6;
                                        break;
                                    }
                                    long j12 = zf4Var2.i0;
                                    j11 += j12;
                                    long j13 = zf4Var2.a0;
                                    if (j11 > j13) {
                                        j2 = j11;
                                        b = b4;
                                        j = j6;
                                        break;
                                    }
                                    byte b7 = b4;
                                    if (zf4Var2.G == 2) {
                                        j5 = j6;
                                        if (j11 == (r4 << 3)) {
                                            j11 = ((j13 - 1048576) / j12) * j12;
                                        }
                                    } else {
                                        j5 = j6;
                                    }
                                    i6--;
                                    b4 = b7;
                                    j6 = j5;
                                }
                                b4 = r10;
                                if (b4 == 0 && zf4Var2.D0.isEmpty()) {
                                    zf4Var2.k(r10, r10, r10);
                                }
                            } else {
                                b = b4;
                                j = j6;
                            }
                            HashMap hashMap2 = zf4Var2.u;
                            if (hashMap2 == null) {
                                hashMap2 = new HashMap();
                                zf4Var2.u = hashMap2;
                            }
                            hashMap2.put(Long.valueOf(j2), Integer.valueOf(b));
                            boolean z5 = y21.a;
                            StringBuilder o2 = vs8.o(j2, "start next preload from ", " size ");
                            o2.append(zf4Var2.a0);
                            o2.append(" for ");
                            o2.append(zf4Var2.A);
                            tg4.b(o2.toString());
                            zf4Var2.F -= zf4Var2.i0;
                            i4 = i2;
                        }
                        int i7 = zf4Var2.J;
                        if (i7 > 0 && j2 >= i7 && zf4Var2.j && zf4Var2.T0 < 3) {
                            boolean z6 = y21.a;
                            return;
                        }
                        long j14 = zf4Var2.a0;
                        if (j14 > j && j2 > j && j2 >= j14) {
                            boolean z7 = y21.a;
                            return;
                        }
                        boolean z8 = zf4Var2.t0;
                        int i8 = zf4Var2.i0;
                        if (z8) {
                            if (i8 > 131072) {
                                long j15 = i8;
                                if (j2 % j15 == j) {
                                    if (zf4Var2.O != null) {
                                        long min = Math.min(j14, j15 + j2);
                                        for (int i9 = 0; i9 < zf4Var2.O.size(); i9++) {
                                            xf4 xf4Var2 = (xf4) zf4Var2.O.get(i9);
                                            if (xf4Var2.a <= j2 && xf4Var2.b >= min) {
                                                i8 = zf4Var2.i0;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            i8 = 131072;
                        }
                        int i10 = i8;
                        if (!zf4Var2.y && (arrayList = zf4Var2.O) != null) {
                            zf4Var2.a(j2, i10 + j2, arrayList, false);
                            boolean z9 = y21.a;
                        }
                        long j16 = zf4Var2.a0;
                        boolean z10 = (j16 <= j || i3 == i4 + (-1) || (j16 > j && ((long) i10) + j2 >= j16)) ? b : 0;
                        int i11 = i == -1 ? ((zf4Var2.k0 & (zf4Var2.g - 1)) << 16) | 2 : i;
                        int i12 = zf4Var2.S0 ? 32 : 0;
                        if (zf4Var2.f) {
                            i12 = j16 < 20480 ? i12 | 393216 : 262144 | i12;
                        }
                        if (zf4Var2.t0) {
                            gbe gbeVar = new gbe();
                            gbeVar.file_token = zf4Var2.w0;
                            gbeVar.offset = j2;
                            gbeVar.limit = i10;
                            i12 |= 1;
                            tLMethod = gbeVar;
                        } else if (zf4Var2.V != null) {
                            jbe jbeVar = new jbe();
                            jbeVar.location = zf4Var2.V;
                            jbeVar.offset = (int) j2;
                            jbeVar.limit = i10;
                            tLMethod = jbeVar;
                        } else {
                            ibe ibeVar = new ibe();
                            ibeVar.location = zf4Var2.U;
                            ibeVar.offset = j2;
                            ibeVar.limit = i10;
                            ibeVar.cdn_supported = !zf4Var2.y;
                            tLMethod = ibeVar;
                        }
                        TLMethod<?> tLMethod2 = tLMethod;
                        zf4Var2.P += i10;
                        yf4 yf4Var = new yf4();
                        zf4Var2.D0.add(yf4Var);
                        yf4Var.e = j2;
                        yf4Var.c = i10;
                        boolean z11 = zf4Var2.t0;
                        yf4Var.j = z11;
                        yf4Var.i = zf4Var2.e;
                        yf4Var.d = i11;
                        if (!z11 && !zf4Var2.y && zf4Var2.B && zf4Var2.v != null && (hashMap = zf4Var2.t) != null && (wf4Var = (wf4) hashMap.get(Long.valueOf(j2))) != null) {
                            yf4Var.f = new pid();
                            try {
                                boolean z12 = y21.a;
                            } catch (Exception unused) {
                            }
                            if (wf4Var.b > 2147483647L) {
                                b2 = 0;
                                throw new RuntimeException("cast long to integer");
                            }
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer((int) wf4Var.b);
                            zf4Var2.v.seek(wf4Var.a);
                            zf4Var2.v.getChannel().read(nativeByteBuffer.buffer);
                            b2 = 0;
                            try {
                                nativeByteBuffer.buffer.position(0);
                                yf4Var.f.bytes = nativeByteBuffer;
                                Utilities.d.b(new sf4(zf4Var2, yf4Var, b2));
                                b3 = b;
                                j4 = j;
                            } catch (Exception unused2) {
                            }
                            i3++;
                            j6 = j4;
                            i2 = i4;
                            r10 = b2;
                            b4 = b3;
                            zf4Var2 = zf4Var2;
                            if (zf4Var2.d0 == j) {
                                boolean z13 = y21.a;
                                vs8.r(zf4Var2.d0, new StringBuilder("frame get offset = "));
                                j4 = j;
                                zf4Var2.d0 = j4;
                                zf4Var2.e0 = yf4Var;
                            } else {
                                j4 = j;
                            }
                            q3cVar = zf4Var2.U;
                            if ((q3cVar instanceof v3c) || ((v3c) q3cVar).photo_id != j4) {
                                yf4Var.i = zf4Var2.e;
                                if (y21.a) {
                                    yf4Var.b = System.currentTimeMillis();
                                }
                                int i13 = i12 | 2048;
                                int i14 = !zf4Var2.t0 ? zf4Var2.x0 : zf4Var2.S;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zf4Var2.Q);
                                Object obj2 = zf4Var2;
                                int i15 = i11;
                                zf4Var2 = obj2;
                                int sendRequestSync = connectionsManager.sendRequestSync(tLMethod2, new mo3(obj2, yf4Var, i14, i15, tLMethod2, (byte) 2), null, null, i13, i14, i15, z10);
                                yf4Var.a = sendRequestSync;
                                if (y21.a) {
                                    StringBuilder sb = new StringBuilder("debug_loading: ");
                                    sb.append(zf4Var2.I0.getName());
                                    sb.append(" dc=");
                                    sb.append(i14);
                                    sb.append(" send reqId ");
                                    sb.append(yf4Var.a);
                                    sb.append(" offset=");
                                    sb.append(yf4Var.e);
                                    sb.append(" conType=");
                                    sb.append(i15);
                                    sb.append(" priority=");
                                    h50.q(zf4Var2.T0, sb);
                                }
                                b3 = b;
                                nm.h3(new rf4(zf4Var2, sendRequestSync, b3));
                                zf4Var2.k0 += b3;
                            } else {
                                zf4Var2.p(yf4Var);
                                b3 = b;
                            }
                            i3++;
                            j6 = j4;
                            i2 = i4;
                            r10 = b2;
                            b4 = b3;
                            zf4Var2 = zf4Var2;
                        }
                        b2 = 0;
                        if (zf4Var2.d0 == j) {
                        }
                        q3cVar = zf4Var2.U;
                        if (q3cVar instanceof v3c) {
                        }
                        yf4Var.i = zf4Var2.e;
                        if (y21.a) {
                        }
                        int i132 = i12 | 2048;
                        int i142 = !zf4Var2.t0 ? zf4Var2.x0 : zf4Var2.S;
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(zf4Var2.Q);
                        Object obj22 = zf4Var2;
                        int i152 = i11;
                        zf4Var2 = obj22;
                        int sendRequestSync2 = connectionsManager2.sendRequestSync(tLMethod2, new mo3(obj22, yf4Var, i142, i152, tLMethod2, (byte) 2), null, null, i132, i142, i152, z10);
                        yf4Var.a = sendRequestSync2;
                        if (y21.a) {
                        }
                        b3 = b;
                        nm.h3(new rf4(zf4Var2, sendRequestSync2, b3));
                        zf4Var2.k0 += b3;
                        i3++;
                        j6 = j4;
                        i2 = i4;
                        r10 = b2;
                        b4 = b3;
                        zf4Var2 = zf4Var2;
                    }
                }
                max = Math.max(0, (zf4Var.j0 - zf4Var.D0.size()) - (zf4Var.f ? zf4Var.F0.size() : 0));
            }
            i2 = max;
            if (!zf4Var.A0) {
            }
            i3 = 0;
            zf4 zf4Var22 = zf4Var;
            while (i3 < i2) {
            }
        }
    }

    public final void t() {
        boolean z = !gj7.w1(this.Q).r4.K0.f && this.a0 > 0 && this.g0 == null && !this.m0 && !this.y && this.J == 0;
        this.f = z;
        if (z) {
            boolean p = b6f.h(this.Q).p();
            this.g = p ? (byte) 8 : (byte) 2;
            this.j0 = ((p ? 16 : 2) << 20) / this.i0;
        }
    }

    public final void u() {
        if ((this.J > 0 || gj7.w1(this.Q).r4.h3.f) && !this.e) {
            this.o = TLObject.FLAG_19;
            this.p = (byte) 8;
            this.q = (byte) 8;
        } else {
            this.o = 131072;
            this.p = (byte) 4;
            this.q = (byte) 4;
        }
        if (this.j) {
            this.o = 131072;
            this.q = (byte) 8;
        }
    }

    public zf4(r6a r6aVar) {
        this.g = (byte) 2;
        this.h = new pf4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new pf4(this, (byte) 4);
        u();
        s3c s3cVar = new s3c((byte) 1);
        this.U = s3cVar;
        rmc rmcVar = r6aVar.b;
        s3cVar.id = rmcVar.id;
        s3cVar.access_hash = rmcVar.access_hash;
        this.S = rmcVar.dc_id;
        this.a0 = rmcVar.size;
        this.n0 = true;
        this.Y0 = 67108864;
        this.M0 = ".jpg";
    }

    public zf4(int i, zuf zufVar) {
        this.g = (byte) 2;
        this.h = new pf4(this, (byte) 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new pf4(this, (byte) 4);
        u();
        this.Q = i;
        this.W = zufVar;
        this.V = zufVar.b;
        this.a0 = zufVar.d;
        int i2 = gj7.w1(i).x3;
        this.S = i2;
        this.T = i2;
        String J = og4.J(zufVar.e);
        if (zufVar.e.startsWith("image/")) {
            this.Y0 = 16777216;
        } else if (zufVar.e.equals("audio/ogg")) {
            this.Y0 = ConnectionsManager.FileTypeAudio;
        } else if (zufVar.e.startsWith("video/")) {
            this.Y0 = 33554432;
        } else {
            this.Y0 = 67108864;
        }
        this.n0 = true;
        this.M0 = xt5.x(zufVar.a, J);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zf4(yt5 yt5Var, Object obj, String str, long j) {
        q3c r3cVar;
        this.g = (byte) 2;
        Object[] objArr = 0;
        this.h = new pf4(this, 0 == true ? 1 : 0);
        this.o = 131072;
        this.p = (byte) 4;
        this.q = (byte) 4;
        this.H = new byte[24];
        this.X = (byte) 0;
        this.C0 = new ArrayList();
        this.c1 = new pf4(this, (byte) 4);
        u();
        this.o0 = obj;
        this.j = obj instanceof TL_stories.TL_storyItem;
        this.U0 = og4.G(obj);
        this.q0 = yt5Var.p == 2;
        if (yt5Var.c != null) {
            s3c s3cVar = new s3c(objArr == true ? 1 : 0);
            this.U = s3cVar;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = yt5Var.f;
            long j2 = tL_fileLocationToBeDeprecated.volume_id;
            s3cVar.id = j2;
            s3cVar.volume_id = j2;
            s3cVar.local_id = tL_fileLocationToBeDeprecated.local_id;
            s3cVar.access_hash = yt5Var.e;
            byte[] bArr = new byte[32];
            this.h0 = bArr;
            System.arraycopy(yt5Var.d, 0, bArr, 0, 32);
            this.g0 = yt5Var.c;
        } else if (yt5Var.n != null) {
            v3c v3cVar = new v3c();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = yt5Var.f;
            long j3 = tL_fileLocationToBeDeprecated2.volume_id;
            v3cVar.id = j3;
            v3cVar.volume_id = j3;
            v3cVar.local_id = tL_fileLocationToBeDeprecated2.local_id;
            v3cVar.photo_id = yt5Var.s;
            v3cVar.big = yt5Var.m == 0;
            v3cVar.peer = yt5Var.n;
            this.U = v3cVar;
        } else if (yt5Var.o != null) {
            x3c x3cVar = new x3c();
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = yt5Var.f;
            long j4 = tL_fileLocationToBeDeprecated3.volume_id;
            x3cVar.id = j4;
            x3cVar.volume_id = j4;
            x3cVar.local_id = tL_fileLocationToBeDeprecated3.local_id;
            x3cVar.thumb_version = yt5Var.q;
            x3cVar.stickerset = yt5Var.o;
            this.U = x3cVar;
        } else if (yt5Var.u != null) {
            if (yt5Var.s != 0) {
                r3cVar = new w3c();
                this.U = r3cVar;
                r3cVar.id = yt5Var.s;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated4 = yt5Var.f;
                r3cVar.volume_id = tL_fileLocationToBeDeprecated4.volume_id;
                r3cVar.local_id = tL_fileLocationToBeDeprecated4.local_id;
                r3cVar.access_hash = yt5Var.e;
                r3cVar.file_reference = yt5Var.b;
                r3cVar.thumb_size = yt5Var.u;
                if (yt5Var.p == 2) {
                    this.n0 = true;
                }
            } else {
                r3cVar = new r3c();
                this.U = r3cVar;
                r3cVar.id = yt5Var.t;
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated5 = yt5Var.f;
                r3cVar.volume_id = tL_fileLocationToBeDeprecated5.volume_id;
                r3cVar.local_id = tL_fileLocationToBeDeprecated5.local_id;
                r3cVar.access_hash = yt5Var.e;
                r3cVar.file_reference = yt5Var.b;
                r3cVar.thumb_size = yt5Var.u;
            }
            if (r3cVar.file_reference == null) {
                r3cVar.file_reference = new byte[0];
            }
        } else {
            t3c t3cVar = new t3c();
            this.U = t3cVar;
            TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated6 = yt5Var.f;
            t3cVar.volume_id = tL_fileLocationToBeDeprecated6.volume_id;
            t3cVar.local_id = tL_fileLocationToBeDeprecated6.local_id;
            t3cVar.secret = yt5Var.e;
            byte[] bArr2 = yt5Var.b;
            t3cVar.file_reference = bArr2;
            if (bArr2 == null) {
                t3cVar.file_reference = new byte[0];
            }
            this.n0 = true;
        }
        byte b = yt5Var.p;
        this.X0 = b == 1 || b == 3;
        int i = yt5Var.a;
        this.S = i;
        this.T = i;
        this.Y0 = 16777216;
        this.a0 = j;
        this.M0 = str == null ? "jpg" : str;
    }
}
