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
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zoc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zoc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        z4d.s((w4d) this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b() {
        w4d w4dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        y4d y4dVar = (y4d) this.b;
        int i = y4dVar.a;
        long j = y4dVar.c;
        Iterator it = z4d.a.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                w4dVar = null;
                break;
            }
            w4dVar = (w4d) it.next();
            if (w4dVar.b == i && !w4dVar.k && w4dVar.z != 0) {
                if (j == 0) {
                    if (w4dVar.l == y4dVar.b && w4dVar.d > 0) {
                        break;
                    }
                } else if (w4dVar.o && w4dVar.n == j) {
                    break;
                }
            }
        }
        if (w4dVar == null) {
            z4d.F();
            return;
        }
        int i2 = w4dVar.b;
        if (j != 0) {
            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
            getprofilewidgetpublicdata.bot = ef7.s1(i2).o1(j);
            getprofilewidgetpublicdata.hash = y4dVar.d;
            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
        } else {
            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
            tL_messages_getWidgetPublicData2.peer = ef7.s1(i2).j1(w4dVar.c);
            tL_messages_getWidgetPublicData2.msg_id = w4dVar.d;
            tL_messages_getWidgetPublicData2.hash = y4dVar.d;
            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
        }
        y4dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new pt9(y4dVar, (byte) 28));
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x022d, code lost:
    
        if ((r11 - r9.p) < (r15 ? 16 : 33)) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r2.l != false) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x044a A[Catch: all -> 0x0463, TRY_LEAVE, TryCatch #0 {all -> 0x0463, blocks: (B:159:0x0443, B:161:0x044a), top: B:158:0x0443 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x046d  */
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
        wvc wvcVar;
        gm3 gm3Var;
        boolean z2;
        boolean z3;
        wvc wvcVar2 = null;
        byte b = 1;
        r7 = true;
        r7 = true;
        boolean z4 = true;
        ?? r7 = 1;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                bpc bpcVar = (bpc) this.b;
                bpcVar.e = false;
                HashMap hashMap = bpcVar.a;
                ArrayList arrayList = bpcVar.c;
                ArrayList arrayList2 = bpcVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (bpcVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(bpcVar, bpcVar.d);
                }
                int i = 0;
                while (i < arrayList2.size()) {
                    apc apcVar = (apc) arrayList2.get(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < arrayList.size()) {
                            if (apcVar.a.equals(((apc) arrayList.get(i2)).a)) {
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
                    bpcVar.addView((View) arrayList2.get(i3), rwe.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    bpcVar.removeView((View) arrayList.get(i4));
                }
                hashMap.clear();
                for (int i5 = 0; i5 < bpcVar.getChildCount(); i5++) {
                    apc apcVar2 = (apc) bpcVar.getChildAt(i5);
                    hashMap.put(apcVar2.a, apcVar2);
                }
                arrayList2.clear();
                arrayList.clear();
                bpcVar.e = true;
                hl.e3(new zoc(bpcVar, z5 ? 1 : 0), 700L);
                Runnable runnable = bpcVar.h;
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
                kv9 kv9Var = (kv9) this.b;
                kv9Var.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = kv9Var.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    kv9Var.b.dispose();
                    kv9Var.b = null;
                }
                Surface surface = kv9Var.c;
                if (surface != null) {
                    surface.release();
                    kv9Var.c = null;
                    return;
                }
                return;
            case 4:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 5:
                TextView[] textViewArr = ((hqc) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 6:
                TextView[] textViewArr2 = ((hqc) ((eb2) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 7:
                lqc lqcVar = (lqc) this.b;
                if (lqcVar.getVisibility() == 0) {
                    lqcVar.a();
                    return;
                }
                return;
            case 8:
                uqc uqcVar = (uqc) this.b;
                uqcVar.e = Bitmap.createBitmap(uqcVar.getMeasuredWidth(), uqcVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(uqcVar.e).drawText(uqcVar.d, uqcVar.getMeasuredWidth() / 2, (int) ((uqcVar.getMeasuredHeight() / 2) - ((uqcVar.a.ascent() + uqcVar.a.descent()) / 2.0f)), uqcVar.a);
                uqcVar.postInvalidate();
                return;
            case 9:
                zrc zrcVar = (zrc) this.b;
                if (zrcVar.q0) {
                    return;
                }
                zrcVar.setVisibility(8);
                zrcVar.s();
                zrc zrcVar2 = zrcVar.a.h;
                if (zrcVar2 != null) {
                    hl.C2(zrcVar2);
                    Log.d("VoiceLive", "overlay removed");
                    return;
                }
                return;
            case 10:
                ((huc) this.b).a();
                return;
            case 11:
                vuc vucVar = (vuc) this.b;
                wa waVar = vucVar.c;
                if (waVar == null || waVar.getScrollState() != 0) {
                    return;
                }
                odc q0 = vucVar.j.q0();
                if ((q0 == null || q0.getScrollState() == 0) && (e = vucVar.e(vucVar.c.f3)) != null) {
                    e76 e76Var = vucVar.c.f3;
                    e76Var.getClass();
                    int i6 = new int[]{0, fb9.y(e) - e76Var.E()}[1];
                    if (i6 != 0) {
                        vucVar.c.z0(0, i6, null);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                xm4 xm4Var = (xm4) this.b;
                g29 g29Var = (g29) xm4Var.b;
                f29 f29Var = (f29) xm4Var.c;
                if (f29Var != null) {
                    g29Var.a(f29Var);
                    g29Var.D = 0.0f;
                    xm4Var.c = null;
                    xm4Var.invalidate();
                    return;
                }
                return;
            case 13:
                vvc vvcVar = (vvc) this.b;
                xvc[] xvcVarArr = vvcVar.f;
                try {
                    try {
                    } catch (RuntimeException e2) {
                        e = e2;
                        r16 = false;
                        z = true;
                    }
                    if (xvcVarArr.length != 0) {
                        if (vvcVar.m == null) {
                            try {
                                vvcVar.a();
                            } catch (RuntimeException e3) {
                                e = e3;
                                z = true;
                                r16 = false;
                                try {
                                    ed4.g(e, z);
                                    for (xvc xvcVar : xvcVarArr) {
                                        xvcVar.a.post(new zoc(xvcVar, (byte) 14));
                                    }
                                    vvcVar.g.set(false);
                                    if (r16 == false) {
                                        return;
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    b = r16;
                                    vvcVar.g.set(false);
                                    if (b != 0) {
                                        Trace.endSection();
                                    }
                                    throw th;
                                }
                            }
                        }
                        long uptimeMillis = SystemClock.uptimeMillis();
                        int length = xvcVarArr.length;
                        int i7 = 0;
                        boolean z6 = false;
                        boolean z7 = false;
                        while (i7 < length) {
                            xvc xvcVar2 = xvcVarArr[i7];
                            wvc wvcVar3 = xvcVar2.e;
                            if (xvcVar2.c && wvcVar3 != null) {
                                boolean z8 = wvcVar3.c;
                                z7 |= z8;
                                if (!z8) {
                                    wvcVar2 = wvcVar3;
                                }
                            }
                            i7++;
                            z6 |= (!xvcVar2.c || xvcVar2.d || wvcVar3 == null) ? false : true;
                        }
                        if (!z6) {
                            break;
                        }
                        Trace.beginSection(z7 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                        try {
                            float min = vvcVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r2) / 1000.0f);
                            vvcVar.p = uptimeMillis;
                            EGLDisplay eGLDisplay = vvcVar.i;
                            EGLSurface eGLSurface = vvcVar.k;
                            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, vvcVar.j);
                            if (wvcVar2 != null) {
                                try {
                                    long j = vvcVar.q;
                                    if (j == 0 || uptimeMillis - j >= 33) {
                                        gm3 gm3Var2 = vvcVar.m;
                                        int i8 = vvcVar.c;
                                        gm3Var2.c(i8, i8, wvcVar2.a, wvcVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                        vvcVar.q = uptimeMillis;
                                        vvcVar.r++;
                                    }
                                } catch (RuntimeException e4) {
                                    e = e4;
                                    z = true;
                                    r16 = true;
                                    ed4.g(e, z);
                                    while (r1 < r0) {
                                    }
                                    vvcVar.g.set(false);
                                    if (r16 == false) {
                                    }
                                    Trace.endSection();
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    vvcVar.g.set(false);
                                    if (b != 0) {
                                    }
                                    throw th;
                                }
                            }
                            int length2 = xvcVarArr.length;
                            int i9 = 0;
                            boolean z9 = false;
                            boolean z10 = false;
                            while (i9 < length2) {
                                xvc xvcVar3 = xvcVarArr[i9];
                                if (xvcVar3.c && ((wvcVar = xvcVar3.e) != null || !xvcVar3.i)) {
                                    EGLSurface eGLSurface2 = xvcVar3.h;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        eGLSurface2 = EGL14.eglCreateWindowSurface(vvcVar.i, vvcVar.l, xvcVar3.b, new int[]{12344}, 0);
                                        xvcVar3.h = eGLSurface2;
                                        if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                            if (xvcVar3.c) {
                                                throw new IllegalStateException("Wallet EGL window failed");
                                            }
                                        }
                                    }
                                    if (EGL14.eglMakeCurrent(vvcVar.i, eGLSurface2, eGLSurface2, vvcVar.j)) {
                                        EGL14.eglSwapInterval(vvcVar.i, 0);
                                        if (EGL14.eglQuerySurface(vvcVar.i, xvcVar3.h, 12375, vvcVar.h, 0) && EGL14.eglQuerySurface(vvcVar.i, xvcVar3.h, 12374, vvcVar.h, r7)) {
                                            int i10 = xvcVar3.f;
                                            int[] iArr = vvcVar.h;
                                            int i11 = iArr[0];
                                            boolean z11 = (i10 == i11 && xvcVar3.g == iArr[r7]) ? false : r7;
                                            xvcVar3.f = i11;
                                            xvcVar3.g = iArr[r7];
                                            if (wvcVar == null) {
                                                if (xvcVar3.i) {
                                                    continue;
                                                } else {
                                                    GLES20.glBindFramebuffer(36160, 0);
                                                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                    GLES20.glClear(TLObject.FLAG_14);
                                                    if (!EGL14.eglSwapBuffers(vvcVar.i, xvcVar3.h) && xvcVar3.c) {
                                                        throw new IllegalStateException("Wallet EGL swap failed");
                                                    }
                                                    xvcVar3.i = r7;
                                                }
                                            } else if (z11 || wvcVar.c || xvcVar3.j || xvcVar3.i || xvcVar3.k != vvcVar.r || xvcVar3.l != 1.0f) {
                                                gm3 gm3Var3 = vvcVar.m;
                                                z9 = z9;
                                                z10 = z10;
                                                if (wvcVar.c) {
                                                    if (wvcVar.d) {
                                                        gm3Var = vvcVar.n;
                                                        gm3Var.c(378, 378, wvcVar.a, wvcVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z3 = r7;
                                                        z2 = z10;
                                                    } else {
                                                        gm3 gm3Var4 = vvcVar.o;
                                                        if (gm3Var4 == null) {
                                                            gm3Var4 = new gm3(vvcVar.a, 2);
                                                            gm3Var4.C = vvcVar.d;
                                                            vvcVar.o = gm3Var4;
                                                        }
                                                        gm3Var = gm3Var4;
                                                        int i12 = vvcVar.c;
                                                        gm3Var.c(i12, i12, wvcVar.a, wvcVar.b, 0.0f, z10 ? 0.0f : min, 1.0f, 0.0f, true);
                                                        z2 = r7;
                                                        z3 = z9;
                                                    }
                                                    gm3Var3 = gm3Var;
                                                    z9 = z3;
                                                    z10 = z2;
                                                }
                                                gm3Var3.d(1.0f, 0.0f, xvcVar3.f, xvcVar3.g);
                                                if (!EGL14.eglSwapBuffers(vvcVar.i, xvcVar3.h) && xvcVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                xvcVar3.i = false;
                                                xvcVar3.k = vvcVar.r;
                                                xvcVar3.l = 1.0f;
                                                xvcVar3.j = wvcVar.c;
                                                xvcVar3.d = true;
                                            }
                                        } else if (xvcVar3.c) {
                                            throw new IllegalStateException("Wallet EGL surface size failed");
                                        }
                                    } else if (xvcVar3.c) {
                                        throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                    }
                                }
                                i9++;
                                r7 = 1;
                                z9 = z9;
                                z10 = z10;
                            }
                            vvcVar.g.set(false);
                        } catch (RuntimeException e5) {
                            e = e5;
                            z = true;
                            r16 = true;
                        } catch (Throwable th3) {
                            th = th3;
                            b = 1;
                        }
                        Trace.endSection();
                        return;
                    }
                    vvcVar.g.set(false);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    b = 0;
                }
                break;
            case 14:
                xvc xvcVar4 = (xvc) this.b;
                yvc yvcVar = xvcVar4.a;
                if (yvcVar.e == xvcVar4) {
                    yvcVar.n = false;
                    yvcVar.a();
                    return;
                }
                return;
            case 15:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 16:
                pxc pxcVar = (pxc) this.b;
                boolean z12 = pxcVar.h != -1;
                if (!z12 && !pxcVar.s) {
                    pxcVar.c = pxcVar.c();
                    pxcVar.d = 0.0f;
                }
                if (!z12 && !pxcVar.s && pxcVar.e <= 1.001f) {
                    z4 = false;
                }
                ctc ctcVar = pxcVar.b;
                float f = pxcVar.c;
                float f2 = pxcVar.d;
                ctcVar.r = f;
                ctcVar.s = f2;
                ctcVar.w = z4;
                ctcVar.x = z4;
                return;
            case 17:
                uxc uxcVar = (uxc) this.b;
                uxcVar.removeSelfFromStack();
                Runnable runnable2 = uxcVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                ((si) this.b).requestLayout();
                return;
            case 19:
                ((gzc) this.b).Y();
                return;
            case 20:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (tzc.a.matcher(str).matches()) {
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
                    ed4.g(th5, true);
                    return;
                }
            case 21:
                ((WallpapersListActivity) this.b).D0(false);
                return;
            case 22:
                ((q1d) this.b).invalidateSelf();
                return;
            case 23:
                x1d x1dVar = (x1d) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length3 = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length3 += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length3 += x1d.d0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length3 += x1d.d0(file4, null);
                }
                long j2 = length3;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                hl.d3(new w20(x1dVar, j2, file5.exists() ? x1d.d0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 24:
                ((w2d) ((zt5) ((gb) this.b).b).b).w.c();
                return;
            case 25:
                ((s2d) this.b).d(false, true);
                return;
            case 26:
                y2d y2dVar = (y2d) this.b;
                hl.e3(new x2d(y2dVar.a, y2dVar.b, b), 500L);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                c5d c5dVar = (c5d) this.b;
                synchronized (c5dVar.E.a) {
                    if (!c5dVar.n && c5dVar.e <= 0) {
                        if (c5dVar.E.r() <= 1) {
                            x xVar = c5dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        c5dVar.E.o(c5dVar);
                        c5dVar.E.u();
                        return;
                    }
                    return;
                }
        }
    }
}
