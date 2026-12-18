// default package

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y2a implements ck, we7, mx0, mfa, m58, b2b, jr7, ge7, rba, jv1, en8, rk1, yg5, us2, e63, y73, o50 {
    public static y2a c;
    public static final z2a d = new z2a(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile y2a f;
    public final /* synthetic */ byte a;
    public Object b;

    public y2a(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                break;
            case 12:
                this.b = new LongSparseArray();
                break;
            default:
                this.b = new yk2[kk.values().length];
                break;
        }
    }

    public static synchronized y2a V() {
        y2a y2aVar;
        synchronized (y2a.class) {
            y2aVar = c;
            if (y2aVar == null) {
                y2aVar = new y2a((byte) 0, false);
                c = y2aVar;
            }
        }
        return y2aVar;
    }

    public static y2a W(Context context) {
        y2a y2aVar;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                y2a y2aVar2 = new y2a((byte) 1, false);
                lu4 lu4Var = new lu4((byte) 11);
                lu4Var.b = applicationContext;
                lu4Var.c = applicationContext.getContentResolver();
                y2aVar2.b = lu4Var;
                f = y2aVar2;
            }
            y2aVar = f;
        }
        return y2aVar;
    }

    @Override // o50
    public final void A() {
        ((FfmpegAudioRenderer) this.b).k0 = true;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                a1 a1Var = (a1) this.b;
                a1Var.h1(i, i2, z);
                a1Var.dismiss();
                break;
            default:
                cm.g3(new ce((Object) this, i, (byte) 7), 50L);
                break;
        }
    }

    @Override // rk1
    public final void D(boolean z) {
        ((v8d) this.b).setEditPillHidden(z);
    }

    @Override // yg5
    public final void E() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        chatAttachAlertPhotoLayout.c1 = (d42Var.m() || d42Var.o()) ? 4 : 3;
        im9 fastScroll = a82Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.f0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new v5((Object) this, (Object) fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.g0();
        int childCount = a82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a82Var.getChildAt(i);
            if (childAt instanceof mn8) {
                childAt.setClipToOutline(false);
            }
        }
        a82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // yg5
    public final void F() {
        ((ChatAttachAlertPhotoLayout) this.b).T.O0(true);
    }

    @Override // ge7
    public final void G(de7 de7Var, he7 he7Var) {
        kf1 kf1Var = (kf1) this.b;
        Handler handler = kf1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = kf1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (de7Var == ((jf1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new if1(this, i2 < arrayList.size() ? (jf1) arrayList.get(i2) : null, he7Var, de7Var), de7Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // b2b
    public final float H() {
        return y40.d(9.66f, zh0.h(((c91) this.b).T), 0);
    }

    @Override // b2b
    public final int I() {
        return ((c91) this.b).U;
    }

    @Override // rk1
    public final void J(RectF rectF) {
        ((v8d) this.b).l(rectF);
    }

    @Override // yg5
    public final int K(Object obj) {
        if (!(obj instanceof q15)) {
            int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
            return indexOf >= 0 ? indexOf : TLObject.FLAG_31;
        }
        n15 n15Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (n15Var == null) {
            return TLObject.FLAG_31;
        }
        q15 q15Var = (q15) obj;
        q15[] q15VarArr = n15Var.e;
        for (int i = 0; i < q15VarArr.length; i++) {
            q15 q15Var2 = q15VarArr[i];
            if (q15Var2 == q15Var || q15Var2.d(q15Var)) {
                return ChatAttachAlertPhotoLayout.U1.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // rk1
    public final View L() {
        return (v8d) this.b;
    }

    @Override // yg5
    public final void M(bh5 bh5Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        z32 z32Var = chatAttachAlertPhotoLayout.f1;
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        q82Var.b();
        boolean z = q82Var.e;
        boolean z2 = false;
        int M = (z && chatAttachAlertPhotoLayout.j1) ? cm.M(56.0f) : 0;
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, q82Var.s - q82Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        bh5Var.j = z2;
        bh5Var.k = z3;
        bh5Var.l = max;
        bh5Var.m = M;
        bh5Var.n = paddingBottom;
        int i = bh5Var.a;
        while (i <= bh5Var.b) {
            z32Var.b(chatAttachAlertPhotoLayout.g1, cm.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
            int i2 = z32Var.c;
            int i3 = z32Var.b;
            int i4 = z32Var.d;
            int i5 = z32Var.a;
            int i6 = i;
            bh5Var.p(i6, i2, i2, i3, i4, fr1.i(i5, 1, i3, i2 * i5), chatAttachAlertPhotoLayout.x0(i, i2, chatAttachAlertPhotoLayout.h1));
            i = i6 + 1;
        }
    }

    @Override // yg5
    public final float N() {
        int topScrollOffset;
        topScrollOffset = ((ChatAttachAlertPhotoLayout) this.b).getTopScrollOffset();
        return topScrollOffset + r1.d1.c.m;
    }

    @Override // en8
    public final void O() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((zw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // we7
    public final boolean P(de7 de7Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (de7Var != e9Var.c) {
                    he7 he7Var = ((gwb) de7Var).A;
                    we7 we7Var = e9Var.e;
                    if (we7Var != null) {
                        return we7Var.P(de7Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((cq) this.b).f.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(v18.s1, de7Var);
                return true;
        }
    }

    @Override // yg5
    public final int Q() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override // yg5
    public final void R(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = ep7.e1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = a82Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = a82Var.getChildAt(i3);
            if ((childAt instanceof mn8) && (childAt.getTag() instanceof Integer)) {
                q82Var.L((mn8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (q82Var.b() > 30 && d42Var.V0) {
            chatAttachAlertPhotoLayout.f0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.l0();
        d42Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.h0();
        a82Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    public final void S(dl0 dl0Var, cl0 cl0Var) {
        ey4 ey4Var = (ey4) this.b;
        if (ey4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (ey4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        ey4 ey4Var2 = (ey4) this.b;
        wk0 wk0Var = (wk0) ey4Var2.D("androidx.biometric.BiometricFragment");
        if (wk0Var == null) {
            wk0Var = new wk0();
            ef0 ef0Var = new ef0(ey4Var2);
            ef0Var.f(0, wk0Var, "androidx.biometric.BiometricFragment");
            ef0Var.e(true, true);
            ey4Var2.A(true);
            ey4Var2.E();
        }
        dx4 k = wk0Var.k();
        if (k == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        wk0Var.p0.d = dl0Var;
        int a = bee.a(dl0Var, cl0Var);
        if (Build.VERSION.SDK_INT < 30 && a == 15 && cl0Var == null) {
            wk0Var.p0.e = b3f.a();
        } else {
            wk0Var.p0.e = cl0Var;
        }
        boolean R = wk0Var.R();
        hl0 hl0Var = wk0Var.p0;
        if (R) {
            hl0Var.i = wk0Var.q(R.string.confirm_device_credential_password);
        } else {
            hl0Var.i = null;
        }
        if (wk0Var.R() && new al0(new zk0(k)).a(v18.d4) != 0) {
            wk0Var.p0.l = true;
            wk0Var.T();
        } else if (wk0Var.p0.n) {
            wk0Var.o0.postDelayed(new vk0(wk0Var), 600L);
        } else {
            wk0Var.Y();
        }
    }

    @Override // o50
    public final void T(ewe eweVar) {
        yk2 yk2Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new f50(yk2Var, eweVar, (byte) 1));
        }
    }

    public final LongSparseArray U(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override // rba
    public final boolean V0(int i, View view) {
        return false;
    }

    public final boolean X(oa7 oa7Var) {
        lu4 lu4Var = (lu4) this.b;
        ra7 ra7Var = oa7Var.a;
        lu4Var.getClass();
        int i = ra7Var.c;
        String str = ra7Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) lu4Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || lu4Var.P(ra7Var, "android.permission.STATUS_BAR_SERVICE") || lu4Var.P(ra7Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) lu4Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            v0e.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void Y(long j) {
        sf3 sf3Var = (sf3) this.b;
        ud4 ud4Var = sf3Var.o;
        nif.f(j >= 0 || j == -9223372036854775807L);
        ud4Var.b = j;
        ylc ylcVar = sf3Var.q;
        ylcVar.getClass();
        ylcVar.e();
        ylcVar.i.d(null, 4, 0, 0).b();
    }

    public final void Z(le1 le1Var, Thread thread, Throwable th) {
        t23 t23Var = (t23) this.b;
        synchronized (t23Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            l1f.a();
            try {
                try {
                    dwc.a(((d43) t23Var.e.b).b(new r23(t23Var, System.currentTimeMillis(), th, thread, le1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // o50
    public final void a0() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override // e63
    public final void b(Object obj) {
        t43 t43Var = (t43) obj;
        t43Var.getClass();
        ad1 ad1Var = (ad1) this.b;
        if (ad1Var.r() instanceof c18) {
            ad1Var.resumeWith(new cu9(t43Var));
        }
    }

    @Override // o50
    public final void b0(Exception exc) {
        v0e.e("DecoderAudioRenderer", "Audio sink error", exc);
        yk2 yk2Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new c50(yk2Var, exc, (byte) 1));
        }
    }

    @Override // m58
    public final void b1(Object obj) {
        wk0 wk0Var = (wk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (wk0Var.S()) {
                wk0Var.X(wk0Var.q(R.string.fingerprint_not_recognized));
            }
            hl0 hl0Var = wk0Var.p0;
            if (hl0Var.l) {
                Executor executor = hl0Var.b;
                if (executor == null) {
                    executor = new uk0((byte) 1);
                }
                executor.execute(new nk0(wk0Var, (byte) 0));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            hl0 hl0Var2 = wk0Var.p0;
            ew7 ew7Var = hl0Var2.s;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var2.s = ew7Var;
            }
            hl0.f(ew7Var, Boolean.FALSE);
        }
    }

    @Override // yg5, ch5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    public final void c0(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    @Override // us2
    public final void close() {
        ((yr2) this.b).finishFragment();
    }

    @Override // rba
    public final void d(int i, boolean z) {
        zi1 zi1Var = ((xi1) this.b).f;
        zi1Var.H = i;
        zi1Var.d(true);
    }

    public final Object d0(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override // we7
    public final void f(de7 de7Var, boolean z) {
        switch (this.a) {
            case 3:
                if (de7Var instanceof gwb) {
                    ((gwb) de7Var).z.k().c(false);
                }
                we7 we7Var = ((e9) this.b).e;
                if (we7Var != null) {
                    we7Var.f(de7Var, z);
                    break;
                }
                break;
            default:
                ((cq) this.b).g(de7Var);
                break;
        }
    }

    @Override // yg5
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        co9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override // mfa
    public final int g0() {
        return 0;
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        z30 z30Var = (z30) this.b;
        return on6.a0("AccDescrPlayerDuration", null, 2131754801, on6.G(z30Var.v2 / 60, "Minutes", new Object[0]) + ' ' + on6.G(z30Var.v2 % 60, "Seconds", new Object[0]), on6.G(z30Var.w2 / 60, "Minutes", new Object[0]) + ' ' + on6.G(z30Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override // o50
    public final void h(int i) {
        yk2 yk2Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new ce((Object) yk2Var, i, (byte) 5));
        }
    }

    @Override // o50
    public final void h0() {
        ((FfmpegAudioRenderer) this.b).e0 = true;
    }

    @Override // o50
    public final void j(boolean z) {
        yk2 yk2Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new ytc((byte) 3, yk2Var, z));
        }
    }

    @Override // o50
    public final void j0(ewe eweVar) {
        yk2 yk2Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new f50(yk2Var, eweVar, (byte) 0));
        }
    }

    @Override // yg5
    public final Object k(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        int size = arrayList.size();
        if (i < size) {
            return arrayList.get(i);
        }
        int i2 = i - size;
        n15 n15Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
        if (n15Var == null) {
            return null;
        }
        q15[] q15VarArr = n15Var.e;
        if (i2 < q15VarArr.length) {
            return q15VarArr[i2];
        }
        return null;
    }

    @Override // o50
    public final void l(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.l0 = true;
        yk2 yk2Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new ju((Object) yk2Var, j, (byte) 2));
        }
    }

    @Override // jr7
    public final void m(boolean z) {
        aw5 aw5Var;
        aw5 aw5Var2;
        aw5 aw5Var3;
        aw5 aw5Var4;
        pa1 pa1Var = (pa1) this.b;
        pa1Var.finishFragment();
        aw5Var = ((e) pa1Var).parentLayout;
        if (aw5Var != null) {
            aw5Var2 = ((e) pa1Var).parentLayout;
            if (aw5Var2.getFragmentStack().size() >= 2) {
                aw5Var3 = ((e) pa1Var).parentLayout;
                List fragmentStack = aw5Var3.getFragmentStack();
                aw5Var4 = ((e) pa1Var).parentLayout;
                e eVar = (e) fragmentStack.get(aw5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof zw1) {
                    ((zw1) eVar).q6(pa1Var.T, pa1Var.U + 86400, z);
                    return;
                }
                return;
            }
        }
        zw1 zw1Var = pa1Var.R;
        if (zw1Var != null) {
            zw1Var.q6(pa1Var.T, pa1Var.U + 86400, z);
        }
    }

    @Override // mfa
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null || !ug7Var.N3()) {
            return;
        }
        ((z30) this.b).R0(ug7Var, false);
    }

    @Override // ge7
    public final void o(de7 de7Var, he7 he7Var) {
        ((kf1) this.b).f.removeCallbacksAndMessages(de7Var);
    }

    @Override // e63
    public final void onResult(Object obj) {
        a53 a53Var = (a53) obj;
        a53Var.getClass();
        ad1 ad1Var = (ad1) this.b;
        if (ad1Var.r() instanceof c18) {
            ad1Var.resumeWith(a53Var);
        }
    }

    @Override // b2b
    public final void p(boolean z) {
        fo0 fo0Var = ((c91) this.b).X;
        if (fo0Var == null || fo0Var.f == z) {
            return;
        }
        fo0Var.a(z, true);
    }

    @Override // us2
    public final void r(long j) {
        ((yr2) this.b).presentFragment(zw1.ka(j));
    }

    @Override // y73
    public final void r0() {
        ((o73) this.b).e.invalidate();
    }

    @Override // yg5
    public final void s() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.T0();
    }

    @Override // yg5
    public final void t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override // jv1
    public final void u(String str) {
        ((zw1) ((ap0) this.b).c).wa(str, false);
    }

    @Override // yg5
    public final void v(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        q82Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = q82Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        q82Var.b();
        boolean z2 = q82Var.f;
        z32 z32Var = chatAttachAlertPhotoLayout.b1;
        z32Var.b(chatAttachAlertPhotoLayout.g1, cm.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
        chatAttachAlertPhotoLayout.Z0 = z32Var.c;
        z42 z42Var = chatAttachAlertPhotoLayout.U;
        z42Var.x1(i);
        int i5 = z32Var.d;
        int i6 = z32Var.e;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        if (a82Var.getPaddingLeft() != i5 || a82Var.getPaddingRight() != i6) {
            a82Var.setPadding(i5, a82Var.getPaddingTop(), i6, a82Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    q82Var.j(i4, i);
                } else {
                    q82Var.s(i4);
                }
            } else if (z2) {
                q82Var.i(i);
            }
        }
        int x0 = chatAttachAlertPhotoLayout.x0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (x0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = x0;
            q82Var.g(q82Var.b() - 1);
        }
        boolean z3 = q82Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        z42Var.g1(i3, Math.round(f3) - a82Var.getPaddingTop());
    }

    @Override // yg5
    public final boolean x(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        if (!chatAttachAlertPhotoLayout.K0 || chatAttachAlertPhotoLayout.k1 || chatAttachAlertPhotoLayout.o1 == null || chatAttachAlertPhotoLayout.g1 <= 0 || chatAttachAlertPhotoLayout.q0 || chatAttachAlertPhotoLayout.s0 || chatAttachAlertPhotoLayout.f0) {
            return false;
        }
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        return (d42Var.Q || d42Var.K1 != chatAttachAlertPhotoLayout || d42Var.L1 != null || a82Var.getTranslationY() != 0.0f || a82Var.getFastScroll().n || a82Var.getFastScroll().p0 || PhotoViewer.q0().V0()) ? false : true;
    }

    @Override // o50
    public final void x0(long j, int i, long j2) {
        yk2 yk2Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new e50((Object) yk2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // us2
    public final void y() {
        yr2 yr2Var = (yr2) this.b;
        fo0 fo0Var = yr2Var.a;
        vs2 vs2Var = yr2Var.w;
        fo0Var.a(vs2Var.n && vs2Var.l == 0, true);
        yr2Var.d.k3.O(true);
    }

    @Override // o50
    public final void C() {
    }

    @Override // y73
    public final void X0() {
    }

    @Override // rba
    public final void e() {
    }

    @Override // o50
    public final void s0() {
    }

    @Override // mfa
    public final void w() {
    }

    @Override // y73
    public final void F0(boolean z) {
    }

    @Override // y73
    public final void N0(boolean z) {
    }

    @Override // rba
    public final void a(float f2) {
    }

    @Override // en8
    public final void i(ArrayList arrayList) {
    }

    @Override // jv1
    public final void z(int i) {
    }

    public /* synthetic */ y2a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jv1
    public final void q(boolean z, boolean z2) {
    }

    public /* synthetic */ y2a(byte b, boolean z) {
        this.a = b;
    }

    public y2a(LaunchActivity launchActivity, Executor executor, wee weeVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            nn6.k("FragmentActivity must not be null.");
            throw null;
        }
        if (executor != null) {
            ey4 s = launchActivity.s();
            hl0 hl0Var = (hl0) new d99(launchActivity).t(hl0.class);
            this.b = s;
            hl0Var.b = executor;
            hl0Var.c = weeVar;
            return;
        }
        nn6.k("Executor must not be null.");
        throw null;
    }
}
