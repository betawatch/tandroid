// default package

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x1b implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public x1b(psd psdVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(psdVar);
        this.b = psdVar;
    }

    private final void a() {
        a0e a0eVar = (a0e) this.b;
        synchronized (a0e.i) {
            if (a0eVar.d()) {
                a0eVar.f(15);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [x72] */
    @Override // java.lang.Runnable
    public final void run() {
        lpb lpbVar;
        ro1 ro1Var;
        e9 e9Var;
        tc8 tc8Var;
        hs8 hs8Var;
        int i;
        byte b = 24;
        mpb mpbVar = null;
        char c = 1;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                y1b y1bVar = shutterButton.e;
                if (y1bVar != null) {
                    final y72 y72Var = (y72) y1bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y72Var.e;
                    d42 d42Var = chatAttachAlertPhotoLayout.d;
                    j82 j82Var = chatAttachAlertPhotoLayout.j0;
                    byte b3 = d42Var.c2;
                    e eVar = d42Var.n1;
                    if ((b3 == 2 || (eVar instanceof zw1)) && !chatAttachAlertPhotoLayout.H0 && !d42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !d42Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                cyb.v(null, 2131749240, new d51(chatAttachAlertPhotoLayout.h0, y72Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.k0[i2].animate().alpha(0.0f).translationX(cm.M(30.0f)).setDuration(150L).setInterpolator(i83.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-cm.M(30.0f)).setDuration(150L);
                                    i83 i83Var = i83.f;
                                    duration.setInterpolator(i83Var).start();
                                    chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                                    e eVar2 = d42Var.n1;
                                    y72Var.a = cm.t0((eVar2 instanceof zw1) && ((zw1) eVar2).B());
                                    cm.U3(j82Var, true);
                                    j82Var.setText(cm.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.v0 = 0;
                                    chatAttachAlertPhotoLayout.w0 = new Runnable() { // from class: x72
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b2;
                                            y72 y72Var2 = y72Var;
                                            switch (b4) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y72Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                        chatAttachAlertPhotoLayout2.v0 = i3;
                                                        chatAttachAlertPhotoLayout2.j0.setText(cm.h0(i3, true, false));
                                                        cm.g3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    cm.g3(y72Var2.e.w0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    cm.g2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                    File file = y72Var.a;
                                    boolean z = d42Var.c2 != 0;
                                    wf1 wf1Var = new wf1((Object) y72Var, (byte) 16);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, wf1Var, new Runnable() { // from class: x72
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = c2;
                                            y72 y72Var2 = y72Var;
                                            switch (b4) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = y72Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                        chatAttachAlertPhotoLayout2.v0 = i3;
                                                        chatAttachAlertPhotoLayout2.j0.setText(cm.h0(i3, true, false));
                                                        cm.g3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    cm.g3(y72Var2.e.w0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.h0);
                                    chatAttachAlertPhotoLayout.z0.a(z1b.b);
                                    chatAttachAlertPhotoLayout.h0.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                wcb wcbVar = (wcb) this.b;
                try {
                    vcb vcbVar = wcbVar.a;
                    if (vcbVar != null) {
                        vcbVar.g();
                        wcbVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                ((njb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                rjb rjbVar = (rjb) this.b;
                int[][] iArr = rjbVar.f;
                int[][] iArr2 = rjbVar.e;
                long[][] jArr = rjbVar.d;
                long[][] jArr2 = rjbVar.c;
                RandomAccessFile randomAccessFile = rjbVar.r;
                mz5 mz5Var = rjbVar.s;
                if (Math.abs(currentTimeMillis - rjbVar.b) < 2000) {
                    return;
                }
                rjbVar.b = currentTimeMillis;
                try {
                    mz5Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                mz5Var.write(rjbVar.k(jArr2[i5][7]), 0, 8);
                                mz5Var.write(rjbVar.k(jArr[i5][7]), 0, 8);
                                mz5Var.write(rjbVar.j(iArr2[i5][7]), 0, 4);
                                mz5Var.write(rjbVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(mz5Var.a, 0, mz5Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            mz5Var.write(rjbVar.k(jArr2[i3][i6]), 0, 8);
                            mz5Var.write(rjbVar.k(jArr[i3][i6]), 0, 8);
                            mz5Var.write(rjbVar.j(iArr2[i3][i6]), 0, 4);
                            mz5Var.write(rjbVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        mz5Var.write(rjbVar.j(rjbVar.n[i3]), 0, 4);
                        mz5Var.write(rjbVar.k(rjbVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 4:
                rkb rkbVar = (rkb) this.b;
                View view = rkbVar.s;
                if (view == null) {
                    rkbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    return;
                }
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setAlpha(0.0f);
                }
                view.animate().setListener(null).cancel();
                view.animate().alpha(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((aub) this.b).P0 = false;
                return;
            case 6:
                rob robVar = (rob) this.b;
                robVar.b = false;
                robVar.invalidate();
                return;
            case 7:
                ppb ppbVar = (ppb) this.b;
                TreeMap treeMap = ppbVar.s;
                if (ppbVar.h || (lpbVar = ppbVar.x) == null || ppbVar.l < 0) {
                    return;
                }
                int b4 = ppb.b(lpbVar.get());
                boolean z2 = ppbVar.m;
                int i7 = ppbVar.l;
                if (!z2 ? i7 < b4 || i7 > Math.max(0, ppbVar.d) + b4 : i7 != b4) {
                    cm.g3(this, 100L);
                    return;
                }
                pj4.b("Dictation: captions: chunk " + ppbVar.l + " dropped, the video is in " + b4);
                AtomicBoolean atomicBoolean = ppbVar.n;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                    ppbVar.n = null;
                    return;
                }
                if (ppbVar.m || (ro1Var = ppbVar.H) == null) {
                    cm.g3(this, 100L);
                    return;
                }
                ro1Var.run();
                ppbVar.H = null;
                gpb gpbVar = (gpb) treeMap.get(Integer.valueOf(ppbVar.l));
                if (gpbVar != null && !gpbVar.c) {
                    treeMap.remove(Integer.valueOf(ppbVar.l));
                }
                ppbVar.l = -1;
                ppbVar.z = false;
                ppbVar.o();
                ppbVar.m();
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    j6c.k();
                    j6c.n();
                    j6c.p();
                    j6c.j(false, false);
                    m7c.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 9:
                ufc ufcVar = (ufc) this.b;
                ufcVar.J.setVisibility(0);
                ufcVar.J.setAlpha(0.0f);
                ufcVar.J.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (e9Var = actionMenuView.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            case 11:
                tuc tucVar = (tuc) this.b;
                String str = tucVar.h2;
                if (str != null) {
                    if (tucVar.p2 >= 0) {
                        ConnectionsManager.getInstance(tucVar.a).cancelRequest(tucVar.p2, true);
                        tucVar.p2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tucVar.p2 = ConnectionsManager.getInstance(tucVar.a).sendRequest(tL_contacts_search, new u2a(tucVar, b));
                    return;
                }
                return;
            case 12:
                d0d d0dVar = (d0d) this.b;
                if (d0dVar.d && (tc8Var = d0dVar.f) != null && tc8Var.isAttachedToWindow()) {
                    d0dVar.f();
                    PhotoViewer photoViewer = d0dVar.a.a;
                    b0d b0dVar = photoViewer.J2;
                    long S = b0dVar != null ? b0dVar.S() : 0L;
                    ppb ppbVar2 = d0dVar.b;
                    if (ppbVar2 != null && ppbVar2.y && !ppbVar2.h && !ppbVar2.k(ppb.b(S))) {
                        ppbVar2.m();
                    }
                    if (d0dVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < d0dVar.g.size()) {
                                mpb mpbVar2 = (mpb) d0dVar.g.get(i8);
                                if (S < mpbVar2.a || S >= mpbVar2.b) {
                                    i8++;
                                } else {
                                    mpbVar = mpbVar2;
                                }
                            }
                        }
                    }
                    boolean z3 = (mpbVar == null || TextUtils.isEmpty(mpbVar.c)) ? false : true;
                    if (z3) {
                        if (mpbVar != d0dVar.h || !TextUtils.equals(mpbVar.c, d0dVar.f.getText())) {
                            d0dVar.h = mpbVar;
                            d0dVar.f.setText(mpbVar.c);
                        }
                        d0dVar.f.setSpokenWords(mpbVar.d);
                        d0dVar.f.B(S);
                    }
                    if (z3 != d0dVar.i) {
                        d0dVar.i = z3;
                        d0dVar.f.animate().cancel();
                        d0dVar.f.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(z3 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - cm.M(8.0f);
                    vs8 vs8Var = photoViewer.l3;
                    if (vs8Var != null && vs8Var.getVisibility() == 0) {
                        height = cm.U1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    tr8 tr8Var = photoViewer.X1;
                    if (tr8Var != null && photoViewer.d2 != null && tr8Var.getVisibility() == 0 && (hs8Var = photoViewer.U1) != null && hs8Var.getVisibility() == 0) {
                        height = cm.U1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - cm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (d0dVar.f.getTranslationY() != M) {
                        d0dVar.f.setTranslationY(M);
                    }
                    d0dVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                z2d z2dVar = (z2d) this.b;
                z2dVar.setScrollState(0);
                z2dVar.s();
                return;
            case 14:
                o3d o3dVar = (o3d) this.b;
                if (o3dVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f = (elapsedRealtime / 200.0f) + o3dVar.j0;
                    o3dVar.j0 = f;
                    o3dVar.setAnimationIdicatorProgress(o3dVar.e0.getInterpolation(f));
                    float f2 = o3dVar.j0;
                    if (f2 > 1.0f) {
                        o3dVar.j0 = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        cm.f3(o3dVar.m0);
                        return;
                    }
                    o3dVar.N = false;
                    o3dVar.setEnabled(true);
                    n3d n3dVar = o3dVar.H;
                    if (n3dVar != null) {
                        n3dVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                b6d b6dVar = (b6d) this.b;
                vb1 vb1Var = b6dVar.b;
                if (vb1Var != null) {
                    vb1Var.b();
                }
                long c3 = pb1.c();
                boolean a = vb1.a(VoIPService.getSharedInstance());
                if (c3 != b6dVar.c || a != b6dVar.d) {
                    b6dVar.c = c3;
                    b6dVar.d = a;
                    zt8 zt8Var = b6dVar.a;
                    if (zt8Var != null) {
                        zt8Var.e();
                    }
                }
                cm.g3(this, 500L);
                return;
            case 16:
                vbd vbdVar = (vbd) this.b;
                if (vbdVar.a == null || vbdVar.e == null) {
                    return;
                }
                vbdVar.m1();
                if (vbdVar.s) {
                    vbdVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                bcd bcdVar = (bcd) this.b;
                kcd kcdVar = bcdVar.K;
                if (bcdVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (kcdVar.a) {
                        if (kcdVar.j == 0) {
                            kcdVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r5) * 1.0E-9f));
                            kcdVar.j = nanoTime;
                            if (kcdVar.i - kcdVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f3 = kcdVar.d;
                                kcdVar.d = nk4.z(kcdVar.b, f3, exp, f3);
                                float f4 = kcdVar.e;
                                kcdVar.e = nk4.z(kcdVar.c, f4, exp, f4);
                            }
                        }
                    }
                    bcdVar.O = kcdVar.a ? cyb.z(kcdVar.b, kcdVar.d, 15.0f, -15.0f) : 0.0f;
                    float c4 = bcd.c((kcdVar.a ? cyb.z(kcdVar.c, kcdVar.e, 15.0f, -15.0f) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f5 = bcdVar.P;
                    float z4 = nk4.z(bcdVar.O, f5, 1.0f, f5);
                    bcdVar.P = z4;
                    float f6 = bcdVar.Q;
                    float z5 = nk4.z(c4, f6, 1.0f, f6);
                    bcdVar.Q = z5;
                    float f7 = bcdVar.i0;
                    bcdVar.b((z4 * f7) + bcdVar.R + bcdVar.h0, (z5 * f7) + bcdVar.S);
                    bcdVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                wkd wkdVar = (wkd) this.b;
                ug7 ug7Var = wkdVar.n;
                if (ug7Var == null || wkdVar.getParentActivity() == null || wkdVar.s == null) {
                    return;
                }
                i = ((e) wkdVar).currentAccount;
                ep7.s1(i).Q4(6, 0, ug7.B0(ug7Var.k), 0L, null);
                cm.g3(wkdVar.s, 25000L);
                return;
            case 19:
                if (amd.h.remove(this)) {
                    cm.r(this);
                    ((ko1) this.b).run();
                    return;
                }
                return;
            case 20:
                qrd qrdVar = (qrd) this.b;
                va5 va5Var = qrdVar.d;
                Context context = qrdVar.c;
                va5Var.getClass();
                if (ob5.a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e3) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e3);
                    return;
                }
            case 21:
                ((bsd) this.b).a();
                return;
            case 22:
                oa5 oa5Var = ((bsd) ((pf9) this.b).b).b;
                oa5Var.d(oa5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((psd) this.b).k.b(new sw2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                ttd ttdVar = (ttd) this.b;
                ReentrantLock reentrantLock = ttdVar.o;
                reentrantLock.lock();
                try {
                    ttdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                p9d p9dVar = (p9d) this.b;
                synchronized (p9dVar.a) {
                    if (p9dVar.b()) {
                        Log.e("WakeLock", String.valueOf(p9dVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        p9dVar.d();
                        if (p9dVar.b()) {
                            p9dVar.c = 1;
                            p9dVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 27:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                y2e y2eVar = (y2e) this.b;
                qj0 qj0Var = y2eVar.d;
                qj0Var.k(0);
                bk0 bk0Var = s9e.i;
                qj0Var.j(24, bk0Var);
                y2eVar.c(bk0Var);
                return;
        }
    }

    public /* synthetic */ x1b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public x1b(mtd mtdVar, rd rdVar) {
        this.a = (byte) 24;
        this.b = rdVar;
    }
}
