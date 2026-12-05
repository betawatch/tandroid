// default package

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wqa implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public wqa(ffd ffdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(ffdVar);
        this.b = ffdVar;
    }

    private final void a() {
        iwc iwcVar = (iwc) this.b;
        synchronized (iwcVar.a) {
            if (iwcVar.b()) {
                Log.e("WakeLock", String.valueOf(iwcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                iwcVar.d();
                if (iwcVar.b()) {
                    iwcVar.c = 1;
                    iwcVar.e();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [p62] */
    @Override // java.lang.Runnable
    public final void run() {
        c9 c9Var;
        v38 v38Var;
        gj8 gj8Var;
        int i;
        xeb xebVar = null;
        char c = 1;
        final byte b = 0;
        switch (this.a) {
            case 0:
                xqa xqaVar = (xqa) this.b;
                RectF rectF = xqaVar.s;
                xqaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                pl.f3(xqaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                nra nraVar = shutterButton.e;
                if (nraVar != null) {
                    final q62 q62Var = (q62) nraVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
                    w22 w22Var = chatAttachAlertPhotoLayout.d;
                    a72 a72Var = chatAttachAlertPhotoLayout.g0;
                    byte b2 = w22Var.Z1;
                    e eVar = w22Var.k1;
                    if ((b2 == 2 || (eVar instanceof bw1)) && !chatAttachAlertPhotoLayout.E0 && !w22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !w22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                wub.y(null, 2131749301, new c41(chatAttachAlertPhotoLayout.e0, q62Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i2 = 0; i2 < 2; i2++) {
                                        chatAttachAlertPhotoLayout.h0[i2].animate().alpha(0.0f).translationX(pl.M(30.0f)).setDuration(150L).setInterpolator(j63.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-pl.M(30.0f)).setDuration(150L);
                                    j63 j63Var = j63.f;
                                    duration.setInterpolator(j63Var).start();
                                    chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                                    e eVar2 = w22Var.k1;
                                    q62Var.a = pl.t0((eVar2 instanceof bw1) && ((bw1) eVar2).y());
                                    pl.T3(a72Var, true);
                                    a72Var.setText(pl.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.s0 = 0;
                                    chatAttachAlertPhotoLayout.t0 = new Runnable() { // from class: p62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            q62 q62Var2 = q62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = q62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(pl.h0(i3, true, false));
                                                        pl.f3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    pl.f3(q62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    pl.f2(eVar.getParentActivity());
                                    CameraController cameraController = CameraController.getInstance();
                                    Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                    File file = q62Var.a;
                                    boolean z = w22Var.Z1 != 0;
                                    se1 se1Var = new se1((Object) q62Var, (byte) 17);
                                    final char c2 = c == true ? 1 : 0;
                                    cameraController.recordVideo(cameraSessionObject, file, z, se1Var, new Runnable() { // from class: p62
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = c2;
                                            q62 q62Var2 = q62Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = q62Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                        int i3 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                        chatAttachAlertPhotoLayout2.s0 = i3;
                                                        chatAttachAlertPhotoLayout2.g0.setText(pl.h0(i3, true, false));
                                                        pl.f3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    pl.f3(q62Var2.e.t0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.e0);
                                    chatAttachAlertPhotoLayout.w0.a(ora.b);
                                    chatAttachAlertPhotoLayout.e0.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 2:
                System.currentTimeMillis();
                throw null;
            case 3:
                k2b k2bVar = (k2b) this.b;
                try {
                    j2b j2bVar = k2bVar.a;
                    if (j2bVar != null) {
                        j2bVar.g();
                        k2bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 4:
                ((c9b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                long currentTimeMillis = System.currentTimeMillis();
                g9b g9bVar = (g9b) this.b;
                int[][] iArr = g9bVar.f;
                int[][] iArr2 = g9bVar.e;
                long[][] jArr = g9bVar.d;
                long[][] jArr2 = g9bVar.c;
                RandomAccessFile randomAccessFile = g9bVar.r;
                is5 is5Var = g9bVar.s;
                if (Math.abs(currentTimeMillis - g9bVar.b) < 2000) {
                    return;
                }
                g9bVar.b = currentTimeMillis;
                try {
                    is5Var.b();
                    int i3 = 0;
                    while (true) {
                        int i4 = 7;
                        if (i3 >= 3) {
                            int[][] iArr3 = iArr;
                            for (int i5 = 0; i5 < 3; i5++) {
                                is5Var.write(g9bVar.k(jArr2[i5][7]), 0, 8);
                                is5Var.write(g9bVar.k(jArr[i5][7]), 0, 8);
                                is5Var.write(g9bVar.j(iArr2[i5][7]), 0, 4);
                                is5Var.write(g9bVar.j(iArr3[i5][7]), 0, 4);
                            }
                            randomAccessFile.seek(0L);
                            randomAccessFile.write(is5Var.a, 0, is5Var.b);
                            randomAccessFile.getFD().sync();
                            return;
                        }
                        int i6 = 0;
                        while (i6 < i4) {
                            int[][] iArr4 = iArr;
                            is5Var.write(g9bVar.k(jArr2[i3][i6]), 0, 8);
                            is5Var.write(g9bVar.k(jArr[i3][i6]), 0, 8);
                            is5Var.write(g9bVar.j(iArr2[i3][i6]), 0, 4);
                            is5Var.write(g9bVar.j(iArr4[i3][i6]), 0, 4);
                            i6++;
                            i4 = i4;
                            iArr = iArr4;
                        }
                        is5Var.write(g9bVar.j(g9bVar.n[i3]), 0, 4);
                        is5Var.write(g9bVar.k(g9bVar.h[i3]), 0, 8);
                        i3++;
                        iArr = iArr;
                    }
                } catch (Exception unused) {
                    return;
                }
            case 6:
                gab gabVar = (gab) this.b;
                View view = gabVar.s;
                if (view == null) {
                    gabVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    return;
                }
                if (view.getVisibility() != 0) {
                    view.setVisibility(0);
                    view.setAlpha(0.0f);
                }
                view.animate().setListener(null).cancel();
                view.animate().alpha(1.0f).setDuration(150L).start();
                return;
            case 7:
                ((kjb) this.b).M0 = false;
                return;
            case 8:
                ieb iebVar = (ieb) this.b;
                iebVar.b = false;
                iebVar.invalidate();
                return;
            case 9:
                ((ThemeEditorView) this.b).a = false;
                try {
                    lvb.k();
                    lvb.n();
                    lvb.p();
                    lvb.j(false, false);
                    jwb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 10:
                o4c o4cVar = (o4c) this.b;
                o4cVar.G.setVisibility(0);
                o4cVar.G.setAlpha(0.0f);
                o4cVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (c9Var = actionMenuView.K) == null) {
                    return;
                }
                c9Var.l();
                return;
            case 12:
                ijc ijcVar = (ijc) this.b;
                String str = ijcVar.e2;
                if (str != null) {
                    if (ijcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(ijcVar.a).cancelRequest(ijcVar.m2, true);
                        ijcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    ijcVar.m2 = ConnectionsManager.getInstance(ijcVar.a).sendRequest(tL_contacts_search, new lt9(ijcVar, (byte) 24));
                    return;
                }
                return;
            case 13:
                cnc cncVar = (cnc) this.b;
                if (cncVar.d && (v38Var = cncVar.f) != null && v38Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = cncVar.a.a;
                    bnc bncVar = photoViewer.G2;
                    long S = bncVar != null ? bncVar.S() : 0L;
                    afb afbVar = cncVar.b;
                    if (afbVar != null && afbVar.o && !afbVar.h && !afbVar.e(afb.a(S))) {
                        afbVar.f();
                    }
                    if (cncVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < cncVar.g.size()) {
                                xeb xebVar2 = (xeb) cncVar.g.get(i7);
                                if (S < xebVar2.a || S >= xebVar2.b) {
                                    i7++;
                                } else {
                                    xebVar = xebVar2;
                                }
                            }
                        }
                    }
                    boolean z2 = (xebVar == null || TextUtils.isEmpty(xebVar.c)) ? false : true;
                    if (z2) {
                        if (xebVar != cncVar.h || !TextUtils.equals(xebVar.c, cncVar.f.getText())) {
                            cncVar.h = xebVar;
                            cncVar.f.setText(xebVar.c);
                        }
                        cncVar.f.setSpokenWords(xebVar.d);
                        cncVar.f.B(S);
                    }
                    if (z2 != cncVar.i) {
                        cncVar.i = z2;
                        cncVar.f.animate().cancel();
                        cncVar.f.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(z2 ? 120L : 180L).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - pl.M(8.0f);
                    uj8 uj8Var = photoViewer.i3;
                    if (uj8Var != null && uj8Var.getVisibility() == 0) {
                        height = pl.T1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    si8 si8Var = photoViewer.U1;
                    if (si8Var != null && photoViewer.a2 != null && si8Var.getVisibility() == 0 && (gj8Var = photoViewer.R1) != null && gj8Var.getVisibility() == 0) {
                        height = pl.T1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - pl.M(8.0f)) - cncVar.f.getHeight();
                    if (cncVar.f.getTranslationY() != M) {
                        cncVar.f.setTranslationY(M);
                    }
                    cncVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                vpc vpcVar = (vpc) this.b;
                vpcVar.setScrollState(0);
                vpcVar.s();
                return;
            case 15:
                lqc lqcVar = (lqc) this.b;
                if (lqcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f = (elapsedRealtime / 200.0f) + lqcVar.g0;
                    lqcVar.g0 = f;
                    lqcVar.setAnimationIdicatorProgress(lqcVar.b0.getInterpolation(f));
                    float f2 = lqcVar.g0;
                    if (f2 > 1.0f) {
                        lqcVar.g0 = 1.0f;
                        f2 = 1.0f;
                    }
                    if (f2 < 1.0f) {
                        pl.e3(lqcVar.j0);
                        return;
                    }
                    lqcVar.K = false;
                    lqcVar.setEnabled(true);
                    kqc kqcVar = lqcVar.E;
                    if (kqcVar != null) {
                        kqcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                wsc wscVar = (wsc) this.b;
                ra1 ra1Var = wscVar.b;
                if (ra1Var != null) {
                    ra1Var.b();
                }
                long c3 = la1.c();
                boolean a = ra1.a(VoIPService.getSharedInstance());
                if (c3 != wscVar.c || a != wscVar.d) {
                    wscVar.c = c3;
                    wscVar.d = a;
                    zk8 zk8Var = wscVar.a;
                    if (zk8Var != null) {
                        zk8Var.e();
                    }
                }
                pl.f3(this, 500L);
                return;
            case 17:
                pyc pycVar = (pyc) this.b;
                if (pycVar.a == null || pycVar.e == null) {
                    return;
                }
                pycVar.e1();
                if (pycVar.s) {
                    pycVar.a.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                wyc wycVar = (wyc) this.b;
                fzc fzcVar = wycVar.H;
                if (wycVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (fzcVar.a) {
                        if (fzcVar.j == 0) {
                            fzcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, (nanoTime - r9) * 1.0E-9f));
                            fzcVar.j = nanoTime;
                            if (fzcVar.i - fzcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f3 = fzcVar.d;
                                fzcVar.d = tg4.A(fzcVar.b, f3, exp, f3);
                                float f4 = fzcVar.e;
                                fzcVar.e = tg4.A(fzcVar.c, f4, exp, f4);
                            }
                        }
                    }
                    wycVar.L = fzcVar.a ? Math.max(-15.0f, Math.min(15.0f, fzcVar.b - fzcVar.d)) : 0.0f;
                    float c4 = wyc.c((fzcVar.a ? Math.max(-15.0f, Math.min(15.0f, fzcVar.c - fzcVar.e)) : 0.0f) * 1.5f, -15.0f, 15.0f);
                    float f5 = wycVar.M;
                    float A = tg4.A(wycVar.L, f5, 1.0f, f5);
                    wycVar.M = A;
                    float f6 = wycVar.N;
                    float A2 = tg4.A(c4, f6, 1.0f, f6);
                    wycVar.N = A2;
                    float f7 = wycVar.f0;
                    wycVar.b((A * f7) + wycVar.O + wycVar.e0, (A2 * f7) + wycVar.P);
                    wycVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                p7d p7dVar = (p7d) this.b;
                e97 e97Var = p7dVar.n;
                if (e97Var == null || p7dVar.getParentActivity() == null || p7dVar.s == null) {
                    return;
                }
                i = ((e) p7dVar).currentAccount;
                kh7.s1(i).Q4(6, 0, e97.B0(e97Var.k), 0L, null);
                pl.f3(p7dVar.s, 25000L);
                return;
            case 20:
                if (t8d.h.remove(this)) {
                    pl.r(this);
                    ((hn1) this.b).run();
                    return;
                }
                return;
            case 21:
                ged gedVar = (ged) this.b;
                c45 c45Var = gedVar.d;
                Context context = gedVar.c;
                c45Var.getClass();
                if (v45.a.getAndSet(true)) {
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
            case 22:
                ((red) this.b).a();
                return;
            case 23:
                w35 w35Var = ((red) ((vp8) this.b).b).b;
                w35Var.d(w35Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((ffd) this.b).k.b(new su2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                igd igdVar = (igd) this.b;
                ReentrantLock reentrantLock = igdVar.o;
                reentrantLock.lock();
                try {
                    igdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 27:
                a();
                return;
            case 28:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            default:
                vmd vmdVar = (vmd) this.b;
                synchronized (vmd.i) {
                    if (vmdVar.d()) {
                        vmdVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ wqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wqa(cgd cgdVar, md mdVar) {
        this.a = (byte) 25;
        this.b = mdVar;
    }
}
