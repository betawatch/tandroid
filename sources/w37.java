// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class w37 implements mh6, p22, ufb, im2, j55, k55, uc9, wi7, qh8 {
    public static int e;
    public static volatile w37 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final n03 n = new n03(0);
    public static final ua r = new ua(29);
    public static final f23 s = new f23();
    public static final byte[] w = new byte[0];
    public static final hh6 x = new hh6(0, -9223372036854775807L);
    public static final hh6 y = new hh6(2, -9223372036854775807L);
    public static final hh6 H = new hh6(3, -9223372036854775807L);

    public w37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        j37 j37Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            ji6.l("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ji6.l("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = jpb.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            j37Var = new p37(context, str);
            this.b = j37Var;
        } else if (i2 >= 28) {
            j37Var = new n37(context, str);
            this.b = j37Var;
        } else {
            j37Var = new j37(context, str);
            this.b = j37Var;
        }
        j37 j37Var2 = j37Var;
        h0(new g37((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        j37Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new jf4(context, j37Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(w37.class.getClassLoader());
        }
    }

    public static w37 M(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new w37(context);
                }
            }
        }
        return f;
    }

    public static int V(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void X(ai4 ai4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            ai4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void e0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static Bundle t0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        D(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static final void w() {
        if (((Boolean) new e23(0, s, f23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void x() {
        if (((Boolean) new e23(0, s, f23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final Object A(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (s0i.b()) {
            try {
                s0i.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                iw5 iw5Var = (iw5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = iw5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            A(cls2, hashSet);
                        }
                    }
                }
                obj = iw5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new vr2(th);
            }
        }
        return obj;
    }

    @Override // uc9
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        yv1 yv1Var = (yv1) this.d;
        hh0 U6 = yv1Var.U6(((xa7) this.b).j1(), true);
        jd9 jd9Var = U6 instanceof od2 ? ((od2) U6).R : U6 instanceof om1 ? ((om1) U6).d0 : null;
        if ((jd9Var != null ? jd9Var.k(id9Var) : null) != null) {
            f3 = (r5.A / 2.0f) + jd9Var.c + r5.x;
            f2 = (r5.z / 2.0f) + jd9Var.b + r5.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        yv1Var.Hb(U6, (xa7) this.b, (vc9) this.c, view, f2, f3, id9Var, false, (id9Var == null || !id9Var.a) ? z : true, z2, false);
    }

    @Override // j55
    public final synchronized void C() {
        ((gxe) this.c).C();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(Bitmap bitmap) {
        Object obj;
        int averageBitmapColor;
        ql0 ql0Var = (ql0) this.b;
        long j = 0;
        if (!ql0Var.c) {
            WeakReference weakReference = ql0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((wte) this.c).a) {
            case 24:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap F = Utilities.F(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    F.setHasAlpha(false);
                    obj = F;
                    break;
                } else {
                    obj = null;
                    break;
                }
            case 25:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    averageBitmapColor = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    obj = Integer.valueOf(averageBitmapColor);
                    break;
                }
                averageBitmapColor = 0;
                obj = Integer.valueOf(averageBitmapColor);
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    averageBitmapColor = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    obj = Integer.valueOf(averageBitmapColor);
                    break;
                }
                averageBitmapColor = 0;
                obj = Integer.valueOf(averageBitmapColor);
                break;
        }
        this.d = obj;
        ql0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        ql0Var.b = j;
        ql0Var.c = false;
        return this.d;
    }

    @Override // j55
    public final synchronized void E0() {
        ((gxe) this.c).E0();
        qaf qafVar = (qaf) this.d;
        l55 l55Var = (l55) this.b;
        Objects.requireNonNull(l55Var);
        qafVar.f(new wf1(l55Var, (byte) 0), true);
    }

    public ol0 F() {
        int[] iArr;
        ip6 ip6Var = (ip6) this.b;
        int i = ip6Var.a;
        int i2 = ip6Var.b;
        ol0 ol0Var = new ol0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i4 >= 32) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            byte[] b = ip6Var.b((i2 * i5) / 5, (byte[]) this.c);
            int i6 = (i << 2) / 5;
            for (int i7 = i / 5; i7 < i6; i7++) {
                int i8 = (b[i7] & 255) >> 3;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i9) {
                i11 = i12;
                i9 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 <= length / 16) {
            throw hv7.a();
        }
        int i20 = i11 - 1;
        int i21 = -1;
        int i22 = i20;
        while (i20 > i14) {
            int i23 = i20 - i14;
            int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
            if (i24 > i21) {
                i22 = i20;
                i21 = i24;
            }
            i20--;
        }
        int i25 = i22 << 3;
        byte[] a = ip6Var.a();
        int[] iArr2 = ol0Var.d;
        int i26 = ol0Var.c;
        int i27 = i >>> 5;
        int i28 = i & 31;
        int i29 = 0;
        while (i29 < i2) {
            int i30 = i29 * i;
            int i31 = i29 * i26;
            int i32 = i3;
            while (i32 < i27) {
                iArr2[i31 + i32] = V(i30, i25, a) | (V(i30 + 8, i25, a) << 8) | (V(i30 + 16, i25, a) << 16) | (V(i30 + 24, i25, a) << 24);
                i32++;
                i30 += 32;
            }
            if (i28 != 0) {
                int i33 = 0;
                for (int i34 = 0; i34 < i28; i34++) {
                    i33 |= (((a[i30 + i34] & 255) - i25) >>> 31) << i34;
                }
                iArr2[i31 + i27] = i33;
            }
            i29++;
            i3 = 0;
        }
        return ol0Var;
    }

    public final View G(int i) {
        return ((RecyclerView) ((f98) this.b).b).getChildAt(N(i));
    }

    public final int H() {
        return ((RecyclerView) ((f98) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override // j55
    public final void I(m55 m55Var) {
        ((qaf) this.d).f(new vf1(this, m55Var, (byte) 0), true);
    }

    @Override // uc9
    public final boolean J() {
        return true;
    }

    public final long K() {
        sd3 sd3Var = (sd3) this.d;
        if (sd3Var != null) {
            return sd3Var.d;
        }
        return -1L;
    }

    @Override // p22
    public final boolean K1() {
        return true;
    }

    @Override // uc9
    public final boolean L() {
        return false;
    }

    public final int N(int i) {
        ti2 ti2Var = (ti2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((f98) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int A = i - (i2 - ti2Var.A(i2));
            if (A == 0) {
                while (ti2Var.G(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += A;
        }
        return -1;
    }

    public final View O(int i) {
        return ((RecyclerView) ((f98) this.b).b).getChildAt(i);
    }

    public final int P() {
        return ((RecyclerView) ((f98) this.b).b).getChildCount();
    }

    public final boolean Q() {
        return ((IOException) this.d) != null;
    }

    public final void R(View view) {
        ((ArrayList) this.d).add(view);
        f98 f98Var = (f98) this.b;
        kg9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) f98Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = fef.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
            } else {
                WeakHashMap weakHashMap2 = fef.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r1.d != r11) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (r1.d != r11) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(z83 z83Var, Uri uri, Map map, long j, long j2, t49 t49Var) {
        wb4 wb4Var;
        sd3 sd3Var = new sd3(z83Var, j, j2);
        this.d = sd3Var;
        if (((wb4) this.c) != null) {
            return;
        }
        wb4[] i = ((zb4) this.b).i(uri, map);
        int length = i.length;
        xr4 xr4Var = dv5.b;
        ebh.b(length, "expectedSize");
        bv5 bv5Var = new bv5(length);
        boolean z = true;
        byte b = 0;
        if (i.length == 1) {
            wb4Var = i[0];
            this.c = wb4Var;
        } else {
            int length2 = i.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                wb4 wb4Var2 = i[i2];
                try {
                } catch (EOFException unused) {
                    if (((wb4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((wb4) this.c) == null && sd3Var.d != j) {
                        z = false;
                    }
                    evh.q(z);
                    sd3Var.f = 0;
                    throw th;
                }
                if (wb4Var2.c(sd3Var)) {
                    this.c = wb4Var2;
                    sd3Var.f = 0;
                    break;
                }
                bv5Var.d(wb4Var2.e());
                if (((wb4) this.c) == null) {
                }
                boolean z2 = true;
                evh.q(z2);
                sd3Var.f = 0;
                i2++;
            }
            wb4 wb4Var3 = (wb4) this.c;
            if (wb4Var3 == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                gx5 gx5Var = new gx5(", ");
                Iterator it = zqh.b(dv5.r(i), new g51(b)).iterator();
                StringBuilder sb2 = new StringBuilder();
                gx5Var.a(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                throw new f5f(sb3, bv5Var.g());
            }
            wb4Var = wb4Var3;
        }
        wb4Var.f(t49Var);
    }

    public final boolean T() {
        return ((ih6) this.c) != null;
    }

    public final void Y(kh6 kh6Var) {
        wh9 wh9Var = (wh9) this.b;
        ih6 ih6Var = (ih6) this.c;
        if (ih6Var != null) {
            ih6Var.a(true);
        }
        if (kh6Var != null) {
            wh9Var.execute(new qu3(kh6Var, (byte) 27));
        }
        ua5 ua5Var = wh9Var.b;
        wh9Var.a.shutdown();
    }

    @Override // wi7
    public final void a() {
        ((lr1) this.b).c(false);
        ((kv1) this.d).a.presentFragment((yv1) this.c);
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // im2
    public final uc3 b(dt4 dt4Var, LogSessionId logSessionId) {
        uc3 b = ((od3) this.b).b(dt4Var, logSessionId);
        this.c = b.c();
        return b;
    }

    @Override // im2
    public final boolean c() {
        return ((od3) this.b).c();
    }

    public final void c0() {
        RecyclerView recyclerView;
        int i;
        ((ti2) this.c).J();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((f98) this.b).b;
            if (size < 0) {
                break;
            }
            kg9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = fef.a;
                    view.setImportantForAccessibility(i2);
                }
                X.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    @Override // qh8
    public final boolean d() {
        return true;
    }

    public final void d0(kj2 kj2Var) {
        if (((hj2) this.b) != null) {
            for (int i = 0; i < kj2Var.a.size(); i++) {
                hj2 hj2Var = (hj2) this.b;
                hj2Var.h.remove(kj2Var.b(i).d);
                hj2Var.g();
            }
        }
    }

    @Override // mh6
    public final void e() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        ih6 ih6Var = (ih6) this.c;
        if (ih6Var != null) {
            int i = ih6Var.a;
            IOException iOException2 = ih6Var.e;
            if (iOException2 != null && ih6Var.f > i) {
                throw iOException2;
            }
        }
    }

    @Override // im2
    public final boolean f() {
        return false;
    }

    public final void f0(boolean z) {
        ((j37) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw ss6.l(it);
        }
    }

    public final void g0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            i1g.h("Null backendName");
        }
    }

    public final void h0(i37 i37Var, Handler handler) {
        j37 j37Var = (j37) this.b;
        if (i37Var == null) {
            j37Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        j37Var.d(i37Var, handler);
    }

    @Override // im2
    public final uc3 i(dt4 dt4Var, LogSessionId logSessionId) {
        uc3 i = ((od3) this.b).i(dt4Var, logSessionId);
        this.d = i.c();
        return i;
    }

    public final void i0(ej2 ej2Var) {
        kj2 kj2Var;
        kj2 kj2Var2 = (kj2) this.c;
        if (kj2Var2 != null && ((ej2) this.d) == null && ej2Var != null) {
            l(kj2Var2);
        }
        if (((ej2) this.d) != null && (kj2Var = (kj2) this.c) != null && ej2Var == null) {
            d0(kj2Var);
        }
        ej2 ej2Var2 = (ej2) this.d;
        if (ej2Var2 != null) {
            ai9 ai9Var = ej2Var2.a;
            dvh.e("Must be called from the main thread.");
            ai9Var.i.remove(ej2Var2);
        }
        if (ej2Var != null) {
            ej2Var.a.p(ej2Var);
            kj2 kj2Var3 = (kj2) this.c;
            if (kj2Var3 != null) {
                ej2Var.d = kj2Var3;
                ej2Var.g = 0;
                ej2Var.h = 0;
                ej2Var.p();
            }
        }
        this.d = ej2Var;
    }

    @Override // k55
    public final synchronized void i1(m55 m55Var, long j) {
        ((gxe) this.c).t(m55Var, j);
    }

    @Override // qh8
    public final void j() {
        ((b52) this.c).i0.E();
    }

    public final void j0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        j37 j37Var = (j37) this.b;
        j37Var.h = mediaMetadataCompat;
        MediaSession mediaSession = j37Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    @Override // p22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void k0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            j37 r8 = (j37) r8
            r8.f = r9
            java.lang.Object r1 = r8.d
            monitor-enter(r1)
            android.os.RemoteCallbackList r0 = r8.e     // Catch: java.lang.Throwable -> L8b
            int r0 = r0.beginBroadcast()     // Catch: java.lang.Throwable -> L8b
            int r0 = r0 + (-1)
        L11:
            android.os.RemoteCallbackList r2 = r8.e     // Catch: java.lang.Throwable -> L8b
            if (r0 < 0) goto L21
            android.os.IInterface r2 = r2.getBroadcastItem(r0)     // Catch: java.lang.Throwable -> L8b
            xq5 r2 = (xq5) r2     // Catch: java.lang.Throwable -> L8b
            r2.N(r9)     // Catch: android.os.RemoteException -> L1e java.lang.Throwable -> L8b
        L1e:
            int r0 = r0 + (-1)
            goto L11
        L21:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            android.media.session.MediaSession r8 = r8.a
            android.media.session.PlaybackState r0 = r9.x
            if (r0 != 0) goto L85
            android.media.session.PlaybackState$Builder r1 = ao8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            ao8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            ao8.u(r1, r2)
            long r2 = r9.e
            ao8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            ao8.v(r1, r0)
            java.util.ArrayList r0 = r9.r
            int r2 = r0.size()
            r3 = 0
        L50:
            if (r3 >= r2) goto L75
            java.lang.Object r4 = r0.get(r3)
            int r3 = r3 + 1
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r4 = (android.support.v4.media.session.PlaybackStateCompat.CustomAction) r4
            android.media.session.PlaybackState$CustomAction r5 = r4.e
            if (r5 != 0) goto L71
            java.lang.String r5 = r4.a
            java.lang.CharSequence r6 = r4.b
            int r7 = r4.c
            android.media.session.PlaybackState$CustomAction$Builder r5 = ao8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            ao8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = ao8.b(r5)
        L71:
            ao8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            ao8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            bo8.b(r1, r0)
            android.media.session.PlaybackState r0 = ao8.c(r1)
            r9.x = r0
        L85:
            r8.setPlaybackState(r0)
            return
        L89:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            throw r8
        L8b:
            r0 = move-exception
            r8 = r0
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: w37.k0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void l(kj2 kj2Var) {
        if (((hj2) this.b) == null) {
            this.b = new hj2();
        }
        for (int i = 0; i < kj2Var.a.size(); i++) {
            hj2 hj2Var = (hj2) this.b;
            jj2 b = kj2Var.b(i);
            hj2Var.h.put(b.d, b);
            hj2Var.g();
        }
    }

    public final void l0(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) obj;
                if (mediaSessionCompat$QueueItem == null) {
                    ji6.l("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", ss6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        j37 j37Var = (j37) this.b;
        MediaSession mediaSession = j37Var.a;
        j37Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = s37.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    @Override // qh8
    public final void m(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        b52 b52Var = (b52) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        v22 v22Var = b52Var.d;
        if (hashMap.isEmpty() || b52Var.i0 == null || b52Var.c0) {
            return;
        }
        b52Var.c0 = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            ufa ufaVar = new ufa();
            arrayList2.add(ufaVar);
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str = uu6Var.h;
                if (str != null) {
                    ufaVar.c = str;
                } else {
                    ufaVar.c = uu6Var.I;
                }
                ufaVar.e = uu6Var.c;
                ufaVar.f = uu6Var.g;
                ufaVar.k = uu6Var.s;
                ufaVar.o = uu6Var.b;
                CharSequence charSequence = uu6Var.a;
                ufaVar.d = charSequence != null ? charSequence.toString() : null;
                ufaVar.i = uu6Var.n;
                ufaVar.j = uu6Var.r;
                ufaVar.h = uu6Var.x;
            }
        }
        qk.X(v22Var.Q2, v22Var.k0(), arrayList2.size() + v22Var.f0(), new n42(b52Var, arrayList2, z2, i, (byte) 0));
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void m0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            j37 r3 = (j37) r3
            byte r0 = r3.i
            if (r0 == r4) goto L2e
            r3.i = r4
            java.lang.Object r0 = r3.d
            monitor-enter(r0)
            android.os.RemoteCallbackList r1 = r3.e     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L2c
            int r1 = r1 + (-1)
        L15:
            android.os.RemoteCallbackList r2 = r3.e     // Catch: java.lang.Throwable -> L2c
            if (r1 < 0) goto L25
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L2c
            xq5 r2 = (xq5) r2     // Catch: java.lang.Throwable -> L2c
            r2.g(r4)     // Catch: android.os.RemoteException -> L22 java.lang.Throwable -> L2c
        L22:
            int r1 = r1 + (-1)
            goto L15
        L25:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L2c:
            r3 = move-exception
            goto L2a
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w37.m0(int):void");
    }

    @Override // ufb
    public final void n(ArrayList arrayList) {
        switch (this.a) {
            case 15:
                ae1 ae1Var = (ae1) this.c;
                if (ae1Var.getParent() != null) {
                    ae1Var.setSegments(arrayList);
                    break;
                } else {
                    ((vd1) this.d).b.u();
                    break;
                }
            default:
                l92 l92Var = (l92) this.b;
                View view = l92Var.a;
                if (l92Var.c == ((zfb[]) this.c)[0]) {
                    l92Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // uc9
    public final boolean n0() {
        return false;
    }

    @Override // ufb
    public final void o(long j, long j2, boolean z) {
        switch (this.a) {
            case 15:
                ((wd1) this.b).h(j, j2, z);
                break;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void o0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            j37 r3 = (j37) r3
            int r0 = r3.j
            if (r0 == r4) goto L2e
            r3.j = r4
            java.lang.Object r0 = r3.d
            monitor-enter(r0)
            android.os.RemoteCallbackList r1 = r3.e     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L2c
            int r1 = r1 + (-1)
        L15:
            android.os.RemoteCallbackList r2 = r3.e     // Catch: java.lang.Throwable -> L2c
            if (r1 < 0) goto L25
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L2c
            xq5 r2 = (xq5) r2     // Catch: java.lang.Throwable -> L2c
            r2.i(r4)     // Catch: android.os.RemoteException -> L22 java.lang.Throwable -> L2c
        L22:
            int r1 = r1 + (-1)
            goto L15
        L25:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L2c:
            r3 = move-exception
            goto L2a
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w37.o0(int):void");
    }

    @Override // wi7
    public final void p(boolean z) {
        ((lr1) this.b).c(false);
        ((kv1) this.d).a.presentFragment((yv1) this.c);
    }

    public final void q(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((f98) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : N(i);
        ((ti2) this.c).H(childCount, z);
        if (z) {
            R(view);
        }
        recyclerView.addView(view, childCount);
        kg9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        of9 of9Var = recyclerView.x;
        if (of9Var != null && X != null) {
            of9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((xf9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void q0(jh6 jh6Var, gh6 gh6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        ih6 ih6Var = new ih6(this, myLooper, jh6Var, gh6Var, i, SystemClock.elapsedRealtime());
        evh.q(((ih6) this.c) == null);
        this.c = ih6Var;
        ih6Var.b();
    }

    @Override // ufb
    public final void r() {
        switch (this.a) {
            case 15:
                vd1 vd1Var = (vd1) this.d;
                ud1 ud1Var = vd1Var.a;
                wd1 wd1Var = vd1Var.c;
                if (wd1Var != null) {
                    wd1Var.e();
                    vd1Var.c = null;
                }
                ae1 ae1Var = (ae1) this.c;
                if (ae1Var.getParent() != null) {
                    ud1Var.M0(ae1Var);
                }
                new u41(ud1Var.o(), ud1Var.x()).Q(R.raw.error, 36, ki6.M0(2131744159, null)).k(true);
                break;
            default:
                if (((l92) this.b).c == ((zfb[]) this.c)[0]) {
                    m92.e((View) this.d);
                    break;
                }
                break;
        }
    }

    public final FileOutputStream r0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            e0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                jz.c(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        wjb wjbVar;
        String str = (String) this.c;
        ft0 ft0Var = (ft0) this.d;
        long j3 = ft0Var.d;
        v22 v22Var = (v22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof uu6) {
                kgb l = kgb.l((uu6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                xjb D = xjb.D(ft0Var.a.getParentActivity(), ft0Var.b);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (gj7.w1(i4).B2()) {
                        jog.b(i4);
                    } else {
                        D.z0 = j3;
                        D.A0 = str;
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (wjbVar = D.n) != null && wjbVar.getParent() == null) {
                            nm.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.S1 = l.K ? 1 : 0;
                        D.w0.g = false;
                        D.N = false;
                        float M = nm.M(100.0f);
                        Point point = nm.q;
                        rectF.set(0.0f, M, point.x, nm.M(100.0f) + point.y);
                        D.K = nm.M(8.0f);
                        D.r.c();
                        kjb kjbVar = D.l0;
                        boolean z5 = D.N;
                        kjbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        nm.i2(D.b);
                        kgb kgbVar = D.O1;
                        if (kgbVar != null) {
                            D.g1.setText(kgbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.f1.b(false, false);
                        D.f1.b(true, true);
                        D.e(1.0f, true, new gib(D, (byte) 27));
                        D.b();
                    }
                }
                nm.i3(new rs0(v22Var, b), 400L);
            }
        }
    }

    @Override // k55
    public final synchronized void s() {
        ((gxe) this.c).v();
    }

    public final void s0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            f98 f98Var = (f98) this.b;
            kg9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) f98Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = fef.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((f98) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : N(i);
        ((ti2) this.c).H(childCount, z);
        if (z) {
            R(view);
        }
        kg9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final String toString() {
        switch (this.a) {
            case 27:
                return ((ti2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final vc0 u() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((dv8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new vc0((String) this.b, (byte[]) this.c, (dv8) this.d);
        }
        vce.b("Missing required properties:".concat(str));
        return null;
    }

    public final void u0(boolean z, float f2) {
        a8[] a8VarArr = (a8[]) this.d;
        for (int i = 0; i < a8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f2 - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f2 - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f2 - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f2 - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f2 - 2.0f) >= 0.1f)))))) {
                a8VarArr[i].d(-328966, -328966);
            } else {
                a8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((v7) this.c).e(true, f2);
    }

    public final void v() {
        ih6 ih6Var = (ih6) this.c;
        ih6Var.getClass();
        ih6Var.a(false);
    }

    public final void y(int i) {
        kg9 X;
        int N = N(i);
        ((ti2) this.c).I(N);
        RecyclerView recyclerView = (RecyclerView) ((f98) this.b).b;
        View childAt = recyclerView.getChildAt(N);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        recyclerView.detachViewFromParent(N);
    }

    public final void z(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (iw5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    A((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new vr2(e2);
            }
        }
    }

    @Override // p22
    public final void B0() {
    }

    @Override // uc9
    public final void b0() {
    }

    @Override // qh8
    public final void g() {
    }

    @Override // p22
    public final void p0() {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }

    @Override // qh8
    public final void h(Editable editable) {
    }

    private final void U(long j, long j2, boolean z) {
    }

    public /* synthetic */ w37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ w37(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ w37(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public w37(CastDevice castDevice, uji ujiVar) {
        this.a = (byte) 18;
        dvh.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ujiVar;
    }

    public w37(wte wteVar) {
        this.a = (byte) 9;
        ql0 ql0Var = new ql0();
        ql0Var.c = true;
        this.b = ql0Var;
        this.c = wteVar;
    }

    public w37(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new d23(executorService);
        this.c = new d23(executorService);
        Tasks.forResult(null);
        this.d = new d23(executorService2);
    }

    public w37(ip6 ip6Var) {
        this.a = (byte) 4;
        this.b = ip6Var;
        this.c = w;
        this.d = new int[32];
    }

    public w37(f98 f98Var) {
        this.a = (byte) 27;
        this.b = f98Var;
        this.c = new ti2((byte) 0);
        this.d = new ArrayList();
    }

    public w37(ai4 ai4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ai4Var;
    }

    public w37(f55 f55Var, l55 l55Var, l55 l55Var2, qaf qafVar) {
        this.a = (byte) 20;
        evh.h(l55Var != l55Var2, "Creating a self loop in the chain: %s", l55Var);
        this.b = l55Var;
        this.c = new gxe(f55Var, l55Var2, qafVar);
        this.d = qafVar;
    }

    public w37(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public w37(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public w37(byte[] bArr, se6 se6Var) {
        this.a = (byte) 13;
        this.b = bArr;
        this.c = null;
        this.d = se6Var;
    }

    public w37(vz6 vz6Var, se6 se6Var) {
        this.a = (byte) 13;
        this.b = vz6Var.k;
        this.c = vz6Var.n;
        this.d = se6Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w37(String str) {
        this((Object) new wh9(Executors.newSingleThreadExecutor(new nt2(r4, (byte) 1)), new ua5((byte) 28)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = t7f.a;
    }

    public w37(i75 i75Var) {
        this.a = (byte) 6;
        this.b = i75Var;
        this.c = Choreographer.getInstance();
        this.d = new ap(this, (byte) 0);
    }

    public w37(b52 b52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 24;
        this.c = b52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ w37(byte b) {
        this.a = b;
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // uc9
    public final void Z(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
