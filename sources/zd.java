// default package

import android.os.Looper;
import android.util.SparseArray;
import android.util.StateSet;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zd(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:329:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0523  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        int i2;
        int i3;
        File file;
        int i4;
        long j2;
        int i5;
        long j3;
        long j4;
        long j5;
        CharSequence T2;
        int i6;
        byte b = this.a;
        int i7 = 3;
        int i8 = 4;
        int i9 = 1;
        boolean z = false;
        boolean z2 = false;
        int i10 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v86 v86Var = (v86) obj;
                ArrayList v = wv2.r(i10).v(11);
                String M0 = xd6.M0(2131751198, null);
                if (v != null && !v.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < v.size()) {
                            if (v.get(i11) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = xd6.M0(2131751198, null);
                            } else {
                                if ((v.get(i11) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i11) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = xd6.M0(2131751199, null);
                                }
                                i11++;
                            }
                        }
                    }
                }
                v86Var.setText(hl.F2(hl.O2(M0, -1, 0, new se(v, (byte) 0), null), true, hl.M(2.6666667f), hl.M(0.66f)));
                break;
            case 1:
                lq7.f(i10).k(4, new Object[0]);
                hl.e3(new ue((mh7) obj, (byte) 1), 250L);
                break;
            case 2:
                ef7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 3:
                ((e00) obj).b.onAudioFocusChange(i10);
                break;
            case 4:
                o30 o30Var = (o30) ((uh2) obj).c;
                String str = egc.a;
                sv4 sv4Var = ((y64) o30Var).a.C;
                x64 x64Var = new x64(i10);
                sv4Var.getClass();
                u0f.p(Looper.myLooper() == ((ukb) sv4Var.c).a.getLooper());
                sv4Var.a++;
                sv4Var.m(new z20(sv4Var, x64Var, (byte) 5));
                sv4Var.t(Integer.valueOf(i10));
                break;
            case 5:
                File file2 = (File) obj;
                Set set = t60.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (g11.a) {
                    ed4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                boolean z3 = false;
                while (i12 < 4) {
                    if (wec.h(i12).o()) {
                        x51 x51Var = wec.h(i12).getMessagesController().i4;
                        arrayList.add(x51Var);
                        if (x51Var.e().size() > 0) {
                            z3 = true;
                        }
                    }
                    i12++;
                    z3 = z3;
                }
                int[] iArr = new int[4];
                boolean z4 = true;
                long j6 = Long.MAX_VALUE;
                for (int i13 = 0; i13 < 4; i13++) {
                    int i14 = qia.q().getInt(jl9.j(i13, "keep_media_type_"), x51.b(i13));
                    iArr[i13] = i14;
                    if (i14 != 2) {
                        z4 = false;
                    }
                    long a = x51.a(i14);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = lp5.z().h();
                long j7 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i15 < h.size()) {
                    if (z4 && (h.keyAt(i15) == i9 || h.keyAt(i15) == i7)) {
                        i4 = i7;
                        j2 = currentTimeMillis;
                        i5 = i9;
                    } else {
                        int i17 = h.keyAt(i15) == i8 ? i9 : 0;
                        try {
                            File[] listFiles = ((File) h.valueAt(i15)).listFiles();
                            i4 = i7;
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                if (listFiles != null) {
                                    for (int i18 = 0; i18 < listFiles.length; i18++) {
                                        if (!listFiles[i18].isDirectory() && !set.contains(listFiles[i18].getAbsolutePath())) {
                                            arrayList2.add(new w51(listFiles[i18]));
                                        }
                                    }
                                }
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    ((x51) arrayList.get(i19)).g(arrayList2);
                                }
                                int i20 = 0;
                                while (i20 < arrayList2.size()) {
                                    w51 w51Var = (w51) arrayList2.get(i20);
                                    boolean z5 = w51Var.d;
                                    File file3 = w51Var.a;
                                    try {
                                        if (z5) {
                                            j4 = x51.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i21 = w51Var.b;
                                            if (i21 == 2) {
                                                continue;
                                            } else {
                                                if (i21 >= 0) {
                                                    j3 = x51.a(i21);
                                                } else {
                                                    int i22 = w51Var.c;
                                                    if (i22 >= 0) {
                                                        j3 = x51.a(iArr[i22]);
                                                    } else if (i17 == 0) {
                                                        j3 = j6;
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                if (j3 != Long.MAX_VALUE) {
                                                    j4 = j3;
                                                } else {
                                                    continue;
                                                }
                                            }
                                            i20++;
                                            currentTimeMillis = j2;
                                        }
                                        long lastUsageFileTime = Utilities.getLastUsageFileTime(file3.getAbsolutePath());
                                        if (lastUsageFileTime > 316000000 && lastUsageFileTime < j5 && !set.contains(file3.getPath())) {
                                            try {
                                                if (g11.a) {
                                                    i16++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                            }
                                        }
                                        i20++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        ed4.g(th, true);
                                        i15++;
                                        i9 = i5;
                                        i7 = i4;
                                        currentTimeMillis = j2;
                                        i8 = 4;
                                    }
                                    j5 = i10 - j4;
                                }
                                j2 = currentTimeMillis;
                                i5 = 1;
                            } catch (Throwable th2) {
                                th = th2;
                                j2 = currentTimeMillis;
                                i5 = 1;
                                ed4.g(th, true);
                                i15++;
                                i9 = i5;
                                i7 = i4;
                                currentTimeMillis = j2;
                                i8 = 4;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i4 = i7;
                        }
                    }
                    i15++;
                    i9 = i5;
                    i7 = i4;
                    currentTimeMillis = j2;
                    i8 = 4;
                }
                long j8 = currentTimeMillis;
                int i23 = i9;
                int i24 = qia.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i24 != Integer.MAX_VALUE) {
                    long j9 = i24 == i23 ? 314572800L : (i24 << 20) * 1000;
                    long j10 = 0;
                    for (int i25 = 0; i25 < h.size(); i25++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i25)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i26 = 0; i26 < h.size(); i26++) {
                            t60.a((File) h.valueAt(i26), arrayList3);
                        }
                        for (int i27 = 0; i27 < arrayList.size(); i27++) {
                            ((x51) arrayList.get(i27)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new ta((byte) 4));
                        j = 0;
                        int i28 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i28 < arrayList3.size()) {
                                if (((s60) arrayList3.get(i28)).b == 2) {
                                    i = i16;
                                } else {
                                    i = i16;
                                    if (((s60) arrayList3.get(i28)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((s60) arrayList3.get(i28)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((s60) arrayList3.get(i28)).a.delete();
                                        } catch (Exception unused) {
                                        }
                                        if (j10 >= j9) {
                                        }
                                    }
                                }
                                i28++;
                                i16 = i;
                            } else {
                                i = i16;
                            }
                        }
                        file = new File(file2, "acache");
                        if (file.exists()) {
                            try {
                                Utilities.clearDir(file.getAbsolutePath(), 0, i10 - 86400, false);
                            } catch (Throwable th4) {
                                ed4.g(th4, true);
                            }
                        }
                        ef7.e1().edit().putInt("lastKeepMediaCheckTime", qia.G).apply();
                        if (!g11.a) {
                            ed4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + hl.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + hl.j0(j, false, false) + " unknownTimeFiles " + i2);
                            break;
                        }
                    }
                }
                i = i16;
                j = 0;
                i2 = 0;
                i3 = 0;
                file = new File(file2, "acache");
                if (file.exists()) {
                }
                ef7.e1().edit().putInt("lastKeepMediaCheckTime", qia.G).apply();
                if (!g11.a) {
                }
                break;
            case 6:
                ((w60) ((rq9) obj).b).Z(i10, true);
                break;
            case 7:
                ((a70) obj).u(i10);
                break;
            case 8:
                jd0 jd0Var = (jd0) obj;
                if (jd0Var.b) {
                    ngc ngcVar = jd0Var.d;
                    if (ngcVar != null) {
                        ngcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            jd0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    jd0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    hl.e3(new zd((Object) jd0Var, max, (byte) 8), max);
                    break;
                }
                break;
            case 9:
                id[] idVarArr = (id[]) obj;
                id idVar = idVarArr[0];
                if (idVar != null) {
                    try {
                        idVar.setOnCancelListener(new k01(i10, z ? 1 : 0));
                        idVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 10:
                wb1 wb1Var = (wb1) obj;
                ni5 ni5Var = wb1Var.d1;
                if (wb1Var.b1 != i10) {
                    wb1Var.setTimer(i10);
                    ngc ngcVar2 = wb1Var.r1;
                    if (ngcVar2 != null) {
                        ngcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        T2 = xd6.M0(wb1Var.q1 ? 2131743773 : 2131743778, null);
                        ni5Var.h = wb1Var.getMeasuredWidth();
                        ni5Var.q(false);
                        ni5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        ni5Var.f0 = hl.M(0.0f);
                        ni5Var.e0 = -hl.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        T2 = xd6.M0(wb1Var.q1 ? 2131743772 : 2131743777, null);
                        ni5Var.h = wb1Var.getMeasuredWidth();
                        ni5Var.q(false);
                        ni5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        ni5Var.f0 = hl.M(0.0f);
                        ni5Var.e0 = -hl.M(1.0f);
                    } else if (i10 > 0) {
                        T2 = hl.T2(xd6.G(i10, wb1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        ni5Var.q(true);
                        ni5Var.h = ni5.a(T2, ni5Var.getTextPaint());
                        ni5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        ni5Var.f0 = hl.M(2.0f);
                        ni5Var.e0 = 0.0f;
                    }
                    ni5Var.setTranslationY(((-Math.min(hl.M(34.0f), wb1Var.getEditTextHeight())) - hl.M(14.0f)) * (wb1Var instanceof xe8 ? -1.0f : 1.0f));
                    ni5Var.u(T2);
                    p59 p59Var = new p59(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, hl.M(34.0f), hl.M(34.0f));
                    p59Var.start();
                    ni5Var.m(p59Var);
                    ni5Var.w();
                    wb1Var.o1 = false;
                    hl.r(wb1Var.p1);
                    wb1Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((yb1) obj).a(Integer.valueOf(i10));
                break;
            case 12:
                ((yb1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((fj1) obj).f.c(i10);
                break;
            case 14:
                cv1 cv1Var = ((eq1) obj).g;
                if (cv1Var.pc == i10) {
                    cv1Var.gb();
                    break;
                }
                break;
            case 15:
                ((lq1) obj).a.I(this.b, 0, 0, 0, true, true);
                break;
            case 16:
                cv1 cv1Var2 = ((fq1) obj).g;
                if (cv1Var2.pc == i10) {
                    cv1Var2.gb();
                    break;
                }
                break;
            case 17:
                cv1 cv1Var3 = ((eq1) obj).g;
                if (cv1Var3.pc == i10) {
                    cv1Var3.gb();
                    break;
                }
                break;
            case 18:
                cv1 cv1Var4 = ((fq1) obj).g;
                if (cv1Var4.pc == i10) {
                    cv1Var4.gb();
                    break;
                }
                break;
            case 19:
                cv1 cv1Var5 = ((fq1) obj).g;
                if (cv1Var5.pc == i10) {
                    cv1Var5.gb();
                    break;
                }
                break;
            case 20:
                cv1 cv1Var6 = ((qt1) obj).D0;
                cv1Var6.C0.g1(i10, cv1Var6.O4);
                break;
            case 21:
                i6 = ((e) ((mu1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 22:
                ((rrc) obj).a(Integer.valueOf(i10));
                break;
            case 23:
                ((rrc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                jb4 jb4Var = (jb4) obj;
                String i29 = gb4.i(i10);
                if (i29 != null) {
                    gb4.e.postRunnable(new za4(i29, jb4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 25:
                i62 i62Var = (i62) obj;
                UndoView undoView = i62Var.Q.x;
                if (i10 == i62Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 26:
                rq9 rq9Var = (rq9) obj;
                rq9Var.getClass();
                try {
                    ((yq1) rq9Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    ed4.g(th5, true);
                    return;
                }
            case 27:
                fc2 fc2Var = ((sb2) obj).a;
                int i30 = fc2Var.N5;
                if (i10 == i30) {
                    wo0 wo0Var = (wo0) fc2Var.I5.get(i30);
                    if (wo0Var != null) {
                        hf0 hf0Var = wo0Var.s;
                        if (hf0Var != null) {
                            hf0Var.setState(StateSet.NOTHING);
                        }
                        wo0Var.c(false);
                        if (!fc2Var.Q5.r1) {
                            if (wo0Var.j != null) {
                                fc2Var.o();
                            } else if (wo0Var.i != null) {
                                fc2Var.o();
                                zb2 zb2Var = fc2Var.fb;
                                if (zb2Var != null) {
                                    zb2Var.l0(fc2Var, wo0Var.i);
                                }
                            }
                        }
                    }
                    fc2Var.N5 = -1;
                    fc2Var.r2();
                    break;
                }
                break;
            case 28:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
            default:
                nx0 nx0Var = (nx0) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    nx0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i10);
                    S.presentFragment(premiumPreviewFragment);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
