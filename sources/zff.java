// default package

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
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zff implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zff(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c1, code lost:
    
        if ((r9 - r1.p) < (r12 ? 16 : 33)) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02db A[Catch: all -> 0x02f5, TRY_LEAVE, TryCatch #0 {all -> 0x02f5, blocks: (B:72:0x02d4, B:74:0x02db), top: B:71:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0300  */
    /* JADX WARN: Type inference failed for: r7v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v45 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        View e;
        boolean z;
        tsf tsfVar;
        tsf tsfVar2 = null;
        boolean z2 = true;
        r7 = true;
        r7 = true;
        boolean z3 = true;
        ?? r7 = 1;
        z2 = true;
        boolean z4 = true;
        int i = 0;
        switch (this.a) {
            case 0:
                bgf bgfVar = (bgf) this.b;
                bgfVar.j = null;
                bgfVar.c();
                return;
            case 1:
                ((igf) this.b).g = false;
                return;
            case 2:
                ((qgf) this.b).b();
                return;
            case 3:
                ugf ugfVar = (ugf) this.b;
                ugfVar.h = 0.0f;
                rn rnVar = ugfVar.b;
                if (rnVar != null) {
                    rnVar.u();
                    ugfVar.b = null;
                    return;
                }
                return;
            case 4:
                ghf ghfVar = (ghf) this.b;
                gqe gqeVar = ghfVar.O;
                if (ghfVar.r) {
                    int l = ghfVar.l(ghfVar.x);
                    if (l == -1) {
                        return;
                    }
                    float f2 = ghfVar.s;
                    float f3 = ghfVar.H;
                    if (f2 != f3) {
                        ghfVar.s = f3;
                        fhf fhfVar = ghfVar.U;
                        if (fhfVar != null) {
                            ((l01) fhfVar).m(f3);
                        }
                    }
                    ghfVar.r = false;
                    fhf fhfVar2 = ghfVar.U;
                    if (fhfVar2 != null) {
                        ((l01) fhfVar2).c(l);
                    }
                    if (l == 0) {
                        ghfVar.h = true;
                        ghfVar.w = ghfVar.y - ghfVar.h(ghfVar.d);
                    } else {
                        ghfVar.n = true;
                        ghfVar.w = ghfVar.y - ghfVar.h(ghfVar.e);
                    }
                }
                if (ghfVar.h) {
                    f = ghfVar.d;
                } else if (!ghfVar.n) {
                    return;
                } else {
                    f = ghfVar.e;
                }
                ghfVar.P.c();
                gqeVar.g(f, Math.round(Utilities.i(ghfVar.a / 2500.0f, 12.0f, 2.0f)));
                gqeVar.f(ghfVar.y, ghf.j(), ghfVar.k());
                gqeVar.d(ghfVar.e(), false);
                ghfVar.m();
                return;
            case 5:
                ((ckf) this.b).c();
                return;
            case 6:
                ((VoIPFeedbackActivity) this.b).finish();
                return;
            case 7:
                ((clf) this.b).a.y();
                return;
            case 8:
                ((dlf) this.b).a.y();
                return;
            case 9:
                jlf jlfVar = ((blf) this.b).b;
                jlfVar.O0.e();
                amf.d().getClass();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().swapSinks();
                }
                jlfVar.c0.setCornerRadius(-1.0f);
                jlfVar.g0.d.e();
                jlfVar.h0.d.e();
                jlfVar.f0.e();
                jlfVar.b();
                jlfVar.x0.d();
                amf.W = false;
                jlfVar.H0 = false;
                jlf.p1 = null;
                bmf.c();
                return;
            case 10:
                whe wheVar = (whe) this.b;
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    if (!((jlf) wheVar.b).q0 || VoIPService.getSharedInstance() == null) {
                        return;
                    }
                    VoIPService.getSharedInstance().requestVideoCall(false);
                    return;
                }
                return;
            case 11:
                wlf wlfVar = (wlf) this.b;
                wlfVar.e = false;
                HashMap hashMap = wlfVar.a;
                ArrayList arrayList = wlfVar.c;
                ArrayList arrayList2 = wlfVar.b;
                if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                    return;
                }
                if (wlfVar.getParent() != null) {
                    TransitionManager.beginDelayedTransition(wlfVar, wlfVar.d);
                }
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    vlf vlfVar = (vlf) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (vlfVar.a.equals(((vlf) arrayList.get(i3)).a)) {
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
                    wlfVar.addView((View) arrayList2.get(i4), euh.t(-2, -2, 1, 4, 0, 0, 4));
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    wlfVar.removeView((View) arrayList.get(i5));
                }
                hashMap.clear();
                for (int i6 = 0; i6 < wlfVar.getChildCount(); i6++) {
                    vlf vlfVar2 = (vlf) wlfVar.getChildAt(i6);
                    hashMap.put(vlfVar2.a, vlfVar2);
                }
                arrayList2.clear();
                arrayList.clear();
                wlfVar.e = true;
                nm.i3(new zff(wlfVar, (byte) 11), 700L);
                Runnable runnable = wlfVar.h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 12:
                ((VoIPPendingCall) this.b).lambda$new$1();
                return;
            case 13:
                ((VoIPPermissionActivity) this.b).finish();
                return;
            case 14:
                q1a q1aVar = (q1a) this.b;
                q1aVar.a.clear();
                SurfaceTextureHelper surfaceTextureHelper = q1aVar.b;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    q1aVar.b.dispose();
                    q1aVar.b = null;
                }
                Surface surface = q1aVar.c;
                if (surface != null) {
                    surface.release();
                    q1aVar.c = null;
                    return;
                }
                return;
            case 15:
                VoIPService.lambda$updateBluetoothHeadsetState$110((VoipAudioManager) this.b);
                return;
            case 16:
                TextView[] textViewArr = ((bnf) this.b).a;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 17:
                TextView[] textViewArr2 = ((bnf) ((d22) this.b).e).a;
                TextView textView2 = textViewArr2[0];
                textViewArr2[0] = textViewArr2[1];
                textViewArr2[1] = textView2;
                return;
            case 18:
                fnf fnfVar = (fnf) this.b;
                if (fnfVar.getVisibility() == 0) {
                    fnfVar.a();
                    return;
                }
                return;
            case 19:
                onf onfVar = (onf) this.b;
                onfVar.e = Bitmap.createBitmap(onfVar.getMeasuredWidth(), onfVar.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(onfVar.e).drawText(onfVar.d, onfVar.getMeasuredWidth() / 2, (int) ((onfVar.getMeasuredHeight() / 2) - ((onfVar.a.ascent() + onfVar.a.descent()) / 2.0f)), onfVar.a);
                onfVar.postInvalidate();
                return;
            case 20:
                vof vofVar = (vof) this.b;
                if (vofVar.v0) {
                    return;
                }
                vofVar.setVisibility(8);
                vofVar.s();
                vof vofVar2 = vofVar.a.h;
                if (vofVar2 != null) {
                    nm.F2(vofVar2);
                    ug4.b("VoiceLive: overlay removed");
                    return;
                }
                return;
            case 21:
                ((drf) this.b).a();
                return;
            case 22:
                rrf rrfVar = (rrf) this.b;
                xa xaVar = rrfVar.c;
                if (xaVar == null || xaVar.getScrollState() != 0) {
                    return;
                }
                l8f z0 = rrfVar.j.z0();
                if ((z0 == null || z0.getScrollState() == 0) && (e = rrfVar.e(rrfVar.c.i3)) != null) {
                    xb6 xb6Var = rrfVar.c.i3;
                    xb6Var.getClass();
                    int i7 = new int[]{0, nh9.y(e) - xb6Var.E()}[1];
                    if (i7 != 0) {
                        rrfVar.c.C0(0, i7, null);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                zc zcVar = (zc) this.b;
                a99 a99Var = (a99) zcVar.c;
                z89 z89Var = (z89) zcVar.b;
                if (z89Var != null) {
                    a99Var.a(z89Var);
                    a99Var.D = 0.0f;
                    zcVar.b = null;
                    zcVar.invalidate();
                    return;
                }
                return;
            case 24:
                ssf ssfVar = (ssf) this.b;
                usf[] usfVarArr = ssfVar.f;
                try {
                } catch (RuntimeException e2) {
                    e = e2;
                    z2 = true;
                    z = false;
                } catch (Throwable th) {
                    th = th;
                    z4 = false;
                }
                if (usfVarArr.length != 0) {
                    if (ssfVar.m == null) {
                        try {
                            ssfVar.a();
                        } catch (RuntimeException e3) {
                            e = e3;
                            z = false;
                            try {
                                ug4.g(e, z2);
                                while (r3 < r0) {
                                }
                                ssfVar.g.set(false);
                                if (!z) {
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                z4 = z;
                                ssfVar.g.set(false);
                                if (z4) {
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z4 = false;
                            ssfVar.g.set(false);
                            if (z4) {
                            }
                            throw th;
                        }
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    int length = usfVarArr.length;
                    int i8 = 0;
                    boolean z5 = false;
                    boolean z6 = false;
                    while (i8 < length) {
                        usf usfVar = usfVarArr[i8];
                        tsf tsfVar3 = usfVar.e;
                        if (usfVar.c && tsfVar3 != null) {
                            boolean z7 = tsfVar3.c;
                            z6 |= z7;
                            if (!z7) {
                                tsfVar2 = tsfVar3;
                            }
                        }
                        i8++;
                        z5 |= (!usfVar.c || usfVar.d || tsfVar3 == null) ? false : true;
                    }
                    if (!z5) {
                        break;
                    }
                    Trace.beginSection(z6 ? "WalletTextures.dragBatch" : "WalletTextures.idleBatch");
                    try {
                        float min = ssfVar.p == 0 ? 0.0f : Math.min(0.1f, (uptimeMillis - r3) / 1000.0f);
                        ssfVar.p = uptimeMillis;
                        EGLDisplay eGLDisplay = ssfVar.i;
                        EGLSurface eGLSurface = ssfVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ssfVar.j);
                        if (tsfVar2 != null) {
                            try {
                                long j = ssfVar.q;
                                if (j == 0 || uptimeMillis - j >= 33) {
                                    zo3 zo3Var = ssfVar.m;
                                    int i9 = ssfVar.c;
                                    zo3Var.c(i9, i9, tsfVar2.a, tsfVar2.b, 0.0f, j == 0 ? 0.0f : (uptimeMillis - j) / 1000.0f, 1.0f, 0.0f, true);
                                    ssfVar.q = uptimeMillis;
                                    ssfVar.r++;
                                }
                            } catch (RuntimeException e4) {
                                e = e4;
                                z = true;
                                ug4.g(e, z2);
                                for (usf usfVar2 : usfVarArr) {
                                    usfVar2.a.post(new zff(usfVar2, (byte) 25));
                                }
                                ssfVar.g.set(false);
                                if (!z) {
                                    return;
                                }
                                Trace.endSection();
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                ssfVar.g.set(false);
                                if (z4) {
                                }
                                throw th;
                            }
                        }
                        int length2 = usfVarArr.length;
                        int i10 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (i10 < length2) {
                            usf usfVar3 = usfVarArr[i10];
                            if (usfVar3.c && ((tsfVar = usfVar3.e) != null || !usfVar3.i)) {
                                EGLSurface eGLSurface2 = usfVar3.h;
                                if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                    eGLSurface2 = EGL14.eglCreateWindowSurface(ssfVar.i, ssfVar.l, usfVar3.b, new int[]{12344}, i);
                                    usfVar3.h = eGLSurface2;
                                    if (eGLSurface2 == EGL14.EGL_NO_SURFACE) {
                                        if (usfVar3.c) {
                                            throw new IllegalStateException("Wallet EGL window failed");
                                        }
                                    }
                                }
                                if (EGL14.eglMakeCurrent(ssfVar.i, eGLSurface2, eGLSurface2, ssfVar.j)) {
                                    EGL14.eglSwapInterval(ssfVar.i, i);
                                    if (EGL14.eglQuerySurface(ssfVar.i, usfVar3.h, 12375, ssfVar.h, i) && EGL14.eglQuerySurface(ssfVar.i, usfVar3.h, 12374, ssfVar.h, r7)) {
                                        int i11 = usfVar3.f;
                                        int[] iArr = ssfVar.h;
                                        int i12 = iArr[i];
                                        int i13 = (i11 == i12 && usfVar3.g == iArr[r7]) ? i : r7;
                                        usfVar3.f = i12;
                                        usfVar3.g = iArr[r7];
                                        if (tsfVar == null) {
                                            if (usfVar3.i) {
                                                continue;
                                            } else {
                                                GLES20.glBindFramebuffer(36160, i);
                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                GLES20.glClear(TLObject.FLAG_14);
                                                if (!EGL14.eglSwapBuffers(ssfVar.i, usfVar3.h) && usfVar3.c) {
                                                    throw new IllegalStateException("Wallet EGL swap failed");
                                                }
                                                usfVar3.i = r7;
                                            }
                                        } else if (i13 != 0 || tsfVar.c || usfVar3.j || usfVar3.i || usfVar3.k != ssfVar.r || usfVar3.l != 1.0f) {
                                            zo3 zo3Var2 = ssfVar.m;
                                            if (tsfVar.c) {
                                                if (tsfVar.d) {
                                                    zo3Var2 = ssfVar.n;
                                                    zo3Var2.c(378, 378, tsfVar.a, tsfVar.b, 0.0f, z8 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z8 = true;
                                                } else {
                                                    zo3 zo3Var3 = ssfVar.o;
                                                    if (zo3Var3 == null) {
                                                        zo3Var3 = new zo3(ssfVar.a, 2);
                                                        zo3Var3.C = ssfVar.d;
                                                        ssfVar.o = zo3Var3;
                                                    }
                                                    zo3Var2 = zo3Var3;
                                                    int i14 = ssfVar.c;
                                                    zo3Var2.c(i14, i14, tsfVar.a, tsfVar.b, 0.0f, z9 ? 0.0f : min, 1.0f, 0.0f, true);
                                                    z9 = true;
                                                }
                                            }
                                            zo3Var2.d(1.0f, 0.0f, usfVar3.f, usfVar3.g);
                                            if (!EGL14.eglSwapBuffers(ssfVar.i, usfVar3.h) && usfVar3.c) {
                                                throw new IllegalStateException("Wallet EGL swap failed");
                                            }
                                            usfVar3.i = false;
                                            usfVar3.k = ssfVar.r;
                                            usfVar3.l = 1.0f;
                                            usfVar3.j = tsfVar.c;
                                            usfVar3.d = true;
                                        }
                                    } else if (usfVar3.c) {
                                        throw new IllegalStateException("Wallet EGL surface size failed");
                                    }
                                } else if (usfVar3.c) {
                                    throw new IllegalStateException("Wallet EGL makeCurrent failed");
                                }
                            }
                            i10++;
                            r7 = 1;
                            i = 0;
                        }
                        ssfVar.g.set(false);
                    } catch (RuntimeException e5) {
                        e = e5;
                        z2 = true;
                        z = true;
                    } catch (Throwable th5) {
                        th = th5;
                        z4 = true;
                    }
                    Trace.endSection();
                    return;
                }
                ssfVar.g.set(false);
                return;
            case 25:
                usf usfVar4 = (usf) this.b;
                vsf vsfVar = usfVar4.a;
                if (vsfVar.e == usfVar4) {
                    vsfVar.n = false;
                    vsfVar.a();
                    return;
                }
                return;
            case 26:
                ((WalletEngine2) this.b).lambda$close$56();
                return;
            case 27:
                nuf nufVar = (nuf) this.b;
                boolean z10 = nufVar.h != -1;
                if (!z10 && !nufVar.s) {
                    nufVar.c = nufVar.c();
                    nufVar.d = 0.0f;
                }
                if (!z10 && !nufVar.s && nufVar.e <= 1.001f) {
                    z3 = false;
                }
                zpf zpfVar = nufVar.b;
                float f4 = nufVar.c;
                float f5 = nufVar.d;
                zpfVar.r = f4;
                zpfVar.s = f5;
                zpfVar.w = z3;
                zpfVar.x = z3;
                return;
            case 28:
                suf sufVar = (suf) this.b;
                sufVar.removeSelfFromStack();
                Runnable runnable2 = sufVar.f;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                ((ck) this.b).requestLayout();
                return;
        }
    }
}
