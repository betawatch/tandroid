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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w03 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w03(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:309:0x05bb, code lost:
    
        r12 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x060d, code lost:
    
        r4 = org.telegram.ui.Dictation.DictationAsr.nativeFileNext(r5);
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
        go3 go3Var;
        long nativeFileNew;
        String nativeFileNext;
        int i;
        String nativeFileNext2;
        int i2;
        go3 go3Var2;
        int i3;
        n7g n7gVar;
        n7g n7gVar2;
        SQLiteCursor sQLiteCursor;
        byte b = 5;
        SQLiteCursor sQLiteCursor2 = null;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                sy0 sy0Var = (sy0) this.c;
                int i4 = this.b;
                e T = LaunchActivity.T();
                if (T != null) {
                    sy0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i4);
                    T.presentFragment(premiumPreviewFragment);
                    return;
                }
                return;
            case 1:
                ((in3) this.c).g(this.b);
                return;
            case 2:
                mo3 mo3Var = (mo3) this.c;
                int i5 = this.b;
                int i6 = i5 / 32;
                mo3Var.i = i6;
                if (mo3Var.e.length() > 0) {
                    mo3Var.b(null);
                }
                long o = DictationAsr.o(mo3Var.b);
                if (o == 0) {
                    mo3Var.b(mo3Var.s);
                    return;
                }
                DictationAsr.n0();
                oo3 oo3Var = mo3Var.a;
                synchronized (oo3Var.a) {
                    z = oo3Var.d;
                }
                if (!z) {
                    String a = mo3Var.b.a(mo3Var.c);
                    String str = a.split(",")[0];
                    nativeSessionNew = DictationAsr.nativeSessionNew(o, a, str, DictationAsr.P() ? 4 : 2, !DictationAsr.P());
                    if (nativeSessionNew != 0 && (go3Var = mo3Var.t) != null && !go3Var.a()) {
                        go3 go3Var3 = mo3Var.t;
                        DictationAsr.nativeSessionSetContext(nativeSessionNew, go3Var3.a, go3Var3.b, go3Var3.c, 0.0f);
                    }
                    StringBuilder sb2 = new StringBuilder("Dictation: tinyasr: session ");
                    dd8.r(sb2, mo3Var.b.a, " in ", a, " (from ");
                    sb2.append(str);
                    sb2.append("), audio from ");
                    sb2.append(i6);
                    sb2.append(" ms");
                    qe4.b(sb2.toString());
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i7 = i5;
                    long j = 0;
                    while (true) {
                        try {
                            if (!mo3Var.p) {
                                boolean z3 = mo3Var.o;
                                int c = mo3Var.a.c() - i7;
                                if (c >= 2) {
                                    int min = i7 + Math.min(10240, c & (-2));
                                    byte[] b2 = mo3Var.a.b(i7, min);
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    nativeSessionPush = DictationAsr.nativeSessionPush(nativeSessionNew, b2, 0, b2.length);
                                    j = (SystemClock.elapsedRealtime() - elapsedRealtime2) + j;
                                    try {
                                        mo3Var.q = min;
                                        mo3Var.a(nativeSessionPush);
                                        i7 = min;
                                    } catch (InterruptedException unused) {
                                        i7 = min;
                                        if (mo3Var.p) {
                                            sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                                            sb.append((i7 - i5) / 32);
                                            sb.append(" ms of audio, ");
                                            sb.append(j);
                                            sb.append(" ms busy, ");
                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb.append(" ms in all");
                                            qe4.b(sb.toString());
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(mo3Var.b);
                                        mo3Var.b(mo3Var.s);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = min;
                                        if (mo3Var.p) {
                                            qe4.b("Dictation: tinyasr: cancelled, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                        }
                                        DictationAsr.nativeSessionFree(nativeSessionNew);
                                        DictationAsr.s0(mo3Var.b);
                                        throw th;
                                    }
                                } else if (z3) {
                                    nativeSessionFinish = DictationAsr.nativeSessionFinish(nativeSessionNew);
                                    mo3Var.a(nativeSessionFinish);
                                    qe4.b("Dictation: tinyasr: finished, " + ((i7 - i5) / 32) + " ms of audio, " + j + " ms busy, " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms in all");
                                } else {
                                    Thread.sleep(40L);
                                }
                            }
                        } catch (InterruptedException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (mo3Var.p) {
                        sb = new StringBuilder("Dictation: tinyasr: cancelled, ");
                        sb.append((i7 - i5) / 32);
                        sb.append(" ms of audio, ");
                        sb.append(j);
                        sb.append(" ms busy, ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append(" ms in all");
                        qe4.b(sb.toString());
                    }
                    DictationAsr.nativeSessionFree(nativeSessionNew);
                    DictationAsr.s0(mo3Var.b);
                    mo3Var.b(mo3Var.s);
                    return;
                }
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                oo3 oo3Var2 = mo3Var.a;
                byte[] b3 = oo3Var2.b(i5, oo3Var2.c());
                mo3Var.q = i5 + b3.length;
                if (b3.length < 2) {
                    DictationAsr.s0(mo3Var.b);
                    while (!mo3Var.o && !mo3Var.p) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                    mo3Var.b(mo3Var.s);
                    return;
                }
                int length = b3.length / 2;
                float[] fArr = new float[length];
                int i8 = 0;
                while (i8 < length) {
                    int i9 = i8 << 1;
                    fArr[i8] = ((short) ((b3[i9] & 255) | (b3[i9 + 1] << 8))) / 32768.0f;
                    i8++;
                    z2 = z2;
                }
                nativeFileNew = DictationAsr.nativeFileNew(o, mo3Var.b.a(mo3Var.c), DictationAsr.P() ? (byte) 4 : (byte) 2);
                if (nativeFileNew != 0 && (go3Var2 = mo3Var.t) != null && !go3Var2.a()) {
                    go3 go3Var4 = mo3Var.t;
                    DictationAsr.nativeFileSetContext(nativeFileNew, go3Var4.a, go3Var4.b, go3Var4.c, 0.0f);
                }
                try {
                    if (nativeFileNew == 0) {
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(mo3Var.b);
                        while (!mo3Var.o && !mo3Var.p) {
                            Thread.sleep(10L);
                        }
                    } else {
                        for (int i10 = 0; !mo3Var.p && i10 < length; i10 += i) {
                            try {
                                i = 48000;
                                DictationAsr.nativeFilePush(nativeFileNew, fArr, i10, Math.min(48000, length - i10));
                                while (!mo3Var.p && nativeFileNext2 != null) {
                                    try {
                                        i2 = i;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i;
                                    }
                                    try {
                                        DictationAsr.t(mo3Var.e, new JSONArray(nativeFileNext2), null, 0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        qe4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext2.length() + " chars): " + e.getClass().getSimpleName());
                                        mo3Var.b(null);
                                        i = i2;
                                    }
                                    mo3Var.b(null);
                                    i = i2;
                                }
                            } catch (Throwable th3) {
                                if (nativeFileNew != 0) {
                                    DictationAsr.nativeFileFree(nativeFileNew);
                                }
                                DictationAsr.s0(mo3Var.b);
                                while (!mo3Var.o && !mo3Var.p) {
                                    try {
                                        Thread.sleep(10L);
                                    } catch (InterruptedException unused4) {
                                    }
                                }
                                mo3Var.b(mo3Var.s);
                                throw th3;
                            }
                        }
                        if (!mo3Var.p) {
                            DictationAsr.nativeFileFinish(nativeFileNew);
                            while (!mo3Var.p && nativeFileNext != null) {
                                try {
                                    DictationAsr.t(mo3Var.e, new JSONArray(nativeFileNext), null, 0);
                                } catch (Exception e3) {
                                    qe4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e3.getClass().getSimpleName());
                                }
                                mo3Var.b(null);
                            }
                        }
                        qe4.b("Dictation: tinyasr: file pass in " + mo3Var.c + ", " + (length / 16) + " ms of audio in " + (SystemClock.elapsedRealtime() - elapsedRealtime3) + " ms");
                        if (nativeFileNew != 0) {
                            DictationAsr.nativeFileFree(nativeFileNew);
                        }
                        DictationAsr.s0(mo3Var.b);
                        while (!mo3Var.o && !mo3Var.p) {
                            Thread.sleep(10L);
                        }
                    }
                } catch (InterruptedException unused5) {
                }
                mo3Var.b(mo3Var.s);
                return;
            case 3:
                ip3 ip3Var = (ip3) this.c;
                int i11 = this.b;
                ExecutorService executorService = DictationLid.a;
                ip3Var.d(i11, 0L, null);
                return;
            case 4:
                yjf yjfVar = (yjf) this.c;
                int i12 = this.b;
                ExecutorService executorService2 = DictationLid.a;
                yjfVar.a(Integer.valueOf(i12));
                return;
            case 5:
                ((fz3) this.c).C0(this.b);
                return;
            case 6:
                w34 w34Var = (w34) this.c;
                int i13 = this.b;
                if (w34Var.T1) {
                    a34 a34Var = w34Var.x1;
                    if (a34Var != null && a34Var.j()) {
                        try {
                            w34Var.y.performHapticFeedback(3);
                        } catch (Exception unused6) {
                        }
                    }
                    w34Var.U1 = true;
                    int max = Math.max(50, i13 - 100);
                    pm.i3(new w03((Object) w34Var, max, (byte) 6), max);
                    return;
                }
                return;
            case 7:
                p54 p54Var = (p54) this.c;
                p54Var.Q = this.b;
                p54Var.P = true;
                try {
                    p54Var.performHapticFeedback(3, 2);
                } catch (Exception unused7) {
                }
                ValueAnimator valueAnimator = p54Var.U;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = p54Var.V;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                p54Var.U = duration;
                duration.setInterpolator(t43.f);
                p54Var.U.addUpdateListener(new l54(p54Var, b));
                p54Var.U.addListener(new m54(p54Var, r8));
                p54Var.U.start();
                return;
            case 8:
                o84 o84Var = (o84) this.c;
                int i14 = this.b;
                ua3 ua3Var = o84Var.Q;
                cl Q = ua3Var.Q();
                ua3Var.V(Q, 1034, new qa3(Q, i14, b));
                return;
            case 9:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.c;
                int i15 = this.b;
                boolean z4 = FilesMigrationService.c;
                of4.u();
                ((NotificationManager) filesMigrationService.getSystemService("notification")).notify(ws7.X4, ol.a(filesMigrationService, vu7.n0).setContentTitle(rf6.M0(2131748031, null)).setContentText(i15 + "/" + filesMigrationService.a).setSmallIcon(R.drawable.notification).setAutoCancel(false).setProgress(filesMigrationService.a, i15, false).build());
                return;
            case 10:
                ((v24) this.c).C0(this.b, 0, null);
                return;
            case 11:
                ((x05) this.c).A0(this.b, true);
                return;
            case 12:
                int i16 = this.b;
                mj6 mj6Var = (mj6) this.c;
                c F = c.F(i16);
                ws7 f = ws7.f(i16);
                m75 m75Var = new m75(f, mj6Var, F, i16);
                f.a(m75Var, ws7.i4);
                pm.i3(m75Var, 10000L);
                if (F.e == null && F.D < 0) {
                    F.o0();
                }
                F.m0();
                m75Var.a();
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
                ws7.f(this.b).n((ca5) this.c, ws7.i4);
                return;
            case 15:
                aa2 aa2Var = (aa2) this.c;
                int i18 = this.b;
                rd5 rd5Var = (rd5) aa2Var.c;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.setAudioOutput(i18);
                    rd5Var.m5 = Integer.valueOf(i18);
                }
                j41 j41Var = new j41(rd5Var.H, new i63());
                Resources resources = rd5Var.getContext().getResources();
                if (i18 == 2) {
                    i3 = R.drawable.msg_voice_bluetooth;
                } else if (i18 == 0) {
                    i3 = R.drawable.msg_voice_speaker;
                } else {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    i3 = (sharedInstance2 == null || !sharedInstance2.isHeadsetPlugged()) ? R.drawable.msg_voice_phone : R.drawable.msg_voice_headphones;
                }
                j41Var.M(resources.getDrawable(i3).mutate(), rd5.T0(i18)).k(rd5Var.b1());
                return;
            case 16:
                mg5 mg5Var = (mg5) this.c;
                int i19 = this.b;
                AnimatorSet animatorSet = new AnimatorSet();
                int childCount = mg5Var.n.getChildCount();
                for (int i20 = 0; i20 < childCount; i20++) {
                    View childAt = mg5Var.n.getChildAt(i20);
                    mg5Var.n.getClass();
                    if (RecyclerView.U(childAt) >= i19) {
                        childAt.setAlpha(0.0f);
                        int min2 = (int) ((Math.min(mg5Var.n.getMeasuredHeight(), Math.max(0, childAt.getTop())) / mg5Var.n.getMeasuredHeight()) * 100.0f);
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        ofFloat.setStartDelay(min2);
                        ofFloat.setDuration(200L);
                        animatorSet.playTogether(ofFloat);
                    }
                }
                animatorSet.start();
                return;
            case 17:
                ov5 ov5Var = (ov5) this.c;
                int i21 = this.b;
                int i22 = ov5.H;
                ov5Var.a(R.drawable.intro_powerful_mask, 17, i21, true);
                ov5Var.c();
                ov5Var.b(ov5Var.w, 23, true);
                ov5Var.d();
                Intro.a(i21);
                return;
            case 18:
                oh8 oh8Var = (oh8) this.c;
                int i23 = this.b;
                kjb kjbVar = oh8Var.p1;
                oh8Var.o0(kjbVar, null);
                jc8.e(i23).j(kjbVar.c);
                return;
            case 19:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i24 = this.b;
                String str2 = LaunchActivity.I1;
                ConnectionsManager.getInstance(launchActivity.S).cancelRequest(i24, true);
                return;
            case 20:
                ((ej6) this.c).a.f[this.b].E(1.0f);
                return;
            case 21:
                bf bfVar = (bf) this.c;
                int i25 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    bfVar.o(i25);
                    return;
                } catch (Exception e4) {
                    qe4.g(e4, true);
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
                rr6 rr6Var = (rr6) this.c;
                int i27 = this.b;
                MediaController mediaController2 = rr6Var.a;
                if (i27 == 1) {
                    if (mediaController2.H(mediaController2.y0) && !mediaController2.G()) {
                        mediaController2.P(mediaController2.y0, true);
                    } else if (mediaController2.I()) {
                        mediaController2.A0(2, 0, false, false);
                    }
                    px3 px3Var = px3.Q1;
                    if (px3Var != null && (n7gVar2 = px3Var.l1) != null && n7gVar2.x) {
                        n7gVar2.a.f0();
                        n7gVar2.n();
                        n7gVar2.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                if (i27 == 0) {
                    mediaController2.a0 = false;
                    return;
                }
                if (i27 == 2) {
                    px3 px3Var2 = px3.Q1;
                    if (px3Var2 != null && (n7gVar = px3Var2.l1) != null && n7gVar.x) {
                        n7gVar.a.f0();
                        n7gVar.n();
                        n7gVar.j0.d(true, true);
                    }
                    mediaController2.a0 = true;
                    return;
                }
                return;
            case 24:
                cw6 cw6Var = (cw6) this.c;
                int i28 = this.b;
                cw6Var.Z[i28] = false;
                cw6Var.a0[i28] = true;
                Runnable[] runnableArr = cw6Var.Y;
                Runnable runnable = runnableArr[i28];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[i28] = null;
                    return;
                }
                return;
            case 25:
                ((k67) this.c).b.b.I(this.b);
                return;
            case 26:
                int i29 = this.b;
                ijd ijdVar = (ijd) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = wi7.c0(i29).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM app_config").stepThis().dispose();
                        if (ijdVar != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO app_config VALUES(?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ijdVar.getObjectSize());
                            ijdVar.serializeToStream(nativeByteBuffer);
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
                    qe4.g(e5, true);
                    return;
                }
            case 27:
                int i30 = this.b;
                cld cldVar = (cld) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase2 = wi7.c0(i30).b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.executeFast("DELETE FROM effects").stepThis().dispose();
                        if (cldVar != null) {
                            SQLitePreparedStatement executeFast2 = sQLiteDatabase2.executeFast("INSERT INTO effects VALUES(?)");
                            executeFast2.requery();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(cldVar.getObjectSize());
                            cldVar.serializeToStream(nativeByteBuffer2);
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
                    qe4.g(e6, true);
                    return;
                }
            case 28:
                ?? r1 = this.b;
                rjf rjfVar = (rjf) this.c;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = wi7.c0(r1).b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteCursor = sQLiteDatabase3.queryFinalized("SELECT data FROM web_browser_settings", new Object[0]);
                            try {
                                qfd qfdVar = sQLiteCursor.next() ? (qfd) sQLiteCursor.tlObjectValue(0, new u27((byte) 27), true) : null;
                                if (qfdVar instanceof rfd) {
                                    rfd rfdVar = (rfd) qfdVar;
                                    rjfVar.a(Long.valueOf(rfdVar.hash), rfdVar);
                                } else {
                                    rjfVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e7) {
                                e = e7;
                                qe4.g(e, true);
                                rjfVar.a(0L, null);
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
                rfd rfdVar2 = (rfd) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase4 = wi7.c0(i31).b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (rfdVar2 != null) {
                            SQLitePreparedStatement executeFast3 = sQLiteDatabase4.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast3.requery();
                            executeFast3.bindTlObject(1, rfdVar2);
                            executeFast3.step();
                            executeFast3.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e9) {
                    qe4.g(e9, true);
                    return;
                }
        }
    }

    public /* synthetic */ w03(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
