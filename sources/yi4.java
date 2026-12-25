// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yi4 implements ut5, md9, gv4, er9, nd9, ab5, jl0, ih9, SuccessContinuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public yi4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new o21[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            i(1, 0, jArr.length);
        }
    }

    public static yi4 m(int i, boolean z, byte[] bArr, byte[] bArr2) {
        yi4 yi4Var = new yi4((byte) 13, false);
        if (bArr == null || bArr.length == 0) {
            yi4Var.c = null;
            yi4Var.b = null;
            return yi4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return yi4Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] byteArray = serializedData.toByteArray();
            Pattern pattern = Utilities.a;
            byte[] o = Utilities.o(byteArray.length, byteArray);
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] o2 = Utilities.o(r9.length, serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(o, 0, 8);
            serializedData3.writeBytes(o2, 8, 16);
            serializedData3.writeBytes(o, 24, 8);
            yi4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            yi4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return yi4Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        yi4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        yi4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return yi4Var;
    }

    public final void A(int i) {
        lm2 lm2Var = (lm2) this.b;
        lm2Var.getClass();
        try {
            tdf tdfVar = (tdf) lm2Var.a;
            Parcel R = tdfVar.R();
            R.writeInt(i);
            tdfVar.V(R, 11);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // er9
    public final void B() {
        ((vp8) this.b).run();
    }

    public final void C(double d) {
        lm2 lm2Var = (lm2) this.b;
        lm2Var.getClass();
        try {
            tdf tdfVar = (tdf) lm2Var.a;
            Parcel R = tdfVar.R();
            R.writeDouble(d);
            tdfVar.V(R, 5);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override // er9
    public final void D() {
        wb wbVar = ((fs8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // er9
    public final void E() {
        fs8 fs8Var = (fs8) this.c;
        if (fs8Var.O0) {
            fs8Var.O0 = false;
        } else {
            fs8Var.X0.b(1);
            fs8Var.s((t31) t31.a.get(0));
        }
    }

    public final void F(int i) {
        lm2 lm2Var = (lm2) this.b;
        lm2Var.getClass();
        try {
            tdf tdfVar = (tdf) lm2Var.a;
            Parcel R = tdfVar.R();
            R.writeInt(i);
            tdfVar.V(R, 9);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void G(t77 t77Var) {
        if (t77Var == null) {
            to6.k("callback must not be null");
        } else {
            if (!((Set) this.c).remove(t77Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(t77Var);
            } finally {
                t77Var.f(null);
            }
        }
    }

    @Override // er9
    public final boolean N() {
        fs8 fs8Var = (fs8) this.c;
        boolean z = fs8Var.w0 == null;
        if (!z) {
            fs8Var.o0(null, true);
        }
        return z;
    }

    @Override // ih9
    public final void a(hh9 hh9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            hh9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            hh9Var.close();
        }
    }

    @Override // jl0
    public final il0 b(vg3 vg3Var, long j) {
        long j2 = vg3Var.d;
        int min = (int) Math.min(20000L, vg3Var.c - j2);
        yd8 yd8Var = (yd8) this.c;
        yd8Var.K(min);
        vg3Var.h(yd8Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (yd8Var.a() >= 4) {
            if (xs4.b(yd8Var.b, yd8Var.a) != 442) {
                yd8Var.O(1);
            } else {
                yd8Var.O(4);
                long c = ie9.c(yd8Var);
                if (c != -9223372036854775807L) {
                    long b = ((kcc) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new il0(b, -1, j2) : new il0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = yd8Var.b;
                    if (j4 > j) {
                        return new il0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = yd8Var.c;
                if (yd8Var.a() >= 10) {
                    yd8Var.O(9);
                    int A = yd8Var.A() & 7;
                    if (yd8Var.a() >= A) {
                        yd8Var.O(A);
                        if (yd8Var.a() >= 4) {
                            if (xs4.b(yd8Var.b, yd8Var.a) == 443) {
                                yd8Var.O(4);
                                int H = yd8Var.H();
                                if (yd8Var.a() < H) {
                                    yd8Var.N(i4);
                                } else {
                                    yd8Var.O(H);
                                }
                            }
                            while (true) {
                                if (yd8Var.a() < 4) {
                                    break;
                                }
                                int b2 = xs4.b(yd8Var.b, yd8Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                yd8Var.O(4);
                                if (yd8Var.a() < 2) {
                                    yd8Var.N(i4);
                                    break;
                                }
                                yd8Var.N(Math.min(yd8Var.c, yd8Var.b + yd8Var.H()));
                            }
                        } else {
                            yd8Var.N(i4);
                        }
                    } else {
                        yd8Var.N(i4);
                    }
                } else {
                    yd8Var.N(i4);
                }
                i = yd8Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new il0(j3, -2, j2 + i) : il0.d;
    }

    @Override // jl0
    public final void c() {
        yd8 yd8Var = (yd8) this.c;
        byte[] bArr = swc.b;
        yd8Var.L(bArr.length, bArr);
    }

    @Override // ut5
    public final ce8 d(qt5 qt5Var, mt5 mt5Var) {
        ((zt7) this.b).getClass();
        return new zl2(new tt5(qt5Var, mt5Var), (List) this.c, false, (byte) 29);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // gv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hv4 hv4Var, v13 v13Var) {
        mv4 mv4Var;
        int i;
        Throwable th;
        g9a g9aVar;
        yi4 yi4Var;
        gv4 gv4Var;
        byte b = this.a;
        etc etcVar = etc.a;
        r23 r23Var = r23.a;
        switch (b) {
            case 3:
                if (v13Var instanceof mv4) {
                    mv4Var = (mv4) v13Var;
                    int i2 = mv4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        mv4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = mv4Var.a;
                        i = mv4Var.b;
                        if (i != 0) {
                            blf.b(obj);
                            g9a g9aVar2 = new g9a(hv4Var, mv4Var.getContext());
                            try {
                                xc3 xc3Var = (xc3) this.b;
                                try {
                                    mv4Var.d = this;
                                    mv4Var.e = hv4Var;
                                    mv4Var.f = g9aVar2;
                                    mv4Var.b = 1;
                                    if (xc3Var.invoke(g9aVar2, mv4Var) != r23Var) {
                                        yi4Var = this;
                                        g9aVar = g9aVar2;
                                    }
                                    return r23Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    g9aVar = g9aVar2;
                                    g9aVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    blf.b(obj);
                                    return etcVar;
                                }
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            g9aVar = mv4Var.f;
                            hv4Var = mv4Var.e;
                            yi4Var = mv4Var.d;
                            try {
                                blf.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                g9aVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        g9aVar.releaseIntercepted();
                        gv4Var = (gv4) yi4Var.c;
                        mv4Var.d = null;
                        mv4Var.e = null;
                        mv4Var.f = null;
                        mv4Var.b = 2;
                        if (gv4Var.e(hv4Var, mv4Var) != r23Var) {
                            return etcVar;
                        }
                        return r23Var;
                    }
                }
                mv4Var = new mv4(this, v13Var);
                Object obj2 = mv4Var.a;
                i = mv4Var.b;
                if (i != 0) {
                }
                g9aVar.releaseIntercepted();
                gv4Var = (gv4) yi4Var.c;
                mv4Var.d = null;
                mv4Var.e = null;
                mv4Var.f = null;
                mv4Var.b = 2;
                if (gv4Var.e(hv4Var, mv4Var) != r23Var) {
                }
                return r23Var;
            default:
                Object e = ((at4) this.b).e(new sv4(new cp9(), hv4Var, (zc3) this.c), v13Var);
                return e == r23Var ? e : etcVar;
        }
    }

    @Override // ut5
    public final ce8 g() {
        return new zl2(((zt7) this.b).g(), (List) this.c, false, (byte) 29);
    }

    @Override // nd9
    public final Object get() {
        switch (this.a) {
            case 2:
                Context context = (Context) ((sp4) this.b).b;
                i23 i23Var = (i23) ((sp4) this.c).b;
                context.getClass();
                i23Var.getClass();
                return es4.a(fo2.d, new ef9(new j23((byte) 1), (byte) 4), q2f.a(i23Var), new ds4(context, (byte) 0));
            case 14:
                return new dt7((Context) ((v9) this.b).a, (z63) ((a73) this.c).get());
            case 26:
                tad tadVar = new tad();
                mqf mqfVar = new mqf((byte) 29);
                Object obj = ((ap8) this.b).get();
                nd9 nd9Var = (nd9) this.c;
                return new d9a(tadVar, mqfVar, mc0.f, (lba) obj, nd9Var);
            default:
                return new vra((cbc) ((md9) this.b).get(), (ixc) ((md9) this.c).get());
        }
    }

    @Override // ab5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        d19 d19Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(d7c.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            d19Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, d19Var.f);
        }
    }

    public final void i(int i, int i2, int i3) {
        o21[] o21VarArr = (o21[]) this.b;
        o21 o21Var = new o21();
        o21Var.e = null;
        o21VarArr[i] = o21Var;
        o21Var.c = i2;
        o21Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            o21Var.a = j;
            o21Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        i(i4, i2, i5);
        int i6 = i4 + 1;
        i(i6, i2 + i5, i3 - i5);
        o21 o21Var2 = o21VarArr[i];
        o21 o21Var3 = o21VarArr[i4];
        o21Var3.getClass();
        o21 o21Var4 = o21VarArr[i6];
        o21Var4.getClass();
        o21Var2.getClass();
        o21Var2.a = Math.max(o21Var3.a, o21Var4.a);
        o21VarArr[i].b = Math.min(o21VarArr[i4].b, o21VarArr[i6].b);
    }

    public final void j(o21 o21Var, int i) {
        o21Var.e = Integer.valueOf(i);
        int i2 = o21Var.c;
        long j = i;
        o21Var.a = j;
        o21Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override // er9
    public final void j0() {
        fs8 fs8Var = (fs8) this.c;
        fs8Var.j0.a.a();
        fs8Var.P0.setViewHidden(false);
    }

    public final void k() {
        this.b = null;
        this.c = null;
    }

    public final File n() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((fr4) this.c).d() + ".json";
                    fr4 fr4Var = (fr4) this.c;
                    fr4Var.a();
                    File file = new File(fr4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    fr4 fr4Var2 = (fr4) this.c;
                    fr4Var2.a();
                    File file2 = new File(fr4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final a27 o() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new c27(transportControls) : i >= 24 ? new b27(transportControls) : new a27(transportControls);
    }

    public final boolean p(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            hp9 hp9Var = (hp9) ((HashMap) this.c).get(l);
            z = (hp9Var == null || hp9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void q(cd0 cd0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", cd0Var.a);
            jSONObject.put("Status", k09.F(cd0Var.b));
            jSONObject.put("AuthToken", cd0Var.c);
            jSONObject.put("RefreshToken", cd0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", cd0Var.f);
            jSONObject.put("ExpiresInSecs", cd0Var.e);
            jSONObject.put("FisError", cd0Var.g);
            fr4 fr4Var = (fr4) this.c;
            fr4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", fr4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(n())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final void r(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void s(int i) {
        o21[] o21VarArr = (o21[]) this.b;
        o21 o21Var = o21VarArr[i];
        Integer num = (Integer) o21Var.e;
        if (num != null) {
            int i2 = i << 1;
            j(o21VarArr[i2], num.intValue());
            j(o21VarArr[i2 + 1], ((Integer) o21Var.e).intValue());
            o21Var.e = null;
        }
    }

    public final long t(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return u(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    @Override // er9
    public final void t0() {
        fs8 fs8Var = (fs8) this.c;
        if (fs8Var.w0 != null) {
            fs8Var.o0(null, true);
        }
        fs8Var.P0.setViewHidden(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.FileWriter, java.io.Writer] */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        jf1 jf1Var = (jf1) this.c;
        JSONObject jSONObject = (JSONObject) ((e53) ((ma7) this.b).d).a.submit(new hm(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            eta A2 = ((dv8) jf1Var.d).A2(jSONObject);
            bw6 bw6Var = (bw6) jf1Var.e;
            long j = A2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) bw6Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        zr2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    zr2.b(closeable, "Failed to close settings writer.");
                    jf1.f("Loaded settings: ", jSONObject);
                    String str = ((zta) jf1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) jf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) jf1Var.g).set(A2);
                    ((TaskCompletionSource) ((AtomicReference) jf1Var.h).get()).trySetResult(A2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                zr2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            zr2.b(closeable, "Failed to close settings writer.");
            jf1.f("Loaded settings: ", jSONObject);
            String str2 = ((zta) jf1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) jf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) jf1Var.g).set(A2);
            ((TaskCompletionSource) ((AtomicReference) jf1Var.h).get()).trySetResult(A2);
        }
        return Tasks.forResult(null);
    }

    public final long u(int i, int i2, int i3) {
        o21 o21Var = ((o21[]) this.b)[i];
        if (((Integer) o21Var.e) != null) {
            int i4 = o21Var.c;
            int i5 = o21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = o21Var.c;
        int i7 = o21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return o21Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        s(i);
        int i8 = i << 1;
        return Math.max(u(i8, i2, i3), u(i8 + 1, i2, i3));
    }

    public final long v(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return w(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long w(int i, int i2, int i3) {
        o21 o21Var = ((o21[]) this.b)[i];
        if (((Integer) o21Var.e) != null) {
            int i4 = o21Var.c;
            int i5 = o21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = o21Var.c;
        int i7 = o21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return o21Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        s(i);
        int i8 = i << 1;
        return Math.min(w(i8, i2, i3), w(i8 + 1, i2, i3));
    }

    public final cd0 x() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(n());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = cd0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = k09.G(5)[optInt];
        if (i2 == 0) {
            pod.j("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new cd0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }

    public final void y(t77 t77Var) {
        if (t77Var == null) {
            to6.k("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(t77Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        t77Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(t77Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                v17 v17Var = new v17(t77Var);
                aVar.d.put(t77Var, v17Var);
                t77Var.c = v17Var;
                try {
                    aVar.e.a().F(v17Var);
                    t77Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                t77Var.c = null;
                aVar.c.add(t77Var);
            }
        }
    }

    public final void z() {
        lm2 lm2Var = (lm2) this.b;
        lm2Var.getClass();
        try {
            tdf tdfVar = (tdf) lm2Var.a;
            tdfVar.V(tdfVar.R(), 1);
            ((pc5) this.c).c.remove(lm2Var);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public /* synthetic */ yi4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ yi4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ yi4(byte b, boolean z) {
        this.a = b;
    }

    public yi4(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.c = new HashMap();
                break;
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
        }
    }

    public yi4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new ru(0);
        this.b = executorService;
    }

    public yi4(kcc kccVar) {
        this.a = (byte) 21;
        this.b = kccVar;
        this.c = new yd8();
    }

    public yi4(fr4 fr4Var) {
        this.a = (byte) 19;
        this.c = fr4Var;
    }

    public yi4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 11;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new y17(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        to6.k("sessionToken must not be null");
        throw null;
    }

    public yi4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 20;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }
}
