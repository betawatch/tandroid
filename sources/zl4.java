// default package

import android.net.Uri;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap$-EL;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.tgnet.TLRPC;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zl4 implements kc3, xj4 {
    public static final ConcurrentHashMap L = new ConcurrentHashMap();
    public static final ConcurrentHashMap M = new ConcurrentHashMap();
    public boolean H = true;
    public final ArrayList I = new ArrayList(1);
    public int J;
    public qc3 K;
    public wj4 a;
    public Uri b;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public long h;
    public CountDownLatch n;
    public RandomAccessFile r;
    public TLRPC.TL_document s;
    public Object w;
    public int x;
    public File y;

    public static Uri d(int i, Object obj, TLRPC.Document document) {
        String t = mk4.t(null, document);
        mk4.I(i);
        File L2 = mk4.L(document);
        if (L2 != null && L2.exists()) {
            return Uri.fromFile(L2);
        }
        try {
            StringBuilder sb = new StringBuilder("?account=");
            sb.append(i);
            sb.append("&id=");
            sb.append(document.id);
            sb.append("&hash=");
            sb.append(document.access_hash);
            sb.append("&dc=");
            sb.append(document.dc_id);
            sb.append("&size=");
            sb.append(document.size);
            sb.append("&mime=");
            sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
            sb.append("&rid=");
            sb.append(mk4.I(i).H(obj));
            sb.append("&name=");
            sb.append(URLEncoder.encode(mk4.D(document), "UTF-8"));
            sb.append("&reference=");
            byte[] bArr = document.file_reference;
            if (bArr == null) {
                bArr = new byte[0];
            }
            sb.append(Utilities.f(bArr));
            return Uri.parse("tg://" + t + sb.toString());
        } catch (UnsupportedEncodingException e) {
            rk4.g(e, true);
            return null;
        }
    }

    @Override // xj4
    public final void a() {
        CountDownLatch countDownLatch = this.n;
        this.n = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // kc3
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        ArrayList arrayList = this.I;
        if (arrayList.contains(kmcVar)) {
            return;
        }
        arrayList.add(kmcVar);
        this.J++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        qc3 qc3Var = this.K;
        String str = swc.a;
        for (int i2 = 0; i2 < this.J; i2++) {
            kmc kmcVar = (kmc) this.I.get(i2);
            boolean z = this.H;
            wf3 wf3Var = (wf3) kmcVar;
            synchronized (wf3Var) {
                if (z) {
                    if (qc3Var != null) {
                    }
                    wf3Var.i += i;
                }
            }
        }
    }

    public final int c() {
        Integer num = (Integer) ConcurrentMap$-EL.getOrDefault(M, Long.valueOf(this.s.id), null);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    @Override // kc3
    public final void close() {
        rk4.d("FileStreamLoadOperation " + this.s.id + " close me=" + this);
        wj4 wj4Var = this.a;
        byte b = 1;
        if (wj4Var != null) {
            Utilities.d.b(new nj4(wj4Var, this, b));
        }
        RandomAccessFile randomAccessFile = this.r;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            this.r = null;
        }
        this.b = null;
        L.remove(Long.valueOf(this.s.id));
        if (this.f) {
            this.f = false;
            qc3 qc3Var = this.K;
            String str = swc.a;
            for (int i = 0; i < this.J; i++) {
                ((wf3) ((kmc) this.I.get(i))).g(qc3Var, this.H);
            }
            this.K = null;
        }
        CountDownLatch countDownLatch = this.n;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.n = null;
        }
    }

    @Override // kc3
    public final Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // kc3
    public final Uri getUri() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x024b  */
    @Override // kc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(qc3 qc3Var) {
        int i;
        TLRPC.TL_document tL_document;
        ArrayList arrayList = this.I;
        Uri uri = qc3Var.a;
        long j = qc3Var.e;
        this.b = uri;
        for (int i2 = 0; i2 < this.J; i2++) {
            ((kmc) arrayList.get(i2)).getClass();
        }
        int intValue = Utilities.z(this.b.getQueryParameter("account")).intValue();
        this.x = intValue;
        this.w = mk4.I(intValue).K.get(Utilities.z(this.b.getQueryParameter("rid")));
        TLRPC.TL_document tL_document2 = new TLRPC.TL_document();
        this.s = tL_document2;
        tL_document2.access_hash = Utilities.A(this.b.getQueryParameter("hash")).longValue();
        this.s.id = Utilities.A(this.b.getQueryParameter("id")).longValue();
        this.s.size = Utilities.A(this.b.getQueryParameter("size")).longValue();
        this.s.dc_id = Utilities.z(this.b.getQueryParameter("dc")).intValue();
        this.s.mime_type = this.b.getQueryParameter("mime");
        this.s.file_reference = Utilities.v(this.b.getQueryParameter(GroupCallEngine.NAME_REFERENCE));
        TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
        tL_documentAttributeFilename.file_name = this.b.getQueryParameter("name");
        this.s.attributes.add(tL_documentAttributeFilename);
        boolean startsWith = this.s.mime_type.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND);
        TLRPC.TL_document tL_document3 = this.s;
        if (startsWith) {
            tL_document3.attributes.add(new TLRPC.TL_documentAttributeVideo());
        } else if (tL_document3.mime_type.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
            this.s.attributes.add(new TLRPC.TL_documentAttributeAudio());
        }
        L.put(Long.valueOf(this.s.id), this);
        this.h = j;
        this.e = qc3Var.f;
        mk4 I = mk4.I(this.x);
        TLRPC.TL_document tL_document4 = this.s;
        Object obj = this.w;
        long j2 = this.h;
        int c = c();
        int i3 = tL_document4 == null ? 1 : 0;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        wj4[] wj4VarArr = new wj4[1];
        mk4.N.b(new yj4(I, wj4VarArr, tL_document4, null, obj, c, this, j2, false, i3, countDownLatch));
        mk4.a(countDownLatch, true);
        this.a = wj4VarArr[0];
        this.d = 0L;
        long j3 = this.s.size - j;
        this.c = j3;
        long j4 = this.e;
        if (j4 != -1) {
            this.c = Math.min(j3, j4);
        }
        this.f = true;
        this.K = qc3Var;
        for (int i4 = 0; i4 < this.J; i4++) {
            ((wf3) ((kmc) arrayList.get(i4))).h(qc3Var, this.H);
        }
        wj4 wj4Var = this.a;
        if (wj4Var != null) {
            File e = wj4Var.e();
            this.y = e;
            if (e != null) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.y, "r");
                    this.r = randomAccessFile;
                    randomAccessFile.seek(this.h);
                } catch (Throwable unused) {
                }
                if (this.a.Z == 3) {
                    i = 0;
                    try {
                        this.H = false;
                        long length = this.y.length() - this.h;
                        this.c = length;
                        long j5 = this.e;
                        if (j5 != -1) {
                            this.c = Math.min(length, j5 - this.d);
                        }
                    } catch (Throwable unused2) {
                    }
                    rk4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
                    StringBuilder sb = new StringBuilder("FileStreamLoadOperation ");
                    sb.append(this.s.id);
                    sb.append(" ");
                    sb.append(qh7.p2(this.s));
                    sb.append("x");
                    sb.append(qh7.p2(this.s));
                    sb.append(" mime_type=");
                    sb.append(this.s.mime_type);
                    sb.append(" codec=");
                    tL_document = this.s;
                    String str = null;
                    if (tL_document != null) {
                        int size = tL_document.attributes.size();
                        int i5 = i;
                        while (true) {
                            if (i5 >= size) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = tL_document.attributes.get(i5);
                            if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                str = ((TLRPC.TL_documentAttributeVideo) documentAttribute).video_codec;
                                break;
                            }
                            i5++;
                        }
                    }
                    sb.append(str);
                    sb.append(" size=");
                    sb.append(this.s.size);
                    rk4.d(sb.toString());
                    return this.c;
                }
            }
        }
        i = 0;
        rk4.d("FileStreamLoadOperation " + this.s.id + " open operation=" + this.a + " currentFile=" + this.y + " file=" + this.r + " bytesRemaining=" + this.c + " me=" + this);
        StringBuilder sb2 = new StringBuilder("FileStreamLoadOperation ");
        sb2.append(this.s.id);
        sb2.append(" ");
        sb2.append(qh7.p2(this.s));
        sb2.append("x");
        sb2.append(qh7.p2(this.s));
        sb2.append(" mime_type=");
        sb2.append(this.s.mime_type);
        sb2.append(" codec=");
        tL_document = this.s;
        String str2 = null;
        if (tL_document != null) {
        }
        sb2.append(str2);
        sb2.append(" size=");
        sb2.append(this.s.size);
        rk4.d(sb2.toString());
        return this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0022, code lost:
    
        if (r26.f == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        RandomAccessFile randomAccessFile;
        int i5 = i2;
        int i6 = 0;
        if (i5 == 0) {
            return 0;
        }
        long j = this.c;
        if (j == 0) {
            return -1;
        }
        if (j < i5) {
            i5 = (int) j;
        }
        int i7 = i5;
        int i8 = 0;
        while (true) {
            byte b = 1;
            if (i8 == 0) {
                try {
                } catch (InterruptedException e) {
                    rk4.g(e, true);
                    return -3;
                } catch (Exception e2) {
                    throw new IOException(e2);
                }
            }
            randomAccessFile = this.r;
            if (randomAccessFile != null) {
                break;
            }
            wj4 wj4Var = this.a;
            wj4Var.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long[] jArr = new long[2];
            Utilities.d.b(new d55(wj4Var, jArr, this.h, i7, countDownLatch));
            try {
                countDownLatch.await();
            } catch (Exception unused) {
            }
            int i9 = (int) jArr[i6];
            if (i9 == 0) {
                this.n = new CountDownLatch(1);
                mk4 I = mk4.I(this.x);
                TLRPC.TL_document tL_document = this.s;
                Object obj = this.w;
                long j2 = this.h;
                int c = c();
                int i10 = tL_document == null ? 1 : i6;
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                wj4[] wj4VarArr = new wj4[1];
                i3 = i9;
                i4 = i6;
                mk4.N.b(new yj4(I, wj4VarArr, tL_document, null, obj, c, this, j2, false, i10, countDownLatch2));
                mk4.a(countDownLatch2, true);
                wj4 wj4Var2 = wj4VarArr[i4 == true ? 1 : 0];
                wj4 wj4Var3 = this.a;
                if (wj4Var3 != wj4Var2) {
                    wj4Var3.getClass();
                    Utilities.d.b(new nj4(wj4Var3, this, b));
                    this.a = wj4Var2;
                }
                CountDownLatch countDownLatch3 = this.n;
                if (countDownLatch3 != null) {
                    countDownLatch3.await();
                    this.n = null;
                }
            } else {
                i3 = i9;
                i4 = i6;
            }
            wj4 wj4Var4 = this.a;
            File file = (wj4Var4.Z == 3 && !wj4Var4.A && wj4Var4.P0) ? wj4Var4.M0 : wj4Var4.K0;
            if (this.r == null || !Objects.equals(this.y, file)) {
                if (e41.a) {
                    rk4.b("check stream file " + file);
                }
                RandomAccessFile randomAccessFile2 = this.r;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (Exception unused2) {
                    }
                }
                this.y = file;
                if (file != null) {
                    try {
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.y, "r");
                        this.r = randomAccessFile3;
                        randomAccessFile3.seek(this.h);
                        if ((this.a.Z == 3 ? true : i4) != false) {
                            this.H = i4;
                            long length = this.y.length() - this.h;
                            this.c = length;
                            long j3 = this.e;
                            if (j3 != -1) {
                                this.c = Math.min(length, j3 - this.d);
                            }
                        }
                    } catch (Throwable unused3) {
                        if ((this.a.Z == 3) && !this.y.exists()) {
                            mk4.I(this.x).e(null, null, null, null, null, this.a.s);
                            mk4 I2 = mk4.I(this.x);
                            TLRPC.TL_document tL_document2 = this.s;
                            Object obj2 = this.w;
                            long j4 = this.h;
                            int c2 = c();
                            int i11 = tL_document2 == null ? 1 : 0;
                            CountDownLatch countDownLatch4 = new CountDownLatch(1);
                            wj4[] wj4VarArr2 = new wj4[1];
                            mk4.N.b(new yj4(I2, wj4VarArr2, tL_document2, null, obj2, c2, this, j4, false, i11, countDownLatch4));
                            mk4.a(countDownLatch4, true);
                            wj4 wj4Var5 = wj4VarArr2[0];
                            wj4 wj4Var6 = this.a;
                            if (wj4Var6 != wj4Var5) {
                                wj4Var6.getClass();
                                Utilities.d.b(new nj4(wj4Var6, this, b));
                                this.a = wj4Var5;
                            }
                        }
                    }
                }
            }
            i8 = i3;
            i6 = 0;
        }
        if (!this.f) {
            return 0;
        }
        int read = randomAccessFile.read(bArr, i, i8);
        if (read > 0) {
            long j5 = read;
            this.h += j5;
            this.c -= j5;
            this.d += j5;
            b(read);
        }
        return read;
    }
}
