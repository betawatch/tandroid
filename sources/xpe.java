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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xpe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xpe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0267, code lost:
    
        if ((r11 - r9.p) < (r15 ? 16 : 33)) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0484 A[Catch: all -> 0x049d, TRY_LEAVE, TryCatch #7 {all -> 0x049d, blocks: (B:161:0x047d, B:163:0x0484), top: B:160:0x047d }] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04a7  */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View e;
        ?? r16;
        boolean z;
        ywe yweVar;
        yr3 yr3Var;
        boolean z2;
        boolean z3;
        EditTextBoldCursor editTextBoldCursor;
        ywe yweVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z4 = true;
        ?? r7 = 1;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                zpe zpeVar = (zpe) this.b;
                zpeVar.e = false;
                HashMap hashMap = zpeVar.a;
                ArrayList arrayList = zpeVar.c;
                ArrayList arrayList2 = zpeVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (zpeVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(zpeVar, zpeVar.d);
                }
                int i = 0;
                while (i < arrayList2.size()) {
                    ype ypeVar = (ype) arrayList2.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (ypeVar.a.equals(((ype) arrayList.get(i2)).a)) {
                                arrayList2.remove(i);
                                arrayList.remove(i2);
                                i--;
                            } else {
                                i2++;
                            }
                        }
                    }
                    i++;
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    zpeVar.addView((View) arrayList2.get(i3), hyg.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    zpeVar.removeView((View) arrayList.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < zpeVar.getChildCount(); i5++) {
                    ype ypeVar2 = (ype) zpeVar.getChildAt(i5);
                    hashMap.put(ypeVar2.a, ypeVar2);
                }
                arrayList2.clear();
                arrayList.clear();
                zpeVar.e = true;
                an.i3(new xpe(zpeVar, z5 ? 1 : 0), 700L);
                Runnable runnable = zpeVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 2:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 3:
                n8a n8aVar = (n8a) this.b;
                n8aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = n8aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    n8aVar.b.dispose();
                    n8aVar.b = null;
                }
                Surface surface = n8aVar.c;
                if (surface != null) {
                    surface.release();
                    n8aVar.c = null;
                    return;
                }
                return;
            case 4:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 5:
                TextView[] textViewArr = ((fre) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 6:
                TextView[] textViewArr2 = ((fre) ((x32) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 7:
                jre jreVar = (jre) this.b;
                if (jreVar.getVisibility() == 0) {
                    jreVar.a();
                    return;
                }
                return;
            case 8:
                sre sreVar = (sre) this.b;
                sreVar.e = Bitmap.createBitmap(sreVar.getMeasuredWidth(), sreVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(sreVar.e).drawText(sreVar.d, sreVar.getMeasuredWidth() / 2, (int) ((sreVar.getMeasuredHeight() / 2) - ((sreVar.a.ascent() + sreVar.a.descent()) / 2.0f)), sreVar.a);
                sreVar.postInvalidate();
                return;
            case 9:
                ate ateVar = (ate) this.b;
                if (ateVar.v0) {
                    return;
                }
                ateVar.setVisibility(8);
                ateVar.s();
                ate ateVar2 = ateVar.a.h;
                if (ateVar2 != null) {
                    an.F2(ateVar2);
                    lk4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 10:
                ((ive) this.b).a();
                return;
            case 11:
                wve wveVar = (wve) this.b;
                za zaVar = wveVar.c;
                if (zaVar == null || zaVar.getScrollState() != 0) {
                    return;
                }
                qce z0 = wveVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = wveVar.e(wveVar.c.i3)) != null) {
                    vh6 vh6Var = wveVar.c.i3;
                    vh6Var.getClass();
                    int i6 = new int[]{0, bo9.y(e) - vh6Var.E()}[1];
                    if (i6 != 0) {
                        wveVar.c.C0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                dd ddVar = (dd) this.b;
                gf9 gf9Var = (gf9) ddVar.c;
                ff9 ff9Var = (ff9) ddVar.b;
                if (ff9Var != null) {
                    gf9Var.a(ff9Var);
                    gf9Var.D = 0.0f;
                    ddVar.b = null;
                    ddVar.invalidate();
                    return;
                }
                return;
            case 13:
                xwe xweVar = (xwe) this.b;
                zwe[] zweVarArr = xweVar.f;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        b = 0;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    r16 = false;
                    z = true;
                }
                if (zweVarArr.length != 0) {
                    if (xweVar.m == null) {
                        try {
                            xweVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z = true;
                            r16 = false;
                            try {
                                lk4.g(e, z);
                                for (zwe zweVar : zweVarArr) {
                                    zweVar.a.post(new xpe(zweVar, (byte) 14));
                                }
                                xweVar.g.set(false);
                                if (r16 == false) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                b = r16;
                                xweVar.g.set(false);
                                if (b != 0) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = zweVarArr.length;
                    int i7 = 0;
                    boolean z6 = false;
                    boolean z7 = false;
                    while (i7 < length) {
                        zwe zweVar2 = zweVarArr[i7];
                        ywe yweVar3 = zweVar2.e;
                        if (zweVar2.c && yweVar3 != null) {
                            boolean z8 = yweVar3.c;
                            z7 |= z8;
                            if (!z8) {
                                yweVar2 = yweVar3;
                            }
                        }
                        i7++;
                        z6 |= (!zweVar2.c || zweVar2.d || yweVar3 == null) ? false : true;
                    }
                    if (!z6) {
                        break;
                    }
                    Trace.beginSection(z7 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = xweVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
                        xweVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = xweVar.i;
                        EGLSurface eGLSurface = xweVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, xweVar.j);
                        if (yweVar2 != null) {
                            try {
                                long j = xweVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    yr3 yr3Var2 = xweVar.m;
                                    int i8 = xweVar.c;
                                    yr3Var2.c(i8, i8, yweVar2.a, yweVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    xweVar.q = uptimeMillis;
                                    xweVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z = true;
                                r16 = true;
                                lk4.g(e, z);
                                while (r1 < r0) {
                                }
                                xweVar.g.set(false);
                                if (r16 == false) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                xweVar.g.set(false);
                                if (b != 0) {
                                }
                                throw th;
                            }
                        }
                        int length2 = zweVarArr.length;
                        int i9 = 0;
                        boolean z9 = false;
                        boolean z10 = false;
                        while (i9 < length2) {
                            zwe zweVar3 = zweVarArr[i9];
                            if (zweVar3.c && ((yweVar = zweVar3.e) != null || !zweVar3.i)) {
                                EGLSurface eGLSurface2 = zweVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(xweVar.i, xweVar.l, zweVar3.b, new int[]{12344}, 0);
                                    zweVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (zweVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(xweVar.i, eGLSurface2, eGLSurface2, xweVar.j)) {
                                    EGL14.eglSwapInterval(xweVar.i, 0);
                                    if (EGL14.eglQuerySurface(xweVar.i, zweVar3.h, 12375, xweVar.h, 0) && EGL14.eglQuerySurface(xweVar.i, zweVar3.h, 12374, xweVar.h, r7)) {
                                        int i10 = zweVar3.f;
                                        int[] iArr = xweVar.h;
                                        int i11 = iArr[0];
                                        boolean z11 = (i10 == i11 && zweVar3.g == iArr[r7]) ? false : r7;
                                        zweVar3.f = i11;
                                        zweVar3.g = iArr[r7];
                                        if (yweVar == null) {
                                            if (zweVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, 0);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(xweVar.i, zweVar3.h) && zweVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                zweVar3.i = r7;
                                            }
                                        } else if (z11 || yweVar.c || zweVar3.j || zweVar3.i || zweVar3.k != xweVar.r || zweVar3.l != 1.0f) {
                                            yr3 yr3Var3 = xweVar.m;
                                            z9 = z9;
                                            z10 = z10;
                                            if (yweVar.c) {
                                                if (yweVar.d) {
                                                    yr3Var = xweVar.n;
                                                    yr3Var.c(378, 378, yweVar.a, yweVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z3 = r7;
                                                    z2 = z10;
                                                } else {
                                                    yr3 yr3Var4 = xweVar.o;
                                                    if (yr3Var4 == null) {
                                                        yr3Var4 = new yr3(xweVar.a, 2);
                                                        yr3Var4.C = xweVar.d;
                                                        xweVar.o = yr3Var4;
                                                    }
                                                    yr3Var = yr3Var4;
                                                    int i12 = xweVar.c;
                                                    yr3Var.c(i12, i12, yweVar.a, yweVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z2 = r7;
                                                    z3 = z9;
                                                }
                                                yr3Var3 = yr3Var;
                                                z9 = z3;
                                                z10 = z2;
                                            }
                                            yr3Var3.d(1.0f, 0.0f, zweVar3.f, zweVar3.g);
                                            if (!EGL14.eglSwapBuffers(xweVar.i, zweVar3.h) && zweVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            zweVar3.i = false;
                                            zweVar3.k = xweVar.r;
                                            zweVar3.l = 1.0f;
                                            zweVar3.j = yweVar.c;
                                            zweVar3.d = true;
                                        }
                                    } else if (zweVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (zweVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i9++;
                            r7 = 1;
                            z9 = z9;
                            z10 = z10;
                        }
                        xweVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z = true;
                        r16 = true;
                    } catch (Throwable th4) {
                        th = th4;
                        b = 1;
                    }
                    Trace.endSection();
                    return;
                }
                xweVar.g.set(false);
                return;
            case 14:
                zwe zweVar4 = (zwe) this.b;
                axe axeVar = zweVar4.a;
                if (axeVar.e == zweVar4) {
                    axeVar.n = false;
                    axeVar.a();
                    return;
                }
                return;
            case 15:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 16:
                tye tyeVar = (tye) this.b;
                boolean z12 = tyeVar.h != -1;
                if (!z12 && !tyeVar.s) {
                    tyeVar.c = tyeVar.c();
                    tyeVar.d = 0.0f;
                }
                if (!z12 && !tyeVar.s && tyeVar.e <= 1.001f) {
                    z4 = false;
                }
                eue eueVar = tyeVar.b;
                float f = tyeVar.c;
                float f2 = tyeVar.d;
                eueVar.r = f;
                eueVar.s = f2;
                eueVar.w = z4;
                eueVar.x = z4;
                return;
            case 17:
                yye yyeVar = (yye) this.b;
                yyeVar.removeSelfFromStack();
                Runnable runnable2 = yyeVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                ((mk) this.b).requestLayout();
                return;
            case 19:
                c0f c0fVar = (c0f) this.b;
                if (c0fVar.X && (editTextBoldCursor = c0fVar.h) != null && editTextBoldCursor.isAttachedToWindow() && c0fVar.h.hasWindowFocus()) {
                    c0fVar.h.requestFocus();
                    if (an.J3(c0fVar.h)) {
                        c0fVar.X = false;
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((i0f) this.b).h0();
                return;
            case 21:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (w0f.a.matcher(str).matches()) {
                                new File(h, str).delete();
                            }
                        }
                    }
                    File file = new File(h, "rasterized/wallpaper");
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            file2.delete();
                        }
                    }
                    file.delete();
                    sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
                    return;
                } catch (Throwable th5) {
                    lk4.g(th5, true);
                    return;
                }
            case 22:
                ((WallpapersListActivity) this.b).M0(false);
                return;
            case 23:
                q5e q5eVar = (q5e) ((tjd) this.b).b;
                long j2 = q5eVar.e;
                LinkedHashMap linkedHashMap = ie3.a;
                synchronized (ie3.class) {
                }
                Locale locale = Locale.US;
                pe4 pe4Var = new pe4("Muxer error", new IllegalStateException(g09.n(j2, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                ng3 ng3Var = q5eVar.o;
                if (ng3Var == null) {
                    q5eVar.m.Z0(new qe4().a(), pe4Var);
                    return;
                }
                u5e u5eVar = ng3Var.q;
                u5eVar.getClass();
                u5eVar.c(pe4Var);
                return;
            case 24:
                ((u2f) this.b).invalidateSelf();
                return;
            case 25:
                a3f a3fVar = (a3f) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += a3f.m0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += a3f.m0(file4, null);
                }
                long j3 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                an.h3(new m50(a3fVar, j3, file5.exists() ? a3f.m0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 26:
                ((a4f) ((j46) ((jb) this.b).b).b).w.c();
                return;
            case 27:
                ((w3f) this.b).d(false, true);
                return;
            case 28:
                c4f c4fVar = (c4f) this.b;
                an.i3(new b4f(c4fVar.a, c4fVar.b, b), 500L);
                return;
            default:
                g6f.s((c6f) this.b);
                return;
        }
    }
}
