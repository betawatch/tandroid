// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class xs9 implements xu9, d29, c29, fdb, dkb, OnCompleteListener, bf9 {
    public static xs9 e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public xs9(ArrayList arrayList) {
        this.a = (byte) 18;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            c6d c6dVar = (c6d) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = c6dVar.b;
            jArr[i2 + 1] = c6dVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static xs9 b(View view) {
        return new xs9(view);
    }

    public static Object i(Task task) {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e3);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static Object[] k(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        hob hobVar = vob.U;
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, i + 1);
        for (int i3 = 0; i3 < length; i3++) {
            objArr2[iArr[i3]] = objArr[i3];
        }
        return objArr2;
    }

    public static xs9 l(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        xs9 xs9Var = new xs9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) xs9Var.c)) {
            ((ArrayDeque) xs9Var.c).clear();
            String string = ((SharedPreferences) xs9Var.b).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return xs9Var;
            }
            String[] split = string.split(",", -1);
            if (split.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) xs9Var.c).add(str);
                }
            }
            return xs9Var;
        }
    }

    public static boolean u() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public static xs9 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new xs9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final void A(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void B(Object obj, String str) {
        xs9 xs9Var = new xs9((byte) 25, false);
        ((xs9) this.d).d = xs9Var;
        this.d = xs9Var;
        xs9Var.c = obj;
        xs9Var.b = str;
    }

    @Override // dkb
    public final int a(long j) {
        long[] jArr = (long[]) this.d;
        int b = gic.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        kqd kqdVar = (kqd) this.b;
        String str = (String) this.c;
        b66 b66Var = (b66) this.d;
        ssf ssfVar = (ssf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        u2f.j("Not connected to device", kqdVar.G == 2);
        hid hidVar = (hid) ssfVar.k();
        Parcel R = hidVar.R();
        R.writeString(str);
        srd.c(R, b66Var);
        hidVar.W(R, 13);
        synchronized (kqdVar.s) {
            if (kqdVar.p != null) {
                kqdVar.i(2477);
            }
            kqdVar.p = taskCompletionSource;
        }
    }

    @Override // fdb
    public final void c(ArrayList arrayList) {
        mlc mlcVar = (mlc) this.d;
        if (mlcVar.b == ((kdb) this.c)) {
            mlcVar.g = arrayList;
        }
    }

    @Override // dkb
    public final long d(int i) {
        long[] jArr = (long[]) this.d;
        v2f.f(i >= 0);
        v2f.f(i < jArr.length);
        return jArr[i];
    }

    @Override // fdb
    public final void e(long j, long j2, boolean z) {
        ((gd1) this.b).h(j, j2, z);
    }

    @Override // dkb
    public final List f(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                c6d c6dVar = (c6d) list.get(i);
                l63 l63Var = c6dVar.a;
                if (l63Var.e == -3.4028235E38f) {
                    arrayList2.add(c6dVar);
                } else {
                    arrayList.add(l63Var);
                }
            }
        }
        Collections.sort(arrayList2, new xsa((byte) 17));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            l63 l63Var2 = ((c6d) arrayList2.get(i3)).a;
            arrayList.add(new l63(l63Var2.a, l63Var2.b, l63Var2.c, l63Var2.d, (-1) - i3, 1, l63Var2.g, l63Var2.h, l63Var2.i, l63Var2.n, l63Var2.o, l63Var2.j, l63Var2.k, l63Var2.l, l63Var2.m, l63Var2.p, l63Var2.q, l63Var2.r));
        }
        return arrayList;
    }

    @Override // dkb
    public final int g() {
        return ((long[]) this.d).length;
    }

    @Override // d29
    public final Object get() {
        switch (this.a) {
            case 3:
                return new no3(((nz3) this.b).b, ((d29) this.c).get(), ((qdf) this.d).get(), (byte) 13);
            case 4:
                return new jha((jz2) ((iu5) this.b).a, (oxb) ((c29) this.c).get(), (n93) ((c29) this.d).get());
            default:
                return new fbc(new khe(), new qdf((byte) 28), (qe3) ((rn2) this.b).get(), (ya0) ((n3c) this.c).get(), (gea) ((c5d) this.d).get());
        }
    }

    @Override // fdb
    public final void h() {
        mlc mlcVar = (mlc) this.d;
        if (mlcVar.b != ((kdb) this.c)) {
            return;
        }
        mlcVar.c();
        mlcVar.a.a();
    }

    public final String j(int i, long j, long j2, String str) {
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.b;
            if (i2 >= size) {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
            sb.append((String) arrayList3.get(i2));
            if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
            }
            i2++;
        }
    }

    @Override // xu9
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    public final ColorStateList n(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (e2 = ds.e((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : e2;
    }

    public final Drawable o(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : vxd.a((Context) this.b, resourceId);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        dv9 dv9Var = (dv9) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        kra kraVar = dv9Var.a;
        synchronized (kraVar) {
            kraVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final Drawable p(int i) {
        int resourceId;
        Drawable f;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        rp a = rp.a();
        Context context = (Context) this.b;
        synchronized (a) {
            f = a.a.f(resourceId, context, true);
        }
        return f;
    }

    public final Typeface q(int i, int i2, uq uqVar) {
        uq uqVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.d;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.d = typedValue;
            }
            Context context = (Context) this.b;
            ThreadLocal threadLocal = ij9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    uqVar.e();
                    return null;
                }
                int i3 = typedValue.assetCookie;
                jm6 jm6Var = rdc.b;
                Typeface typeface = (Typeface) jm6Var.a(rdc.b(resources, resourceId, charSequence2, i3, i2));
                byte b = 22;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new r49(uqVar, typeface, b));
                    return typeface;
                }
                try {
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        uqVar2 = uqVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = rdc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                jm6Var.b(rdc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new r49(uqVar2, d, b));
                            } else {
                                uqVar2.e();
                            }
                            return d;
                        } catch (IOException e2) {
                            e = e2;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            uqVar2.e();
                            return null;
                        } catch (XmlPullParserException e3) {
                            e = e3;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            uqVar2.e();
                            return null;
                        }
                    }
                    tq4 a = vte.a(resources.getXml(resourceId), resources);
                    if (a != null) {
                        try {
                            return rdc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, uqVar);
                        } catch (IOException e4) {
                            e = e4;
                            uqVar2 = uqVar;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            uqVar2.e();
                            return null;
                        } catch (XmlPullParserException e5) {
                            e = e5;
                            uqVar2 = uqVar;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            uqVar2.e();
                            return null;
                        }
                    }
                    try {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        uqVar.e();
                        return null;
                    } catch (IOException e6) {
                        iOException = e6;
                        uqVar2 = uqVar;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                        uqVar2.e();
                        return null;
                    } catch (XmlPullParserException e7) {
                        xmlPullParserException = e7;
                        uqVar2 = uqVar;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                        uqVar2.e();
                        return null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    uqVar2 = uqVar;
                } catch (XmlPullParserException e9) {
                    e = e9;
                    uqVar2 = uqVar;
                }
            }
        }
        return null;
    }

    @Override // xu9
    public final void r(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    public final void s(i45 i45Var) {
        try {
            r7f r7fVar = (r7f) this.c;
            bgd bgdVar = new bgd(i45Var);
            Parcel R = r7fVar.R();
            bsd.c(R, bgdVar);
            r7fVar.V(R, 9);
        } catch (RemoteException e2) {
            g7d.k(e2);
        }
    }

    public final onc t(zj2 zj2Var, String str) {
        boolean isInstance;
        onc f;
        rnc rncVar = (rnc) this.c;
        snc sncVar = (snc) this.b;
        sncVar.getClass();
        LinkedHashMap linkedHashMap = sncVar.a;
        onc oncVar = (onc) linkedHashMap.get(str);
        Class cls = zj2Var.a;
        cls.getClass();
        Map map = zj2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = qdc.b(num.intValue(), oncVar);
        } else {
            if (cls.isPrimitive()) {
                cls = jxe.a(be9.a(cls));
            }
            isInstance = cls.isInstance(oncVar);
        }
        if (isInstance) {
            if (rncVar instanceof fz9) {
                fz9 fz9Var = (fz9) rncVar;
                oncVar.getClass();
                w66 w66Var = fz9Var.d;
                if (w66Var != null) {
                    ap apVar = fz9Var.e;
                    apVar.getClass();
                    zye.a(oncVar, apVar, w66Var);
                }
            }
            oncVar.getClass();
            return oncVar;
        }
        pn7 pn7Var = new pn7((b43) this.d);
        ((LinkedHashMap) pn7Var.a).put(qaf.e, str);
        try {
            f = rncVar.f(zj2Var, pn7Var);
        } catch (Error unused) {
            f = rncVar.f(zj2Var, z33.b);
        }
        f.getClass();
        onc oncVar2 = (onc) linkedHashMap.put(str, f);
        if (oncVar2 != null) {
            oncVar2.a();
        }
        return f;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 23:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                ipb ipbVar = (ipb) this.c;
                while (true) {
                    ipbVar = (ipb) ipbVar.c;
                    if (ipbVar == null) {
                        sb.append('}');
                        return sb.toString();
                    }
                    Object obj = ipbVar.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r4.length() - 1);
                    }
                    str = ", ";
                }
                break;
            case 26:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                xs9 xs9Var = (xs9) ((xs9) this.c).d;
                while (xs9Var != null) {
                    Object obj2 = xs9Var.c;
                    sb2.append(str);
                    String str2 = (String) xs9Var.b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r4.length() - 1);
                    }
                    xs9Var = (xs9) xs9Var.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final String w() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    /* JADX WARN: Finally extract failed */
    public final void x(String str, String str2, String str3, String str4) {
        bl4 bl4Var = (bl4) this.c;
        if (str2 == null || str3 == null) {
            xt3.e("FIS auth token or FIS ID is empty");
            return;
        }
        bl4Var.a();
        ql4 ql4Var = bl4Var.c;
        String str5 = ql4Var.h;
        bl4Var.a();
        String str6 = ql4Var.a;
        if (str5 == null) {
            xt3.e("Project ID or API Key is missing");
            return;
        }
        URL url = new URL(my6.o(str, ":", str4, ttb.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
        if (u()) {
            StringBuilder l = ttb.l("Topic ", str4, " for: ", str, " with url: ");
            l.append(url);
            Log.d("FirebaseMessaging", l.toString());
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("x-goog-api-key", str6);
        httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        httpURLConnection.setDoOutput(false);
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused2) {
                }
                httpURLConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    if (u()) {
                        Log.d("FirebaseMessaging", z00.j("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (u()) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    xt3.e(ig4.q("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode >= 500) {
                    xt3.e("INTERNAL_SERVER_ERROR");
                    return;
                }
                throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
            } catch (IOException e2) {
                throw new IOException("SERVICE_NOT_AVAILABLE", e2);
            }
        } catch (Throwable th) {
            try {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (inputStream2 != null) {
                    inputStream2.close();
                }
            } catch (IOException unused3) {
            }
            try {
                InputStream errorStream2 = httpURLConnection.getErrorStream();
                if (errorStream2 != null) {
                    errorStream2.close();
                }
            } catch (IOException unused4) {
            }
            httpURLConnection.disconnect();
            throw th;
        }
    }

    public final void y() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean z(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new eoa((Object) this, (byte) 2));
            }
        }
        return remove;
    }

    public /* synthetic */ xs9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public xs9(eu euVar, r7f r7fVar) {
        this.a = (byte) 20;
        this.c = r7fVar;
        u2f.h(euVar);
        this.b = euVar;
    }

    public xs9(ef9 ef9Var) {
        this.a = (byte) 24;
        this.d = ef9Var;
        this.c = new AtomicLong((qe1.b.nextLong() & 65535) * 10000);
    }

    public xs9(String str, byte b) {
        this.a = b;
        boolean z = false;
        switch (b) {
            case 26:
                xs9 xs9Var = new xs9((byte) 25, z);
                this.c = xs9Var;
                this.d = xs9Var;
                this.b = str;
                break;
            default:
                ipb ipbVar = new ipb((byte) 12, z);
                this.c = ipbVar;
                this.d = ipbVar;
                this.b = str;
                break;
        }
    }

    public xs9(snc sncVar, rnc rncVar, b43 b43Var) {
        this.a = (byte) 15;
        sncVar.getClass();
        rncVar.getClass();
        b43Var.getClass();
        this.b = sncVar;
        this.c = rncVar;
        this.d = b43Var;
    }

    public xs9(String str, Boolean bool, zd1 zd1Var, String str2) {
        this.a = (byte) 8;
        this.b = str;
        this.c = str2;
        this.d = zd1Var;
    }

    public /* synthetic */ xs9(byte b, boolean z) {
        this.a = b;
    }

    public xs9(View view) {
        this.a = (byte) 13;
        this.d = view;
        bkc bkcVar = new bkc(this, view);
        this.b = bkcVar;
        view.addOnLayoutChangeListener(bkcVar);
    }

    public xs9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 5;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public xs9(Context context, TypedArray typedArray) {
        this.a = (byte) 7;
        this.b = context;
        this.c = typedArray;
    }

    public xs9(Context context, LocationManager locationManager) {
        this.a = (byte) 11;
        this.d = new mkb();
        this.b = context;
        this.c = locationManager;
    }

    public xs9(bl4 bl4Var, FirebaseMessaging firebaseMessaging, kl4 kl4Var) {
        this.a = (byte) 9;
        this.b = kl4Var;
        this.c = bl4Var;
        this.d = firebaseMessaging;
    }

    public xs9(mlc mlcVar, gd1 gd1Var, kdb kdbVar) {
        this.a = (byte) 14;
        this.d = mlcVar;
        this.b = gd1Var;
        this.c = kdbVar;
    }

    public xs9(byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = new HashMap();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            default:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
        }
    }

    public xs9(View view, yoc yocVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 16;
        ed edVar = new ed(this, (byte) 22);
        this.b = view;
        this.c = yocVar;
        view.addOnAttachStateChangeListener(edVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(yocVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(yocVar);
        }
    }

    public xs9(String str, String str2) {
        this.a = (byte) 17;
        this.b = str;
        this.c = str2;
        this.d = str2.isEmpty() ? str : ig4.y(str, "/", str2);
    }

    public xs9(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 6;
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap hashMap = new HashMap();
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                num = Integer.valueOf(hashMap.size());
                hashMap.put(obj, num);
            }
            iArr[i] = num.intValue();
        }
        this.b = iArr;
        this.c = k(objArr, iArr);
        this.d = k(objArr2, iArr);
    }
}
