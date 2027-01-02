// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.NotificationManager;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.Property;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.Intro;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wz2(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:310:0x05c3, code lost:
    
        r12 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0615, code lost:
    
        r5 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARN: Type inference failed for: r1v78, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        long nativeSessionNew;
        StringBuilder sb;
        String nativeSessionPush;
        String nativeSessionFinish;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        wm3 wm3Var;
        int i3;
        i7g i7gVar;
        i7g i7gVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        SQLiteCursor sQLiteCursor2 = null;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ny0 ny0Var = (ny0) this.c;
                int i4 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    ny0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i4);
                    T.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((uw9) this.c).g(this.b);
                return;
            case 2:
                cn3 cn3Var = (cn3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                cn3Var.i = i6;
                if (cn3Var.e.length() > 0) {
                    cn3Var.b(null);
                }
                long o = DictationAsr.o(cn3Var.b);
                if (o == 0) {
                    cn3Var.b(cn3Var.r);
                    return;
                }
                DictationAsr.n0();
                en3 en3Var = cn3Var.a;
                synchronized (en3Var.a) {
                    z = en3Var.d;
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    en3 en3Var2 = cn3Var.a;
                    byte[] b2 = en3Var2.b(i5, en3Var2.c());
                    cn3Var.q = i5 + b2.length;
                    if (b2.length < 2) {
                        DictationAsr.s0(cn3Var.b);
                        while (!cn3Var.o && !cn3Var.p) {
                            try {
                                Thread.sleep(10L);
                            } catch (InterruptedException unused) {
                            }
                        }
                        cn3Var.b(cn3Var.r);
                        return;
                    }
                    int length = b2.length / 2;
                    float[] fArr = new float[length];
                    int i7 = 0;
                    while (i7 < length) {
                        int i8 = i7 << 1;
                        fArr[i7] = ((short) ((b2[i8] & 255) | (b2[i8 + 1] << 8))) / 32768.0f;
                        i7++;
                        z2 = z2;
                    }
                    ym3 ym3Var = cn3Var.b;
                    String str = cn3Var.c;
                    ym3Var.getClass();
                    nativeFileNew = DictationAsr.nativeFileNew(o, DictationAsr.K0(ym3Var, str), DictationAsr.O() ? (byte) 4 : (byte) 2);
                    if (nativeFileNew != 0 && (wm3Var = cn3Var.s) != null && !wm3Var.a()) {
                        wm3 wm3Var2 = cn3Var.s;
                        DictationAsr.nativeFileSetContext(nativeFileNew, wm3Var2.a, wm3Var2.b, wm3Var2.c, 0.0f);
                    }
                    try {
                        if (nativeFileNew == 0) {
                            if (nativeFileNew != 0) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.s0(cn3Var.b);
                            while (!cn3Var.o && !cn3Var.p) {
                                Thread.sleep(10L);
                            }
                        } else {
                            for (int i9 = 0; !cn3Var.p && i9 < length; i9 += i) {
                                try {
                                    i = 48000;
                                    DictationAsr.nativeFilePush(nativeFileNew, fArr, i9, Math.min(48000, length - i9));
                                    while (!cn3Var.p && nativeFileNext2 != null) {
                                        try {
                                            i2 = i;
                                        } catch (Exception e) {
                                            e = e;
                                            i2 = i;
                                        }
                                        try {
                                            DictationAsr.t(cn3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            xc4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                            cn3Var.b(null);
                                            i = i2;
                                        }
                                        cn3Var.b(null);
                                        i = i2;
                                    }
                                } catch (Throwable th) {
                                    if (nativeFileNew != 0) {
                                        DictationAsr.nativeFileFree(nativeFileNew);
                                    }
                                    DictationAsr.s0(cn3Var.b);
                                    while (!cn3Var.o && !cn3Var.p) {
                                        try {
                                            Thread.sleep(10L);
                                        } catch (InterruptedException unused2) {
                                        }
                                    }
                                    cn3Var.b(cn3Var.r);
                                    throw th;
                                }
                            }
                            if (!cn3Var.p) {
                                DictationAsr.nativeFileFinish(nativeFileNew);
                                while (!cn3Var.p && nativeFileNext != null) {
                                    try {
                                        DictationAsr.t(cn3Var.e, new JSONArray(nativeFileNext), null, 0);
                                    } catch (Exception e3) {
                                        xc4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                    }
                                    cn3Var.b(null);
                                }
                            }
                            xc4.b("Dictation: tinyasr: file pass in " + cn3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                            if (nativeFileNew != 0) {
                                DictationAsr.nativeFileFree(nativeFileNew);
                            }
                            DictationAsr.s0(cn3Var.b);
                            while (!cn3Var.o && !cn3Var.p) {
                                Thread.sleep(10L);
                            }
                        }
                    } catch (InterruptedException unused3) {
                    }
                    cn3Var.b(cn3Var.r);
                    return;
                }
                ym3 ym3Var2 = cn3Var.b;
                String str2 = cn3Var.c;
                ym3Var2.getClass();
                String K0 = DictationAsr.K0(ym3Var2, str2);
                nativeSessionNew = DictationAsr.nativeSessionNew(o, K0, DictationAsr.O() ? 4 : 2, !DictationAsr.O());
                if (nativeSessionNew == 0) {
                    xc4.d("Dictation: tinyasr: no session " + cn3Var.b.a + " in " + K0);
                    DictationAsr.s0(cn3Var.b);
                    while (!cn3Var.o && !cn3Var.p) {
                        try {
                            Thread.sleep(40L);
                        } catch (InterruptedException unused4) {
                        }
                    }
                    cn3Var.b(cn3Var.r);
                    return;
                }
                wm3 wm3Var3 = cn3Var.s;
                if (wm3Var3 != null && !wm3Var3.a()) {
                    wm3 wm3Var4 = cn3Var.s;
                    DictationAsr.nativeSessionSetContext(nativeSessionNew, wm3Var4.a, wm3Var4.b, wm3Var4.c, 0.0f);
                }
                StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                s98.r(sb2, cn3Var.b.a, " in ", K0, ", audio from ");
                sb2.append(i6);
                sb2.append(" ms");
                xc4.b(sb2.toString());
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                int i10 = i5;
                long j = 0;
                while (true) {
                    try {
                        if (!cn3Var.p) {
                            boolean z3 = cn3Var.o;
                            int c = cn3Var.a.c() - i10;
                            if (c >= 2) {
                                int min = i10 + Math.min(10240, c & (-2));
                                byte[] b3 = cn3Var.a.b(i10, min);
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b3, 0, b3.length);
                                j = (SystemClock.elapsedRealtime() - elapsedRealtime3) + j;
                                try {
                                    cn3Var.q = min;
                                    cn3Var.a(nativeSessionPush);
                                    i10 = min;
                                } catch (InterruptedException unused5) {
                                    i10 = min;
                                    if (cn3Var.p) {
                                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                        sb.append((i10 - i5) / 32);
                                        sb.append(" ms of audio, ");
                                        sb.append(j);
                                        sb.append(" ms busy, ");
                                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                                        sb.append(" ms in all");
                                        xc4.b(sb.toString());
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.s0(cn3Var.b);
                                    cn3Var.b(cn3Var.r);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i10 = min;
                                    if (cn3Var.p) {
                                        xc4.b("Dictation: tinyasr: cancelled, " + ((i10 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                                    }
                                    DictationAsr.nativeSessionFree(nativeSessionNew);
                                    DictationAsr.s0(cn3Var.b);
                                    throw th;
                                }
                            } else if (z3) {
                                nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                cn3Var.a(nativeSessionFinish);
                                xc4.b("Dictation: tinyasr: finished, " + ((i10 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms in all");
                            } else {
                                Thread.sleep(40L);
                            }
                        }
                    } catch (InterruptedException unused6) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (cn3Var.p) {
                    sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                    sb.append((i10 - i5) / 32);
                    sb.append(" ms of audio, ");
                    sb.append(j);
                    sb.append(" ms busy, ");
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                    sb.append(" ms in all");
                    xc4.b(sb.toString());
                }
                DictationAsr.nativeSessionFree(nativeSessionNew);
                DictationAsr.s0(cn3Var.b);
                cn3Var.b(cn3Var.r);
                return;
            case 3:
                zn3 zn3Var = (zn3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                zn3Var.e(i11, 0L, null);
                return;
            case 4:
                xjf xjfVar = (xjf) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                xjfVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((sx3) this.c).D0(this.b);
                return;
            case 6:
                d24 d24Var = (d24) this.c;
                int i13 = this.b;
                if (d24Var.T1) {
                    i14 i14Var = d24Var.x1;
                    if (i14Var != null && i14Var.z0()) {
                        try {
                            d24Var.y.performHapticFeedback(3);
                        } catch (Exception unused7) {
                        }
                    }
                    d24Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    pm.i3(new wz2((Object) d24Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                y34 y34Var = (y34) this.c;
                y34Var.Q = this.b;
                y34Var.P = true;
                try {
                    y34Var.performHapticFeedback(3, 2);
                } catch (Exception unused8) {
                }
                ValueAnimator valueAnimator = y34Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = y34Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                y34Var.U = duration;
                duration.setInterpolator(q33.f);
                y34Var.U.addUpdateListener(new u34(y34Var, b));
                y34Var.U.addListener(new v34(y34Var, r8));
                y34Var.U.start();
                return;
            case 8:
                w64 w64Var = (w64) this.c;
                int i14 = this.b;
                p93 p93Var = w64Var.Q;
                cl Q = p93Var.Q();
                p93Var.V(Q, 1034, new l93(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                vd4.u();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(jq7.X4, ol.a(filesMigrationService, is7.n0).setContentTitle(md6.M0(2131748031, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((e14) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((bz4) this.c).B0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                hh6 hh6Var = (hh6) this.c;
                c F = c.F(i16);
                jq7 f = jq7.f(i16);
                q55 q55Var = new q55(f, hh6Var, F, i16);
                f.a(q55Var, jq7.i4);
                pm.i3(q55Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                q55Var.a();
                return;
            case 13:
                c cVar = (c) this.c;
                int i17 = this.b;
                HashSet hashSet = cVar.H;
                hashSet.remove(Integer.valueOf(i17));
                if (hashSet.isEmpty()) {
                    cVar.g0();
                    return;
                }
                return;
            case 14:
                jq7.f(this.b).n((g85) this.c, jq7.i4);
                return;
            case 15:
                wq1 wq1Var = (wq1) this.c;
                int i18 = this.b;
                vb5 vb5Var = (vb5) wq1Var.c;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    vb5Var.m5 = Integer.valueOf(i18);
                }
                d41 d41Var = new d41(vb5Var.H, new d53());
                Resources resources = vb5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                d41Var.N(resources.getDrawable(i3).mutate(), vb5.T0(i18)).k(vb5Var.b1());
                return;
            case 16:
                qe5 qe5Var = (qe5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = qe5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = qe5Var.n.getChildAt(i20);
                    qe5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(qe5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / qe5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                pt5 pt5Var = (pt5) this.c;
                int i21 = this.b;
                int i22 = pt5.H;
                pt5Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                pt5Var.c();
                pt5Var.b(pt5Var.w, 23, true);
                pt5Var.d();
                Intro.a(i21);
                return;
            case 18:
                ue8 ue8Var = (ue8) this.c;
                int i23 = this.b;
                ceb cebVar = ue8Var.p1;
                ue8Var.o0(cebVar, null);
                r98.e(i23).j(cebVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str3 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((zg6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                bf bfVar = (bf) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    bfVar.o(i25);
                    return;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    return;
                }
            case 22:
                MediaController mediaController = (MediaController) this.c;
                int i26 = this.b;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (i26 == -1) {
                    if (mediaController.H(mediaController.y0) && !mediaController.G()) {
                        mediaController.P(mediaController.y0, true);
                    }
                    mediaController.Y = (byte) 0;
                    mediaController.b0 = (byte) 0;
                } else if (i26 == 1) {
                    mediaController.b0 = (byte) 2;
                    if (mediaController.c0) {
                        mediaController.c0 = false;
                        if (mediaController.H(mediaController.y0) && mediaController.G()) {
                            mediaController.Q(mediaController.y0);
                        }
                    }
                } else if (i26 == -3) {
                    mediaController.b0 = (byte) 1;
                } else if (i26 == -2) {
                    mediaController.b0 = (byte) 0;
                    if (mediaController.H(mediaController.y0) && !mediaController.G()) {
                        mediaController.P(mediaController.y0, true);
                        mediaController.c0 = true;
                    }
                }
                mediaController.l0();
                return;
            case 23:
                jp6 jp6Var = (jp6) this.c;
                int i27 = this.b;
                MediaController mediaController2 = jp6Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    ew3 ew3Var = ew3.Q1;
                    if (ew3Var != null && (i7gVar2 = ew3Var.l1) != null && i7gVar2.x) {
                        i7gVar2.a.f0();
                        i7gVar2.n();
                        i7gVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    ew3 ew3Var2 = ew3.Q1;
                    if (ew3Var2 != null && (i7gVar = ew3Var2.l1) != null && i7gVar.x) {
                        i7gVar.a.f0();
                        i7gVar.n();
                        i7gVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                ut6 ut6Var = (ut6) this.c;
                int i28 = this.b;
                ut6Var.Z[i28] = false;
                ut6Var.a0[i28] = true;
                Runnable[] runnableArr = ut6Var.Y;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((a47) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                mjd mjdVar = (mjd) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = hg7.c0(i29).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM app_config").stepThis().dispose();
                        if (mjdVar != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO app_config VALUES(?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(mjdVar.getObjectSize());
                            mjdVar.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(1, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    xc4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                gld gldVar = (gld) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = hg7.c0(i30).b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.executeFast("DELETE FROM effects").stepThis().dispose();
                        if (gldVar != null) {
                            SQLitePreparedStatement executeFast2 = sQLiteDatabase2.executeFast("INSERT INTO effects VALUES(?)");
                            executeFast2.requery();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(gldVar.getObjectSize());
                            gldVar.serializeToStream(nativeByteBuffer2);
                            executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast2.step();
                            nativeByteBuffer2.reuse();
                            executeFast2.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    xc4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                qjf qjfVar = (qjf) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = hg7.c0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                tfd tfdVar = sQLiteCursor.next() ? (tfd) sQLiteCursor.tlObjectValue(0, new m07((byte) 27), true) : null;
                                if (tfdVar instanceof ufd) {
                                    ufd ufdVar = (ufd) tfdVar;
                                    qjfVar.a(Long.valueOf(ufdVar.hash), ufdVar);
                                } else {
                                    qjfVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                xc4.g(e, true);
                                qjfVar.a(0L, null);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteCursor2 = r1;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    sQLiteCursor = null;
                } catch (Throwable th5) {
                    th = th5;
                    if (sQLiteCursor2 != null) {
                    }
                    throw th;
                }
            default:
                int i31 = this.b;
                ufd ufdVar2 = (ufd) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = hg7.c0(i31).b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (ufdVar2 != null) {
                            SQLitePreparedStatement executeFast3 = sQLiteDatabase4.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast3.requery();
                            executeFast3.bindTlObject(1, ufdVar2);
                            executeFast3.step();
                            executeFast3.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    xc4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ wz2(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
