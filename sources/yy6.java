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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class yy6 implements ac6, g2b, z02, d5b, ak2, u05, v05, n59, gd7, ub8 {
    public static int e;
    public static volatile yy6 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final ay2 n = new ay2(0);
    public static final wa r = new wa(29);
    public static final rz2 s = new rz2();
    public static final byte[] w = new byte[0];
    public static final vb6 x = new vb6(0, -9223372036854775807L);
    public static final vb6 y = new vb6(2, -9223372036854775807L);
    public static final vb6 H = new vb6(3, -9223372036854775807L);

    public yy6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        ly6 ly6Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            ld6.l("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ld6.l("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = xeb.b;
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
            ly6Var = new ry6(context, str);
            this.b = ly6Var;
        } else if (i2 >= 28) {
            ly6Var = new py6(context, str);
            this.b = ly6Var;
        } else {
            ly6Var = new ly6(context, str);
            this.b = ly6Var;
        }
        ly6 ly6Var2 = ly6Var;
        o0(new iy6((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        ly6Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new cu3(context, ly6Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static Bundle A0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        F(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void F(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(yy6.class.getClassLoader());
        }
    }

    public static yy6 M(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new yy6(context);
                }
            }
        }
        return f;
    }

    public static int f0(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void g0(ee4 ee4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            ee4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void j0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void s() {
        if (((Boolean) new qz2(0, s, rz2.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void z() {
        if (((Boolean) new qz2(0, s, rz2.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final void A(int i) {
        z89 X;
        int O = O(i);
        ((mg2) this.c).H(O);
        RecyclerView recyclerView = (RecyclerView) ((dk8) this.b).b;
        View childAt = recyclerView.getChildAt(O);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        recyclerView.detachViewFromParent(O);
    }

    public final void D(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (cr5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    E((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new kp2(e2);
            }
        }
    }

    public final Object E(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (lei.b()) {
            try {
                lei.a(cls.getSimpleName());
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
                cr5 cr5Var = (cr5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = cr5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            E(cls2, hashSet);
                        }
                    }
                }
                obj = cr5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new kp2(th);
            }
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.a) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Bitmap bitmap) {
        Object obj;
        int averageBitmapColor;
        n00 n00Var = (n00) this.b;
        long j = 0;
        if (!n00Var.b) {
            WeakReference weakReference = (WeakReference) n00Var.c;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((o7f) this.c).a) {
            case 27:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap F = Utilities.F(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    F.setHasAlpha(false);
                    obj = F;
                    break;
                } else {
                    obj = null;
                    break;
                }
                break;
            case 28:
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
        n00Var.c = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        n00Var.a = j;
        n00Var.b = false;
        return this.d;
    }

    public gl0 H() {
        int[] iArr;
        ik6 ik6Var = (ik6) this.b;
        int i = ik6Var.a;
        int i2 = ik6Var.b;
        gl0 gl0Var = new gl0(i, i2);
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
            byte[] b = ik6Var.b((i2 * i5) / 5, (byte[]) this.c);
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
            throw rp7.a();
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
        byte[] a = ik6Var.a();
        int[] iArr2 = gl0Var.d;
        int i26 = gl0Var.c;
        int i27 = i >>> 5;
        int i28 = i & 31;
        int i29 = 0;
        while (i29 < i2) {
            int i30 = i29 * i;
            int i31 = i29 * i26;
            int i32 = i3;
            while (i32 < i27) {
                iArr2[i31 + i32] = f0(i30, i25, a) | (f0(i30 + 8, i25, a) << 8) | (f0(i30 + 16, i25, a) << 16) | (f0(i30 + 24, i25, a) << 24);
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
        return gl0Var;
    }

    public final View I(int i) {
        return ((RecyclerView) ((dk8) this.b).b).getChildAt(O(i));
    }

    @Override // z02
    public final void J(o1 o1Var) {
        switch (this.a) {
            case 12:
                o1Var.run();
                break;
            default:
                jq7.f(((e) this.b).getCurrentAccount()).d(o1Var);
                break;
        }
    }

    public final int K() {
        return ((RecyclerView) ((dk8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final long L() {
        ab3 ab3Var = (ab3) this.d;
        if (ab3Var != null) {
            return ab3Var.d;
        }
        return -1L;
    }

    @Override // u05
    public final synchronized void N() {
        ((hm6) this.c).N();
        pmf pmfVar = (pmf) this.d;
        w05 w05Var = (w05) this.b;
        Objects.requireNonNull(w05Var);
        pmfVar.f(new cf1(w05Var, (byte) 0), true);
    }

    public final int O(int i) {
        mg2 mg2Var = (mg2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((dk8) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int x2 = i - (i2 - mg2Var.x(i2));
            if (x2 == 0) {
                while (mg2Var.C(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += x2;
        }
        return -1;
    }

    @Override // z02
    public final void O0() {
        byte b = this.a;
    }

    public final View P(int i) {
        return ((RecyclerView) ((dk8) this.b).b).getChildAt(i);
    }

    public final int Q() {
        return ((RecyclerView) ((dk8) this.b).b).getChildCount();
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        float f2;
        float f3;
        ku1 ku1Var = (ku1) this.d;
        ah0 U6 = ku1Var.U6(((n57) this.b).j1(), true);
        b69 b69Var = U6 instanceof nb2 ? ((nb2) U6).R : U6 instanceof pl1 ? ((pl1) U6).d0 : null;
        if ((b69Var != null ? b69Var.k(a69Var) : null) != null) {
            f3 = (r5.A / 2.0f) + b69Var.c + r5.x;
            f2 = (r5.z / 2.0f) + b69Var.b + r5.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        ku1Var.Hb(U6, (n57) this.b, (o59) this.c, view, f2, f3, a69Var, false, (a69Var == null || !a69Var.a) ? z : true, z2, false);
    }

    public final boolean S() {
        return ((IOException) this.d) != null;
    }

    public final void T(View view) {
        ((ArrayList) this.d).add(view);
        dk8 dk8Var = (dk8) this.b;
        z89 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) dk8Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = eqf.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
            } else {
                WeakHashMap weakHashMap2 = eqf.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d9b d9bVar;
        byte b = 0;
        switch (this.a) {
            case 12:
                String str = (String) this.c;
                rs0 rs0Var = (rs0) this.d;
                long j3 = rs0Var.d;
                f12 f12Var = (f12) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
                if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
                    HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                    chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                    if (selectedPhotos.size() == 1) {
                        Object next = selectedPhotos.values().iterator().next();
                        if (next instanceof vp6) {
                            s5b l = s5b.l((vp6) next);
                            l.J0 = j3;
                            l.K0 = str;
                            l.z();
                            e9b D = e9b.D(rs0Var.a.getParentActivity(), rs0Var.b);
                            RectF rectF = D.L;
                            WindowManager.LayoutParams layoutParams = D.h;
                            int i4 = D.c;
                            WindowManager windowManager = D.f;
                            if (!D.d) {
                                if (rd7.w1(i4).B2()) {
                                    kzg.b(i4);
                                } else {
                                    D.z0 = j3;
                                    D.A0 = str;
                                    D.y0 = false;
                                    D.e = false;
                                    D.G2 = false;
                                    if (windowManager != null && (d9bVar = D.n) != null && d9bVar.getParent() == null) {
                                        pm.x3(windowManager, D.n, layoutParams);
                                        windowManager.addView(D.n, layoutParams);
                                        D.g0();
                                    }
                                    D.O1 = l;
                                    l.J0 = j3;
                                    l.K0 = str;
                                    D.S1 = l.K ? 1 : 0;
                                    D.w0.g = false;
                                    D.N = false;
                                    float M = pm.M(100.0f);
                                    Point point = pm.q;
                                    rectF.set(0.0f, M, point.x, pm.M(100.0f) + point.y);
                                    D.K = pm.M(8.0f);
                                    D.r.c();
                                    s8b s8bVar = D.l0;
                                    boolean z5 = D.N;
                                    s8bVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                                    D.r.setTranslationX(0.0f);
                                    D.r.setTranslationY(0.0f);
                                    D.r.b(0.0f);
                                    D.r.setScaleX(1.0f);
                                    D.r.setScaleY(1.0f);
                                    D.O = 0.0f;
                                    pm.i2(D.b);
                                    s5b s5bVar = D.O1;
                                    if (s5bVar != null) {
                                        D.g1.setText(s5bVar.C0);
                                    }
                                    D.J(1, false);
                                    D.l0(-1, false, false);
                                    D.f1.b(false, false);
                                    D.f1.b(true, true);
                                    D.e(1.0f, true, new n7b(D, (byte) 26));
                                    D.b();
                                }
                            }
                            pm.i3(new fs0(f12Var, b), 400L);
                            break;
                        }
                    }
                }
                break;
            default:
                xjf xjfVar = (xjf) this.c;
                e eVar = (e) this.b;
                f51 f51Var = (f51) this.d;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = f51Var.s1;
                if (i == 15) {
                    sk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new h62(xjfVar, b), null);
                } else if (i == 7 || i == 8) {
                    HashMap<Object, Object> selectedPhotos2 = chatAttachAlertPhotoLayout2.getSelectedPhotos();
                    ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout2.getSelectedPhotosOrder();
                    if (selectedPhotosOrder.size() > 0) {
                        Object obj = selectedPhotos2.get(selectedPhotosOrder.get(0));
                        t6a t6aVar = new t6a();
                        if (obj instanceof vp6) {
                            vp6 vp6Var = (vp6) obj;
                            String str2 = vp6Var.h;
                            if (str2 != null) {
                                t6aVar.c = str2;
                            } else {
                                t6aVar.c = vp6Var.I;
                            }
                            t6aVar.e = vp6Var.c;
                            t6aVar.f = vp6Var.g;
                            t6aVar.k = vp6Var.s;
                            t6aVar.p = vp6Var.d();
                            t6aVar.z = vp6Var.m;
                            t6aVar.q = true;
                            t6aVar.o = vp6Var.b;
                            CharSequence charSequence = vp6Var.a;
                            t6aVar.d = charSequence != null ? charSequence.toString() : null;
                            t6aVar.i = vp6Var.n;
                            t6aVar.j = vp6Var.r;
                            t6aVar.h = vp6Var.x;
                            t6aVar.v = vp6Var.S;
                            t6aVar.y = vp6Var;
                        } else if (obj instanceof zp6) {
                            zp6 zp6Var = (zp6) obj;
                            String str3 = zp6Var.h;
                            if (str3 != null) {
                                t6aVar.c = str3;
                            } else {
                                t6aVar.l = zp6Var;
                            }
                            t6aVar.e = zp6Var.c;
                            t6aVar.f = zp6Var.g;
                            t6aVar.k = zp6Var.s;
                            CharSequence charSequence2 = zp6Var.I;
                            t6aVar.d = charSequence2 != null ? charSequence2.toString() : null;
                            t6aVar.i = zp6Var.n;
                            t6aVar.j = zp6Var.r;
                            t6aVar.h = zp6Var.x;
                            ghb ghbVar = zp6Var.N;
                            if (ghbVar != null && zp6Var.H) {
                                t6aVar.m = ghbVar;
                                t6aVar.n = zp6Var.O;
                            }
                            System.currentTimeMillis();
                        }
                        xjfVar.a(new sj8(t6aVar));
                    }
                }
                f51Var.V(true);
                break;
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
    public final void U(h63 h63Var, Uri uri, Map map, long j, long j2, vx8 vx8Var) {
        e84 e84Var;
        ab3 ab3Var = new ab3(h63Var, j, j2);
        this.d = ab3Var;
        if (((e84) this.c) != null) {
            return;
        }
        e84[] i = ((h84) this.b).i(uri, map);
        int length = i.length;
        sn4 sn4Var = xp5.b;
        inh.b(length, "expectedSize");
        vp5 vp5Var = new vp5(length);
        boolean z = true;
        byte b = 0;
        if (i.length == 1) {
            e84Var = i[0];
            this.c = e84Var;
        } else {
            int length2 = i.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                e84 e84Var2 = i[i2];
                try {
                } catch (EOFException unused) {
                    if (((e84) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((e84) this.c) == null && ab3Var.d != j) {
                        z = false;
                    }
                    d7i.q(z);
                    ab3Var.f = 0;
                    throw th;
                }
                if (e84Var2.c(ab3Var)) {
                    this.c = e84Var2;
                    ab3Var.f = 0;
                    break;
                }
                vp5Var.d(e84Var2.e());
                if (((e84) this.c) == null) {
                }
                boolean z2 = true;
                d7i.q(z2);
                ab3Var.f = 0;
                i2++;
            }
            e84 e84Var3 = (e84) this.c;
            if (e84Var3 == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                se3 se3Var = new se3(", ");
                Iterator it = z2i.b(xp5.r(i), new p41(b)).iterator();
                StringBuilder sb2 = new StringBuilder();
                se3Var.U(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                throw new ygf(sb3, vp5Var.g());
            }
            e84Var = e84Var3;
        }
        e84Var.f(vx8Var);
    }

    public final boolean V() {
        return ((wb6) this.c) != null;
    }

    @Override // ak2
    public final ba3 a(wo4 wo4Var, LogSessionId logSessionId) {
        ba3 a = ((va3) this.b).a(wo4Var, logSessionId);
        this.c = a.c();
        return a;
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // ak2
    public final boolean b() {
        return ((va3) this.b).b();
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // d5b
    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 16:
                gd1 gd1Var = (gd1) this.c;
                if (gd1Var.getParent() != null) {
                    gd1Var.setSegments(arrayList);
                    break;
                } else {
                    ((bd1) this.d).b.z();
                    break;
                }
            default:
                o72 o72Var = (o72) this.b;
                View view = o72Var.a;
                if (o72Var.c == ((j5b[]) this.c)[0]) {
                    o72Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // gd7
    public final void d() {
        ((nq1) this.b).c(false);
        ((wt1) this.d).a.presentFragment((ku1) this.c);
    }

    @Override // z02
    public final void d1() {
        byte b = this.a;
    }

    @Override // ac6
    public final void e() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        wb6 wb6Var = (wb6) this.c;
        if (wb6Var != null) {
            int i = wb6Var.a;
            IOException iOException2 = wb6Var.e;
            if (iOException2 != null && wb6Var.f > i) {
                throw iOException2;
            }
        }
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // v05
    public final synchronized void f() {
        ((hm6) this.c).G();
    }

    @Override // ub8
    public final boolean g() {
        return true;
    }

    @Override // ak2
    public final boolean h() {
        return false;
    }

    public final void h0(yb6 yb6Var) {
        la9 la9Var = (la9) this.b;
        wb6 wb6Var = (wb6) this.c;
        if (wb6Var != null) {
            wb6Var.a(true);
        }
        if (yb6Var != null) {
            la9Var.execute(new zq3(yb6Var, (byte) 29));
        }
        g65 g65Var = la9Var.b;
        la9Var.a.shutdown();
    }

    @Override // d5b
    public final void i(long j, long j2, boolean z) {
        switch (this.a) {
            case 16:
                ((cd1) this.b).f(j, j2, z);
                break;
        }
    }

    public final void i0() {
        RecyclerView recyclerView;
        int i;
        ((mg2) this.c).I();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((dk8) this.b).b;
            if (size < 0) {
                break;
            }
            z89 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = eqf.a;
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

    @Override // u05
    public final synchronized void j() {
        ((hm6) this.c).j();
    }

    @Override // z02
    public final void k1(Object obj) {
        byte b = this.a;
    }

    @Override // d5b
    public final void m() {
        switch (this.a) {
            case 16:
                bd1 bd1Var = (bd1) this.d;
                ad1 ad1Var = bd1Var.a;
                cd1 cd1Var = bd1Var.c;
                if (cd1Var != null) {
                    cd1Var.b();
                    bd1Var.c = null;
                }
                gd1 gd1Var = (gd1) this.c;
                if (gd1Var.getParent() != null) {
                    ad1Var.R(gd1Var);
                }
                new d41(ad1Var.e(), ad1Var.i()).Q(R.raw.error, 36, md6.M0(2131744088, null)).k(true);
                break;
            default:
                if (((o72) this.b).c == ((j5b[]) this.c)[0]) {
                    p72.g((View) this.d);
                    break;
                }
                break;
        }
    }

    public final void m0(boolean z) {
        ((ly6) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw tm6.m(it);
        }
    }

    @Override // ak2
    public final ba3 n(wo4 wo4Var, LogSessionId logSessionId) {
        ba3 n2 = ((va3) this.b).n(wo4Var, logSessionId);
        this.d = n2.c();
        return n2;
    }

    public final void n0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            tag.j("Null backendName");
        }
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b = this.a;
    }

    public final void o(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((dk8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : O(i);
        ((mg2) this.c).G(childCount, z);
        if (z) {
            T(view);
        }
        recyclerView.addView(view, childCount);
        z89 X = RecyclerView.X(view);
        recyclerView.k0(view);
        d89 d89Var = recyclerView.x;
        if (d89Var != null && X != null) {
            d89Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((m89) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void o0(ky6 ky6Var, Handler handler) {
        ly6 ly6Var = (ly6) this.b;
        if (ky6Var == null) {
            ly6Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        ly6Var.d(ky6Var, handler);
    }

    public final void p(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((dk8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : O(i);
        ((mg2) this.c).G(childCount, z);
        if (z) {
            T(view);
        }
        z89 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void p0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        ly6 ly6Var = (ly6) this.b;
        ly6Var.h = mediaMetadataCompat;
        MediaSession mediaSession = ly6Var.a;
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

    public final pc0 q() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((uo8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new pc0((String) this.b, (byte[]) this.c, (uo8) this.d);
        }
        fce.b("Missing required properties:".concat(str));
        return null;
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
        byte b = this.a;
    }

    public final void r() {
        wb6 wb6Var = (wb6) this.c;
        wb6Var.getClass();
        wb6Var.a(false);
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
    public final void r0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            ly6 r8 = (ly6) r8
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
            vl5 r2 = (vl5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = ei8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            ei8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            ei8.u(r1, r2)
            long r2 = r9.e
            ei8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            ei8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = ei8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            ei8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = ei8.b(r5)
        L71:
            ei8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            ei8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            fi8.b(r1, r0)
            android.media.session.PlaybackState r0 = ei8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: yy6.r0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void s0(ArrayList arrayList) {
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
                    ld6.l("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", tm6.o(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        ly6 ly6Var = (ly6) this.b;
        MediaSession mediaSession = ly6Var.a;
        ly6Var.g = arrayList;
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
                queueItem = uy6.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    @Override // z02
    public final boolean s2() {
        switch (this.a) {
            case 12:
                return true;
            default:
                return false;
        }
    }

    @Override // ub8
    public final void t() {
        ((l32) this.c).i0.D();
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
    public final void t0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            ly6 r3 = (ly6) r3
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
            vl5 r2 = (vl5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: yy6.t0(int):void");
    }

    public final String toString() {
        switch (this.a) {
            case 29:
                return ((mg2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override // g2b
    public final void u() {
        nx8 nx8Var = ((rt) ((View) this.b)).f;
        if (nx8Var != null) {
            nx8Var.a(true, true);
        }
        xj6 xj6Var = ((tt) this.d).a;
        vzc vzcVar = (vzc) this.c;
        xj6Var.k(vzcVar.set.id, vzcVar);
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
    public final void u0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            ly6 r3 = (ly6) r3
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
            vl5 r2 = (vl5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: yy6.u0(int):void");
    }

    @Override // ub8
    public final void v(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        l32 l32Var = (l32) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        f12 f12Var = l32Var.d;
        if (hashMap.isEmpty() || l32Var.i0 == null || l32Var.c0) {
            return;
        }
        l32Var.c0 = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            t6a t6aVar = new t6a();
            arrayList2.add(t6aVar);
            if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                String str = vp6Var.h;
                if (str != null) {
                    t6aVar.c = str;
                } else {
                    t6aVar.c = vp6Var.I;
                }
                t6aVar.e = vp6Var.c;
                t6aVar.f = vp6Var.g;
                t6aVar.k = vp6Var.s;
                t6aVar.o = vp6Var.b;
                CharSequence charSequence = vp6Var.a;
                t6aVar.d = charSequence != null ? charSequence.toString() : null;
                t6aVar.i = vp6Var.n;
                t6aVar.j = vp6Var.r;
                t6aVar.h = vp6Var.x;
            }
        }
        sk.X(f12Var.Q2, f12Var.k0(), arrayList2.size() + f12Var.e0(), new x22(l32Var, arrayList2, z2, i, (byte) 0));
    }

    public final void v0(xb6 xb6Var, ub6 ub6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        wb6 wb6Var = new wb6(this, myLooper, xb6Var, ub6Var, i, SystemClock.elapsedRealtime());
        d7i.q(((wb6) this.c) == null);
        this.c = wb6Var;
        wb6Var.b();
    }

    @Override // gd7
    public final void w() {
        ((nq1) this.b).c(false);
        ((wt1) this.d).a.presentFragment((ku1) this.c);
    }

    public final FileOutputStream w0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            j0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                ez.e(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    @Override // v05
    public final synchronized void x(x05 x05Var, long j) {
        ((hm6) this.c).E(x05Var, j);
    }

    @Override // z02
    public final boolean x0() {
        byte b = this.a;
        return false;
    }

    @Override // u05
    public final void y(x05 x05Var) {
        ((pmf) this.d).f(new bf1(this, x05Var, (byte) 0), true);
    }

    public final void y0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            dk8 dk8Var = (dk8) this.b;
            z89 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) dk8Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = eqf.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    private final void W() {
    }

    private final void X() {
    }

    private final void d0() {
    }

    private final void e0() {
    }

    @Override // n59
    public final void D0() {
    }

    @Override // ub8
    public final void k() {
    }

    private final void B(w8d w8dVar) {
    }

    private final void C(w8d w8dVar) {
    }

    private final void Z(Object obj) {
    }

    private final void c0(Object obj) {
    }

    @Override // ub8
    public final void l(Editable editable) {
    }

    private final void Y(long j, long j2, boolean z) {
    }

    public /* synthetic */ yy6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ yy6(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public yy6(CastDevice castDevice, sui suiVar) {
        this.a = (byte) 19;
        c7i.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = suiVar;
    }

    public yy6(o7f o7fVar) {
        this.a = (byte) 10;
        n00 n00Var = new n00();
        n00Var.b = true;
        this.b = n00Var;
        this.c = o7fVar;
    }

    public yy6(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new pz2(executorService);
        this.c = new pz2(executorService);
        Tasks.forResult(null);
        this.d = new pz2(executorService2);
    }

    public yy6(ik6 ik6Var) {
        this.a = (byte) 4;
        this.b = ik6Var;
        this.c = w;
        this.d = new int[32];
    }

    public yy6(dk8 dk8Var) {
        this.a = (byte) 29;
        this.b = dk8Var;
        this.c = new mg2((byte) 0);
        this.d = new ArrayList();
    }

    public yy6(ee4 ee4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ee4Var;
    }

    public yy6(q05 q05Var, w05 w05Var, w05 w05Var2, pmf pmfVar) {
        this.a = (byte) 21;
        d7i.h(w05Var != w05Var2, "Creating a self loop in the chain: %s", w05Var);
        this.b = w05Var;
        this.c = new hm6(q05Var, w05Var2, pmfVar);
        this.d = pmfVar;
    }

    public yy6(File file) {
        this.a = (byte) 8;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public yy6(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public yy6(byte[] bArr, f96 f96Var) {
        this.a = (byte) 14;
        this.b = bArr;
        this.c = null;
        this.d = f96Var;
    }

    public yy6(xu6 xu6Var, f96 f96Var) {
        this.a = (byte) 14;
        this.b = xu6Var.k;
        this.c = xu6Var.n;
        this.d = f96Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yy6(String str) {
        this((Object) new la9(Executors.newSingleThreadExecutor(new cr2(r4, (byte) 1)), new g65((byte) 27)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = ojf.a;
    }

    public yy6(t25 t25Var) {
        this.a = (byte) 6;
        this.b = t25Var;
        this.c = Choreographer.getInstance();
        this.d = new cp(this, (byte) 0);
    }

    public yy6(l32 l32Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 25;
        this.c = l32Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ yy6(byte b) {
        this.a = b;
    }

    private final void k0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void l0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
