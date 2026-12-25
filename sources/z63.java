// default package

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.AudioAttributes;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.HttpsURLConnection;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z63 implements md9, ILocationServiceProvider, s26, c25, bo1, rp7 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public z63(tq4 tq4Var, kyc kycVar, nt7 nt7Var) {
        xt7 xt7Var;
        int i;
        int i2;
        this.a = (byte) 28;
        this.d = tq4Var;
        this.b = new ArrayList();
        nt7 nt7Var2 = nt7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            xt7Var = xt7.n;
            if (nt7Var2 == null) {
                break;
            }
            int i5 = nt7Var2.c;
            int i6 = i3 + nt7Var2.d;
            nt7 nt7Var3 = nt7Var2.e;
            int i7 = i4;
            xt7 xt7Var2 = nt7Var2.a;
            boolean z = (xt7Var2 == xt7.h && nt7Var3 == null && i5 != 0) || !(nt7Var3 == null || i5 == nt7Var3.c);
            i = z ? 1 : i7;
            if (nt7Var3 == null || nt7Var3.a != xt7Var2 || z) {
                ((ArrayList) this.b).add(0, new ot7(this, xt7Var2, nt7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new ot7(this, xt7Var, nt7Var2.b, nt7Var2.c, 0));
            }
            i4 = i;
            nt7Var2 = nt7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = tq4Var.a;
        rb4 rb4Var = (rb4) tq4Var.d;
        if (z2) {
            ot7 ot7Var = (ot7) ((ArrayList) this.b).get(0);
            if (ot7Var != null && ot7Var.a != xt7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new ot7(this, xt7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((ot7) ((ArrayList) this.b).get(0)).a == xt7Var ? 1 : 0, new ot7(this, xt7.s, 0, 0, 0));
        }
        int i9 = kycVar.a;
        int i10 = 26;
        int F = k09.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int t = t(kycVar);
        while (i9 < i10 && !ka4.d(t, kyc.c(i9), rb4Var)) {
            i9++;
        }
        while (i9 > i && ka4.d(t, kyc.c(i9 - 1), rb4Var)) {
            i9--;
        }
        this.c = kyc.c(i9);
    }

    public static jg3 j(v57 v57Var) {
        tq4 tq4Var = new tq4((byte) 5);
        tq4Var.d = null;
        Uri uri = v57Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = v57Var.f;
        tq4 tq4Var2 = new tq4();
        tjf.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        tq4Var2.b = tq4Var;
        tq4Var2.c = uri2;
        tq4Var2.a = z;
        tq4Var2.d = new HashMap();
        wtc it = v57Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) tq4Var2.d)) {
                ((HashMap) tq4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = p81.a;
        jxe jxeVar = new jxe();
        UUID uuid = v57Var.a;
        uuid.getClass();
        boolean z2 = v57Var.d;
        boolean z3 = v57Var.e;
        int[] f = hdf.f(v57Var.g);
        int length = f.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = f[i2];
            tjf.f(i3 == 2 || i3 == 1);
        }
        jg3 jg3Var = new jg3(uuid, tq4Var2, hashMap, z2, (int[]) f.clone(), z3, jxeVar);
        byte[] bArr = v57Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        tjf.q(jg3Var.x.isEmpty());
        jg3Var.O = copyOf;
        return jg3Var;
    }

    public static String k(String str, HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return jz6.n(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder y(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            z63 z63Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            z63Var = new z63((byte) 26, z2);
                            z63Var.c = new ArrayList();
                            z63Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && z63Var != null) {
                                z3 = true;
                            }
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(z2 ? 1 : 0, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        String[] strArr = indexOf >= 0 ? new String[]{readLine.substring(z2 ? 1 : 0, indexOf), readLine.substring(indexOf + 1).trim()} : new String[]{readLine.trim()};
                        if (strArr.length < 2 || z63Var == null) {
                            z = z2 ? 1 : 0;
                        } else if (strArr[z2 ? 1 : 0].startsWith("ORG")) {
                            String[] split = strArr[z2 ? 1 : 0].split(";");
                            int length = split.length;
                            int i = z2 ? 1 : 0;
                            String str3 = null;
                            String str4 = null;
                            ?? r2 = z2;
                            while (i < length) {
                                String[] split2 = split[i].split("=");
                                sb = null;
                                try {
                                    if (split2.length != 2) {
                                        c = r2;
                                    } else {
                                        c = r2;
                                        if (split2[r2].equals("CHARSET")) {
                                            str4 = split2[1];
                                        } else if (split2[c].equals("ENCODING")) {
                                            str3 = split2[1];
                                        }
                                    }
                                    i++;
                                    r2 = c;
                                } catch (Throwable unused) {
                                    return sb;
                                }
                            }
                            z = r2;
                            z63Var.b = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = cn.I(cn.k1((String) z63Var.b))) != null && I.length != 0) {
                                z63Var.b = new String(I, str4);
                            }
                            z63Var.b = ((String) z63Var.b).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) z63Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) z63Var.c).add(str5);
                                        z = r17;
                                    }
                                }
                            }
                        }
                        z2 = z;
                    }
                }
                return sb;
            }
            int i2 = z2 ? 1 : 0;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) z63Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) z63Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(an8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) z63Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(an8.g().f((String) ((ArrayList) z63Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) z63Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) z63Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void A(nd0 nd0Var, int i, boolean z) {
        char c;
        fd0 fd0Var = (fd0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = nd0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        v29 v29Var = nd0Var.c;
        adler32.update(allocate.putInt(w29.a(v29Var)).array());
        byte[] bArr = nd0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        wff.a(nd0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((d9a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(w29.a(v29Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(fd0Var.a(v29Var, longValue, i));
            Set set = ((gd0) fd0Var.b.get(v29Var)).c;
            Long l = valueOf;
            if (set.contains(iba.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(iba.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(iba.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", w29.a(v29Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(fd0Var.a(v29Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = nd0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = wff.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void B() {
        ((wh3) this.d).c.E();
    }

    @Override // rp7
    public final void a() {
        ((bt1) this.b).c(false);
        ((e) this.c).presentFragment(new wx1((Bundle) this.d));
    }

    @Override // s26
    public final Uri b() {
        return (Uri) this.b;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(xv5 xv5Var, my2 my2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((lc5) xv5Var).a);
        fj4 fj4Var = (fj4) this.c;
        uq6 uq6Var = new uq6(arrayList, false, false);
        fj4Var.getClass();
        z2c b = a3c.b();
        b.a = new awd((Object) uq6Var, (byte) 3);
        b.d = (char) 2426;
        fj4Var.e(0, b.a()).addOnCompleteListener(new hc5(my2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // s26
    public final Uri d() {
        return (Uri) this.d;
    }

    @Override // s26
    public final Object e() {
        return null;
    }

    @Override // rp7
    public final void f(boolean z) {
        ((bt1) this.b).c(false);
        ((e) this.c).presentFragment(new wx1((Bundle) this.d));
    }

    @Override // c25
    public final void g(Throwable th) {
        lb7 lb7Var = (lb7) this.d;
        ru ruVar = lb7Var.h;
        mb7 mb7Var = (mb7) this.b;
        lb7Var.i.remove(mb7Var);
    }

    @Override // nd9
    public final Object get() {
        Context context = (Context) ((sp4) this.b).b;
        i23 i23Var = (i23) ((sp4) this.c).b;
        lra lraVar = (lra) ((md9) this.d).get();
        context.getClass();
        i23Var.getClass();
        lraVar.getClass();
        byte b = 4;
        return es4.a(lraVar, new ef9(new z1(lraVar, b), b), q2f.a(i23Var), new ds4(context, (byte) 1));
    }

    @Override // s26
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(my2 my2Var) {
        fj4 fj4Var = (fj4) this.b;
        fj4Var.getClass();
        z2c b = a3c.b();
        b.a = ntf.f;
        b.d = (char) 2414;
        fj4Var.e(0, b.a()).addOnCompleteListener(new hc5(my2Var, (byte) 0));
    }

    public final void i() {
        ma7 ma7Var = (ma7) this.b;
        if (ma7Var != null) {
            int i = ((sb5) this.d).n.d;
            z97 z97Var = (z97) ma7Var.b;
            z97Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            z97Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        bq bqVar = tq6.a;
        bq bqVar2 = fj4.r;
        xb5 xb5Var = xb5.c;
        xp xpVar = yp.g;
        this.b = new fj4(context, bqVar2, xpVar, xb5Var);
        this.c = new fj4(context, bqVar2, xpVar, xb5Var);
    }

    public final void l(Canvas canvas, RectF rectF, int i, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        Matrix matrix = (Matrix) this.d;
        if (f <= 0.0f) {
            return;
        }
        if (((LinearGradient) this.c) == null) {
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-65536, 16711680}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader((LinearGradient) this.c);
        matrix.reset();
        if (i == 0) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(-90.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 1) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 2) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(90.0f);
            matrix.postTranslate(rectF.right, rectF.top);
        } else if (i == 3) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postScale(1.0f, -1.0f);
            matrix.postTranslate(rectF.left, rectF.bottom);
        }
        ((LinearGradient) this.c).setLocalMatrix(matrix);
        paintArr[i].setAlpha((int) (255.0f * f));
        canvas.drawRect(rectF, paintArr[i]);
    }

    public final void m(zp9 zp9Var, s95 s95Var) {
        float[] fArr;
        z63 z63Var = this;
        zp9 zp9Var2 = zp9Var;
        kc0 kc0Var = (kc0) z63Var.c;
        float[] fArr2 = (float[]) kc0Var.h;
        float[] fArr3 = (float[]) kc0Var.g;
        float[] fArr4 = (float[]) kc0Var.d;
        float[] fArr5 = (float[]) kc0Var.e;
        float[] fArr6 = (float[]) kc0Var.a;
        float[] fArr7 = (float[]) kc0Var.b;
        float[] fArr8 = (float[]) kc0Var.f;
        float[] fArr9 = (float[]) kc0Var.c;
        float[] fArr10 = (float[]) kc0Var.i;
        if (((bh0) z63Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                bh0 bh0Var = new bh0((Context) z63Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                z63Var.d = bh0Var;
                bh0Var.f("aFramePosition", i1e.r());
                ((bh0) z63Var.d).h("uTexTransformationMatrix", i1e.g());
            } catch (IOException e) {
                throw new jzc(e);
            }
        }
        int i = s95Var.b;
        int i2 = s95Var.d;
        int i3 = s95Var.c;
        i1e.n(i, i3, i2);
        kc0Var.j = new e5b(i3, i2);
        i1e.f();
        bh0 bh0Var2 = (bh0) z63Var.d;
        bh0Var2.getClass();
        GLES20.glUseProgram(bh0Var2.a);
        i1e.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        i1e.d();
        int i5 = zp9Var2.d - 1;
        while (i5 >= 0) {
            j95 j95Var = (j95) zp9Var2.get(i5);
            bh0 bh0Var3 = (bh0) z63Var.d;
            bh0Var3.getClass();
            s95 s95Var2 = j95Var.a;
            int i6 = i4;
            bh0Var3.j(s95Var2.a, 0, "uTexSampler");
            e5b e5bVar = new e5b(s95Var2.c, s95Var2.d);
            android.opengl.Matrix.setIdentityM(fArr7, 0);
            android.opengl.Matrix.setIdentityM(fArr6, 0);
            android.opengl.Matrix.setIdentityM(fArr5, 0);
            android.opengl.Matrix.setIdentityM(fArr9, 0);
            android.opengl.Matrix.setIdentityM(fArr4, 0);
            android.opengl.Matrix.setIdentityM(fArr8, 0);
            android.opengl.Matrix.setIdentityM(fArr3, 0);
            android.opengl.Matrix.setIdentityM(fArr2, 0);
            float[] fArr11 = fArr;
            android.opengl.Matrix.setIdentityM(fArr11, 0);
            Pair pair = ga8.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((e5b) kc0Var.j).getClass();
            float f = e5bVar.a;
            e5b e5bVar2 = (e5b) kc0Var.j;
            float f2 = e5bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / e5bVar2.a, f2 / e5bVar2.b, 1.0f);
            Pair pair2 = ga8.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = ga8.B;
            android.opengl.Matrix.translateM(fArr5, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            android.opengl.Matrix.rotateM(fArr8, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            float[] fArr13 = fArr8;
            android.opengl.Matrix.scaleM(fArr3, 0, f2 / f, 1.0f, 1.0f);
            android.opengl.Matrix.invertM(fArr2, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr12, 0);
            float[] fArr14 = fArr7;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr14, 0);
            float[] fArr15 = fArr9;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            float[] fArr16 = fArr5;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr16, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr4, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr13, 0);
            fArr8 = fArr13;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr2, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            bh0Var3.h("uTransformationMatrix", fArr11);
            bh0Var3.g("uAlphaScale", 1.0f);
            bh0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            i1e.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            z63Var = this;
            zp9Var2 = zp9Var;
        }
        GLES20.glDisable(i4);
        i1e.d();
    }

    public final wu5 n() {
        HttpsURLConnection httpsURLConnection;
        ma7.r();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String k = k((String) this.b, (HashMap) this.c);
            String concat = "GET Request URL: ".concat(k);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(k).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[TLObject.FLAG_13];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new wu5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String o() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final xv5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(v28.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        lc5 lc5Var = new lc5();
        lc5Var.a = locationRequest;
        return lc5Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final yv5 onCreateLocationServicesAPI(Context context, uv5 uv5Var, final vv5 vv5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ru ruVar = new ru(0);
        ru ruVar2 = new ru(0);
        Object obj = zb5.d;
        k46 k46Var = ytd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        bq bqVar = tq6.a;
        rjf.i(bqVar, "Api must not be null");
        yv5 yv5Var = null;
        ruVar2.put(bqVar, null);
        switch (bqVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new jc5(uv5Var));
        arrayList2.add(new cc5() { // from class: gc5
            @Override // cc5
            public final void onConnectionFailed(tx2 tx2Var) {
                pq6 pq6Var = (pq6) vv5.this;
                if (pq6Var.P) {
                    return;
                }
                pq6Var.O = Boolean.FALSE;
                if (pq6Var.H) {
                    pq6Var.H = false;
                    pq6Var.p();
                }
            }
        });
        boolean z = true;
        rjf.a("must call addApi() to add at least one API", !ruVar2.isEmpty());
        v2b v2bVar = v2b.a;
        bq bqVar2 = ytd.b;
        if (ruVar2.containsKey(bqVar2)) {
            v2bVar = (v2b) ruVar2.get(bqVar2);
        }
        yl4 yl4Var = new yl4(hashSet, ruVar, packageName, name, v2bVar);
        Map map = (Map) yl4Var.d;
        ru ruVar3 = new ru(0);
        ru ruVar4 = new ru(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((pu) ruVar2.keySet()).iterator();
        bq bqVar3 = null;
        while (true) {
            ou ouVar = (ou) it;
            if (!ouVar.hasNext()) {
                yl4 yl4Var2 = yl4Var;
                ru ruVar5 = ruVar3;
                ru ruVar6 = ruVar4;
                ArrayList arrayList4 = arrayList3;
                yv5 yv5Var2 = yv5Var;
                Looper looper = mainLooper;
                if (bqVar3 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = bqVar3.c;
                    if (!equals) {
                        qac.g(jz6.n("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return yv5Var2;
                    }
                }
                xsd xsdVar = new xsd(context2, new ReentrantLock(), looper, yl4Var2, ruVar5, arrayList, arrayList2, ruVar6, xsd.g(ruVar6.values(), true), arrayList4);
                Set set = dc5.a;
                synchronized (set) {
                    set.add(xsdVar);
                }
                kc5 kc5Var = new kc5();
                kc5Var.a = xsdVar;
                return kc5Var;
            }
            yv5 yv5Var3 = yv5Var;
            bq bqVar4 = (bq) ouVar.next();
            Object obj2 = ruVar2.get(bqVar4);
            boolean z2 = map.get(bqVar4) != null ? z : false;
            ruVar3.put(bqVar4, Boolean.valueOf(z2));
            ru ruVar7 = ruVar4;
            Looper looper2 = mainLooper;
            tud tudVar = new tud(bqVar4, z2);
            arrayList3.add(tudVar);
            ArrayList arrayList5 = arrayList3;
            Map map2 = map;
            yl4 yl4Var3 = yl4Var;
            ru ruVar8 = ruVar2;
            ru ruVar9 = ruVar3;
            vb5 a = bqVar4.a.a(context2, looper2, yl4Var3, obj2, tudVar, tudVar);
            ruVar7.put(bqVar4.b, a);
            vb5 vb5Var = a;
            vb5Var.getClass();
            if (!(vb5Var instanceof nvd)) {
                yv5Var = yv5Var3;
                mainLooper = looper2;
                yl4Var = yl4Var3;
                ruVar4 = ruVar7;
                map = map2;
                ruVar3 = ruVar9;
                ruVar2 = ruVar8;
                arrayList3 = arrayList5;
                z = true;
            } else {
                if (bqVar3 != null) {
                    String str2 = bqVar4.c;
                    String str3 = bqVar3.c;
                    qac.g(jz6.p(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return yv5Var3;
                }
                mainLooper = looper2;
                yl4Var = yl4Var3;
                ruVar4 = ruVar7;
                bqVar3 = bqVar4;
                map = map2;
                ruVar3 = ruVar9;
                ruVar2 = ruVar8;
                arrayList3 = arrayList5;
                z = true;
                yv5Var = yv5Var3;
            }
        }
    }

    @Override // c25
    public final void onSuccess(Object obj) {
        q97 q97Var = (q97) obj;
        List list = (List) ((lb7) this.d).i.remove((mb7) this.b);
        if (((lb7) this.d).j.i() || q97Var == null) {
            return;
        }
        ma7 ma7Var = ((lb7) this.d).g;
        s97 s97Var = (s97) this.c;
        ma7Var.e(s97Var.a, s97Var, q97Var.a, q97Var.b);
        ta7 ta7Var = ((lb7) this.d).j;
        s97 s97Var2 = (s97) this.c;
        if (!ta7Var.x || !ta7.j(s97Var2)) {
            ta7Var.e.getClass();
        }
        lb7 lb7Var = (lb7) this.d;
        c1 c1Var = lb7Var.m;
        s97 s97Var3 = (s97) this.c;
        long j = lb7Var.t;
        c1Var.removeMessages(1001, s97Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, s97Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((kb7) it.next()).a((s97) this.c);
                } catch (RemoteException e) {
                    b2e.h("MediaSessionLegacyStub", "Exception in " + ((s97) this.c), e);
                }
            }
        }
    }

    public final nv5 p(ov5 ov5Var) {
        InputStream inputStream;
        int i = ov5Var.c;
        InputStream inputStream2 = (hj9) this.b;
        if (ov5Var.d) {
            mo4 mo4Var = (mo4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((j81) mo4Var.b).read(bArr, i2, i - i2);
                if (read <= 0) {
                    throw new EOFException();
                }
                i2 += read;
            }
            int i3 = 0;
            boolean z = false;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                if (!z || b != 0) {
                    bArr[i3] = b;
                    i3++;
                }
                z = b == -1;
            }
            inputStream2 = new ByteArrayInputStream(bArr, 0, i3);
            i = i3;
        }
        if (ov5Var.f) {
            throw new lv5("Frame encryption is not supported");
        }
        if (ov5Var.e) {
            i = ov5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new nv5(inputStream, ov5Var.b, i, (qv5) this.c, ov5Var);
    }

    public final jy3 q(d67 d67Var) {
        jg3 jg3Var;
        d67Var.b.getClass();
        v57 v57Var = d67Var.b.c;
        if (v57Var == null) {
            return jy3.u;
        }
        synchronized (this.b) {
            if (!v57Var.equals((v57) this.c)) {
                this.c = v57Var;
                this.d = j(v57Var);
            }
            jg3Var = (jg3) this.d;
            jg3Var.getClass();
        }
        return jg3Var;
    }

    public final ByteBuffer r() {
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap == null) {
            return (ByteBuffer) this.c;
        }
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = ((Bitmap) this.d).getHeight();
        int i = width * height;
        ((Bitmap) this.d).getPixels(new int[i], 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((Color.blue(r1[i2]) * 0.114f) + (Color.green(r1[i2]) * 0.587f) + (Color.red(r1[i2]) * 0.299f));
        }
        return ByteBuffer.wrap(bArr);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(wv5 wv5Var) {
        ic5 ic5Var = (ic5) ((HashMap) this.d).remove(wv5Var);
        if (ic5Var != null) {
            fj4 fj4Var = (fj4) this.b;
            fj4Var.getClass();
            String simpleName = ic5.class.getSimpleName();
            rjf.g(simpleName, "Listener type must not be empty");
            fj4Var.c(new cl6(ic5Var, simpleName), 2418).continueWith(hv3.c, mqf.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(xv5 xv5Var, wv5 wv5Var) {
        ic5 ic5Var = (ic5) ((HashMap) this.d).remove(wv5Var);
        if (ic5Var != null) {
            fj4 fj4Var = (fj4) this.b;
            fj4Var.getClass();
            String simpleName = ic5.class.getSimpleName();
            rjf.g(simpleName, "Listener type must not be empty");
            fj4Var.c(new cl6(ic5Var, simpleName), 2418).continueWith(hv3.c, mqf.f);
        }
        ic5 ic5Var2 = new ic5(wv5Var);
        ((HashMap) this.d).put(wv5Var, ic5Var2);
        ((fj4) this.b).j(((lc5) xv5Var).a, ic5Var2, Looper.getMainLooper());
    }

    public final Paint s(float f, int i) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader(null);
        paintArr[i].setColor(-65536);
        paintArr[i].setAlpha((int) (f * 255.0f));
        return paintArr[i];
    }

    public final int t(kyc kycVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ot7 ot7Var = (ot7) obj;
            int i3 = ot7Var.d;
            xt7 xt7Var = ot7Var.a;
            int a = xt7Var.a(kycVar);
            int i4 = a + 4;
            int ordinal = xt7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += ot7Var.a() << 3;
                } else if (ordinal == 5) {
                    i4 = a + 12;
                } else if (ordinal == 6) {
                    i4 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + i4;
                int i6 = i3 % 3;
                i4 = i5 + (i6 != 1 ? i6 == 2 ? 7 : 0 : 4);
            }
            i += i4;
        }
        return i;
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 5:
                return ((dt3) this.b).a + ":" + ((String) this.c);
            case 16:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                hj9 hj9Var = (hj9) this.b;
                sb.append(hj9Var.b);
                sb.append(", ");
                sb.append(hj9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 19:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((xm2) this.d) + ')';
            case 28:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                ot7 ot7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ot7 ot7Var2 = (ot7) obj;
                    if (ot7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(ot7Var2.toString());
                    ot7Var = ot7Var2;
                }
                return sb2.toString();
            case 29:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                yi4 yi4Var = (yi4) this.c;
                String str = "";
                while (true) {
                    yi4Var = (yi4) yi4Var.c;
                    if (yi4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = yi4Var.b;
                    sb3.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb3.append(obj2);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj2});
                        sb3.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    str = ", ";
                }
                break;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u() {
        qy5 qy5Var;
        if (((jo4) this.d).H0("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.c;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            return false;
                        }
                    }
                }
            }
        }
        String L0 = ((jo4) this.d).L0("gcm.n.image");
        if (!TextUtils.isEmpty(L0)) {
            try {
                qy5Var = new qy5(new URL(L0));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + L0);
            }
            if (qy5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                qy5Var.b = executorService.submit(new af5(qy5Var, taskCompletionSource, (byte) 15));
                qy5Var.c = taskCompletionSource.getTask();
            }
            la7 a = wr2.a((FirebaseMessagingService) this.c, (jo4) this.d);
            i38 i38Var = (i38) a.b;
            if (qy5Var != null) {
                try {
                    Task task = qy5Var.c;
                    rjf.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    i38Var.g(bitmap);
                    c38 c38Var = new c38();
                    c38Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    c38Var.f = null;
                    c38Var.g = true;
                    i38Var.i(c38Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    qy5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    qy5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((i38) a.b).b());
            return true;
        }
        qy5Var = null;
        if (qy5Var != null) {
        }
        la7 a2 = wr2.a((FirebaseMessagingService) this.c, (jo4) this.d);
        i38 i38Var2 = (i38) a2.b;
        if (qy5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((i38) a2.b).b());
        return true;
    }

    public final boolean v() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (((String) this.d) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.d = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.b).readLine();
                this.d = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.d = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    public final void w(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String x() {
        if (!v()) {
            bf5.n();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void z(il ilVar) {
        jw8 jw8Var = (jw8) ((HashMap) this.b).remove(ilVar);
        jw8Var.getClass();
        vh3 vh3Var = (vh3) ((wh3) this.d).p.get(jw8Var);
        if (vh3Var != null) {
            synchronized (vh3Var) {
                vh3Var.d--;
            }
        }
    }

    @Override // s26
    public final void c() {
    }

    @Override // s26
    public final void h() {
    }

    public /* synthetic */ z63(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public z63(InputStream inputStream, long j, int i, qv5 qv5Var) {
        this.a = (byte) 16;
        hj9 hj9Var = new hj9(inputStream, j, i);
        this.b = hj9Var;
        this.d = new mo4((Object) hj9Var, (byte) 9);
        this.c = qv5Var;
    }

    public z63(String str, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public z63(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new lf0();
                this.c = null;
                this.d = null;
                break;
            case 12:
                this.d = new HashMap();
                break;
            case 13:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 19:
                this.b = "    ";
                this.c = TeXSymbolParser.TYPE_ATTR;
                this.d = xm2.a;
                break;
            default:
                this.b = new Object();
                break;
        }
    }

    public z63(Context context) {
        this.a = (byte) 2;
        this.b = context;
        kc0 kc0Var = new kc0();
        kc0Var.b = i1e.g();
        kc0Var.a = i1e.g();
        kc0Var.e = i1e.g();
        kc0Var.f = i1e.g();
        kc0Var.c = i1e.g();
        kc0Var.d = i1e.g();
        kc0Var.g = i1e.g();
        kc0Var.h = i1e.g();
        kc0Var.i = i1e.g();
        this.c = kc0Var;
    }

    public z63(FirebaseMessagingService firebaseMessagingService, jo4 jo4Var, ExecutorService executorService) {
        this.a = (byte) 6;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = jo4Var;
    }

    public z63(Runnable runnable) {
        this.a = (byte) 24;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public z63(String str) {
        this.a = (byte) 29;
        yi4 yi4Var = new yi4((byte) 15, false);
        this.c = yi4Var;
        this.d = yi4Var;
        this.b = str;
    }

    public z63(h50[] h50VarArr) {
        this.a = (byte) 1;
        b3b b3bVar = new b3b();
        b3bVar.m = 0;
        b3bVar.o = 0;
        b3bVar.p = 0;
        byte[] bArr = swc.b;
        b3bVar.n = bArr;
        b3bVar.q = bArr;
        s6b s6bVar = new s6b(false);
        h50[] h50VarArr2 = new h50[h50VarArr.length + 2];
        this.b = h50VarArr2;
        System.arraycopy(h50VarArr, 0, h50VarArr2, 0, h50VarArr.length);
        this.c = b3bVar;
        this.d = s6bVar;
        h50VarArr2[h50VarArr.length] = b3bVar;
        h50VarArr2[h50VarArr.length + 1] = s6bVar;
    }

    public z63(Signature signature) {
        this.a = (byte) 7;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public z63(Cipher cipher) {
        this.a = (byte) 7;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public z63(Mac mac) {
        this.a = (byte) 7;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ z63(byte b, boolean z) {
        this.a = b;
    }

    public z63(wg7 wg7Var, TextPaint textPaint, wo0 wo0Var) {
        this.a = (byte) 25;
        this.d = wg7Var;
        this.b = textPaint;
        this.c = wo0Var;
    }

    public z63(wh3 wh3Var, jw8 jw8Var) {
        this.a = (byte) 4;
        this.d = wh3Var;
        this.b = new HashMap();
        this.c = jw8Var;
    }

    public z63(lb7 lb7Var, mb7 mb7Var, ib7 ib7Var, s97 s97Var) {
        this.a = (byte) 23;
        this.d = lb7Var;
        this.b = mb7Var;
        this.c = s97Var;
    }

    public z63(sb5 sb5Var, ma7 ma7Var) {
        this.a = (byte) 11;
        this.d = sb5Var;
        this.b = ma7Var;
    }

    public z63(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 14;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
