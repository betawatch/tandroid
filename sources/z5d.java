// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.os.Trace;
import android.transition.TransitionManager;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z5d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        akd akdVar = (akd) this.b;
        File databasePath = a.b.getDatabasePath("webview.db");
        long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
        File databasePath2 = a.b.getDatabasePath("webviewCache.db");
        if (databasePath2 != null && databasePath2.exists()) {
            length += databasePath2.length();
        }
        File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
        if (file.exists()) {
            length += akd.l0(file, Boolean.FALSE);
        }
        File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
        if (file2.exists()) {
            length += akd.l0(file2, null);
        }
        File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
        cn.g3(new o50(akdVar, length, file3.exists() ? akd.l0(file3, Boolean.TRUE) : 0L, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x01c1, code lost:
    
        if ((r10 - r7.p) < (r14 ? 16 : 33)) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03dc A[Catch: all -> 0x03f5, TRY_LEAVE, TryCatch #1 {all -> 0x03f5, blocks: (B:259:0x03d5, B:261:0x03dc), top: B:258:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03ff  */
    /* JADX WARN: Type inference failed for: r5v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v39 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        boolean z;
        vdd vddVar;
        vdd vddVar2;
        ds3 ds3Var;
        boolean z2;
        boolean z3;
        EditTextBoldCursor editTextBoldCursor;
        vdd vddVar3 = null;
        boolean z4 = true;
        r5 = true;
        r5 = true;
        boolean z5 = true;
        ?? r5 = 1;
        z4 = true;
        boolean z6 = true;
        int i = 0;
        switch (this.a) {
            case 0:
                h6d h6dVar = ((w5d) this.b).b;
                h6dVar.O0.e();
                z6d.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                h6dVar.c0.setCornerRadius(-1.0f);
                h6dVar.g0.d.e();
                h6dVar.h0.d.e();
                h6dVar.f0.e();
                h6dVar.b();
                h6dVar.x0.d();
                z6d.W = false;
                h6dVar.H0 = false;
                h6d.p1 = null;
                a7d.d();
                return;
            case 1:
                f6d f6dVar = (f6d) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!f6dVar.a.q0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 2:
                v6d v6dVar = (v6d) this.b;
                v6dVar.e = false;
                HashMap hashMap = v6dVar.a;
                ArrayList arrayList = v6dVar.c;
                ArrayList arrayList2 = v6dVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (v6dVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(v6dVar, v6dVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    u6d u6dVar = (u6d) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (u6dVar.a.equals(((u6d) arrayList.get(i3)).a)) {
                                arrayList2.remove(i2);
                                arrayList.remove(i3);
                                i2--;
                            } else {
                                i3++;
                            }
                        }
                    }
                    i2++;
                }
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    v6dVar.addView((View) arrayList2.get(i4), eff.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    v6dVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                while (i < v6dVar.getChildCount()) {
                    u6d u6dVar2 = (u6d) v6dVar.getChildAt(i);
                    hashMap.put(u6dVar2.a, u6dVar2);
                    i++;
                }
                arrayList2.clear();
                arrayList.clear();
                v6dVar.e = true;
                cn.h3(new z5d(v6dVar, (byte) 2), 700L);
                Runnable runnable = v6dVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 4:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 5:
                t8a t8aVar = (t8a) this.b;
                t8aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = t8aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    t8aVar.b.dispose();
                    t8aVar.b = null;
                }
                Surface surface = t8aVar.c;
                if (surface != null) {
                    surface.release();
                    t8aVar.c = null;
                    return;
                }
                return;
            case 6:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 7:
                TextView[] textViewArr = ((b8d) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 8:
                TextView[] textViewArr2 = ((b8d) ((d42) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 9:
                g8d g8dVar = (g8d) this.b;
                if (g8dVar.getVisibility() == 0) {
                    g8dVar.a();
                    return;
                }
                return;
            case 10:
                p8d p8dVar = (p8d) this.b;
                p8dVar.e = Bitmap.createBitmap(p8dVar.getMeasuredWidth(), p8dVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(p8dVar.e).drawText(p8dVar.d, p8dVar.getMeasuredWidth() / 2, (int) ((p8dVar.getMeasuredHeight() / 2) - ((p8dVar.a.ascent() + p8dVar.a.descent()) / 2.0f)), p8dVar.a);
                p8dVar.postInvalidate();
                return;
            case 11:
                x9d x9dVar = (x9d) this.b;
                if (x9dVar.v0) {
                    return;
                }
                x9dVar.setVisibility(8);
                x9dVar.s();
                x9d x9dVar2 = x9dVar.a.h;
                if (x9dVar2 != null) {
                    cn.F2(x9dVar2);
                    rk4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 12:
                ((fcd) this.b).a();
                return;
            case 13:
                tcd tcdVar = (tcd) this.b;
                za zaVar = tcdVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                ptc z0 = tcdVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = tcdVar.e(tcdVar.c.i3)) != null) {
                    bi6 bi6Var = tcdVar.c.i3;
                    bi6Var.getClass();
                    int i6 = new int[]{0, go9.y(e) - bi6Var.E()}[1];
                    if (i6 != 0) {
                        tcdVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                dd ddVar = (dd) this.b;
                lf9 lf9Var = (lf9) ddVar.c;
                kf9 kf9Var = (kf9) ddVar.b;
                if (kf9Var != null) {
                    lf9Var.a(kf9Var);
                    lf9Var.D = 0.0f;
                    ddVar.b = null;
                    ddVar.invalidate();
                    return;
                }
                return;
            case 15:
                udd uddVar = (udd) this.b;
                wdd[] wddVarArr = uddVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                        z4 = true;
                    }
                    if (wddVarArr.length != 0) {
                        if (uddVar.m == null) {
                            try {
                                uddVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = false;
                                try {
                                    rk4.g(e, z4);
                                    for (wdd wddVar : wddVarArr) {
                                        wddVar.a.post(new z5d(wddVar, (byte) 16));
                                    }
                                    uddVar.g.set(false);
                                    if (!z) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    z6 = z;
                                    uddVar.g.set(false);
                                    if (z6) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = wddVarArr.length;
                        int i7 = 0;
                        boolean z7 = false;
                        boolean z8 = false;
                        while (i7 < length) {
                            wdd wddVar2 = wddVarArr[i7];
                            vdd vddVar4 = wddVar2.e;
                            if (wddVar2.c && vddVar4 != null) {
                                boolean z9 = vddVar4.c;
                                z8 |= z9;
                                if (!z9) {
                                    vddVar3 = vddVar4;
                                }
                            }
                            i7++;
                            z7 |= (!wddVar2.c || wddVar2.d || vddVar4 == null) ? false : true;
                        }
                        if (!z7) {
                            vddVar = vddVar3;
                            break;
                        } else {
                            vddVar = vddVar3;
                        }
                        Trace.beginSection(z8 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = uddVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                            uddVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = uddVar.i;
                            EGLSurface eGLSurface = uddVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, uddVar.j);
                            if (vddVar != null) {
                                try {
                                    long j = uddVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        ds3 ds3Var2 = uddVar.m;
                                        int i8 = uddVar.c;
                                        ds3Var2.c(i8, i8, vddVar.a, vddVar.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        uddVar.q = uptimeMillis;
                                        uddVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    rk4.g(e, z4);
                                    while (r1 < r0) {
                                    }
                                    uddVar.g.set(false);
                                    if (!z) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    uddVar.g.set(false);
                                    if (z6) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = wddVarArr.length;
                            int i9 = 0;
                            boolean z10 = false;
                            boolean z11 = false;
                            while (i9 < length2) {
                                wdd wddVar3 = wddVarArr[i9];
                                if (wddVar3.c && ((vddVar2 = wddVar3.e) != null || !wddVar3.i)) {
                                    EGLSurface eGLSurface2 = wddVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(uddVar.i, uddVar.l, wddVar3.b, new int[]{12344}, 0);
                                        wddVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (wddVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(uddVar.i, eGLSurface2, eGLSurface2, uddVar.j)) {
                                        EGL14.eglSwapInterval(uddVar.i, 0);
                                        if (EGL14.eglQuerySurface(uddVar.i, wddVar3.h, 12375, uddVar.h, 0) && EGL14.eglQuerySurface(uddVar.i, wddVar3.h, 12374, uddVar.h, r5)) {
                                            int i10 = wddVar3.f;
                                            int[] iArr = uddVar.h;
                                            int i11 = iArr[0];
                                            boolean z12 = (i10 == i11 && wddVar3.g == iArr[r5]) ? false : r5;
                                            wddVar3.f = i11;
                                            wddVar3.g = iArr[r5];
                                            if (vddVar2 == null) {
                                                if (wddVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(uddVar.i, wddVar3.h) && wddVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    wddVar3.i = r5;
                                                }
                                            } else if (z12 || vddVar2.c || wddVar3.j || wddVar3.i || wddVar3.k != uddVar.r || wddVar3.l != 1.0f) {
                                                ds3 ds3Var3 = uddVar.m;
                                                z10 = z10;
                                                z11 = z11;
                                                if (vddVar2.c) {
                                                    if (vddVar2.d) {
                                                        ds3Var = uddVar.n;
                                                        ds3Var.c(378, 378, vddVar2.a, vddVar2.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z3 = r5;
                                                        z2 = z11;
                                                    } else {
                                                        ds3 ds3Var4 = uddVar.o;
                                                        if (ds3Var4 == null) {
                                                            ds3Var4 = new ds3(uddVar.a, 2);
                                                            ds3Var4.C = uddVar.d;
                                                            uddVar.o = ds3Var4;
                                                        }
                                                        ds3Var = ds3Var4;
                                                        int i12 = uddVar.c;
                                                        ds3Var.c(i12, i12, vddVar2.a, vddVar2.b, 0.0f, z11 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z2 = r5;
                                                        z3 = z10;
                                                    }
                                                    ds3Var3 = ds3Var;
                                                    z10 = z3;
                                                    z11 = z2;
                                                }
                                                ds3Var3.d(1.0f, 0.0f, wddVar3.f, wddVar3.g);
                                                if (!EGL14.eglSwapBuffers(uddVar.i, wddVar3.h) && wddVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                wddVar3.i = false;
                                                wddVar3.k = uddVar.r;
                                                wddVar3.l = 1.0f;
                                                wddVar3.j = vddVar2.c;
                                                wddVar3.d = true;
                                            }
                                        } else if (wddVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (wddVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r5 = 1;
                                z10 = z10;
                                z11 = z11;
                            }
                            uddVar.g.set(false);
                        } catch (RuntimeException e5) {
                            e = e5;
                            z4 = true;
                            z = true;
                        } catch (Throwable th3) {
                            th = th3;
                            z6 = true;
                        }
                        Trace.endSection();
                        return;
                    }
                    uddVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    z6 = false;
                }
                break;
            case 16:
                wdd wddVar4 = (wdd) this.b;
                xdd xddVar = wddVar4.a;
                if (xddVar.e == wddVar4) {
                    xddVar.n = false;
                    xddVar.a();
                    return;
                }
                return;
            case 17:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 18:
                rfd rfdVar = (rfd) this.b;
                boolean z13 = rfdVar.h != -1;
                if (!z13 && !rfdVar.s) {
                    rfdVar.c = rfdVar.c();
                    rfdVar.d = 0.0f;
                }
                if (!z13 && !rfdVar.s && rfdVar.e <= 1.001f) {
                    z5 = false;
                }
                bbd bbdVar = rfdVar.b;
                float f = rfdVar.c;
                float f2 = rfdVar.d;
                bbdVar.r = f;
                bbdVar.s = f2;
                bbdVar.w = z5;
                bbdVar.x = z5;
                return;
            case 19:
                wfd wfdVar = (wfd) this.b;
                wfdVar.removeSelfFromStack();
                Runnable runnable2 = wfdVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 20:
                ((nk) this.b).requestLayout();
                return;
            case 21:
                ahd ahdVar = (ahd) this.b;
                if (ahdVar.X && (editTextBoldCursor = ahdVar.h) != null && editTextBoldCursor.isAttachedToWindow() && ahdVar.h.hasWindowFocus()) {
                    ahdVar.h.requestFocus();
                    if (cn.I3(ahdVar.h)) {
                        ahdVar.X = false;
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ((ghd) this.b).g0();
                return;
            case 23:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (uhd.a.matcher(str).matches()) {
                                new File(h, str).delete();
                            }
                        }
                    }
                    File file = new File(h, "rasterized/wallpaper");
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        int length3 = listFiles.length;
                        while (i < length3) {
                            listFiles[i].delete();
                            i++;
                        }
                    }
                    file.delete();
                    sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
                    return;
                } catch (Throwable th5) {
                    rk4.g(th5, true);
                    return;
                }
            case 24:
                ((WallpapersListActivity) this.b).M0(false);
                return;
            case 25:
                qmc qmcVar = (qmc) ((p0c) this.b).b;
                long j2 = qmcVar.e;
                LinkedHashMap linkedHashMap = pe3.a;
                synchronized (pe3.class) {
                }
                Locale locale = Locale.US;
                ve4 ve4Var = new ve4("Muxer error", new IllegalStateException(k09.n(j2, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                ug3 ug3Var = qmcVar.o;
                if (ug3Var == null) {
                    qmcVar.m.E(new we4().a(), ve4Var);
                    return;
                }
                umc umcVar = ug3Var.q;
                umcVar.getClass();
                umcVar.c(ve4Var);
                return;
            case 26:
                ((tjd) this.b).invalidateSelf();
                return;
            case 27:
                a();
                return;
            case 28:
                ((bld) ((r46) ((jb) this.b).b).b).w.c();
                return;
            default:
                ((xkd) this.b).d(false, true);
                return;
        }
    }
}
