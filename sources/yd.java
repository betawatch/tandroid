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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yd(int i, Object obj, byte b) {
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
                t96 t96Var = (t96) obj;
                ArrayList v = pw2.r(i10).v(11);
                String M0 = ue6.M0(2131751198, null);
                if (v != null && !v.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < v.size()) {
                            if (v.get(i11) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = ue6.M0(2131751198, null);
                            } else {
                                if ((v.get(i11) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i11) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = ue6.M0(2131751199, null);
                                }
                                i11++;
                            }
                        }
                    }
                }
                t96Var.setText(gl.F2(gl.O2(M0, -1, 0, new re(v, (byte) 0), null), true, gl.M(2.6666667f), gl.M(0.66f)));
                break;
            case 1:
                or7.f(i10).k(4, new Object[0]);
                gl.e3(new te((mi7) obj, (byte) 1), 250L);
                break;
            case 2:
                fg7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 3:
                ((p00) obj).b.onAudioFocusChange(i10);
                break;
            case 4:
                y30 y30Var = (y30) ((ni2) obj).c;
                String str = mhc.a;
                ow4 ow4Var = ((t74) y30Var).a.C;
                s74 s74Var = new s74(i10);
                ow4Var.getClass();
                y1f.p(Looper.myLooper() == ((amb) ow4Var.c).a.getLooper());
                ow4Var.a++;
                ow4Var.m(new j30(ow4Var, s74Var, (byte) 5));
                ow4Var.t(Integer.valueOf(i10));
                break;
            case 5:
                File file2 = (File) obj;
                Set set = d70.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (r11.a) {
                    zd4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                boolean z3 = false;
                while (i12 < 4) {
                    if (dgc.h(i12).o()) {
                        i61 i61Var = dgc.h(i12).getMessagesController().i4;
                        arrayList.add(i61Var);
                        if (i61Var.e().size() > 0) {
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
                    int i14 = wja.q().getInt(nm9.j(i13, "keep_media_type_"), i61.b(i13));
                    iArr[i13] = i14;
                    if (i14 != 2) {
                        z4 = false;
                    }
                    long a = i61.a(i14);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = hq5.z().h();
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
                                            arrayList2.add(new h61(listFiles[i18]));
                                        }
                                    }
                                }
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    ((i61) arrayList.get(i19)).g(arrayList2);
                                }
                                int i20 = 0;
                                while (i20 < arrayList2.size()) {
                                    h61 h61Var = (h61) arrayList2.get(i20);
                                    boolean z5 = h61Var.d;
                                    File file3 = h61Var.a;
                                    try {
                                        if (z5) {
                                            j4 = i61.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i21 = h61Var.b;
                                            if (i21 == 2) {
                                                continue;
                                            } else {
                                                if (i21 >= 0) {
                                                    j3 = i61.a(i21);
                                                } else {
                                                    int i22 = h61Var.c;
                                                    if (i22 >= 0) {
                                                        j3 = i61.a(iArr[i22]);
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
                                                if (r11.a) {
                                                    i16++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                zd4.g(e, true);
                                            }
                                        }
                                        i20++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        zd4.g(th, true);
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
                                zd4.g(th, true);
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
                int i24 = wja.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i24 != Integer.MAX_VALUE) {
                    long j9 = i24 == i23 ? 314572800L : (i24 << 20) * 1000;
                    long j10 = 0;
                    for (int i25 = 0; i25 < h.size(); i25++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i25)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i26 = 0; i26 < h.size(); i26++) {
                            d70.a((File) h.valueAt(i26), arrayList3);
                        }
                        for (int i27 = 0; i27 < arrayList.size(); i27++) {
                            ((i61) arrayList.get(i27)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new sa((byte) 4));
                        j = 0;
                        int i28 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i28 < arrayList3.size()) {
                                if (((c70) arrayList3.get(i28)).b == 2) {
                                    i = i16;
                                } else {
                                    i = i16;
                                    if (((c70) arrayList3.get(i28)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((c70) arrayList3.get(i28)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((c70) arrayList3.get(i28)).a.delete();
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
                                zd4.g(th4, true);
                            }
                        }
                        fg7.e1().edit().putInt("lastKeepMediaCheckTime", wja.G).apply();
                        if (!r11.a) {
                            zd4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + gl.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + gl.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                fg7.e1().edit().putInt("lastKeepMediaCheckTime", wja.G).apply();
                if (!r11.a) {
                }
                break;
            case 6:
                ((g70) ((vr9) obj).b).a0(i10, true);
                break;
            case 7:
                ((k70) obj).u(i10);
                break;
            case 8:
                td0 td0Var = (td0) obj;
                if (td0Var.b) {
                    vhc vhcVar = td0Var.d;
                    if (vhcVar != null) {
                        vhcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            td0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    td0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    gl.e3(new yd((Object) td0Var, max, (byte) 8), max);
                    break;
                }
                break;
            case 9:
                hd[] hdVarArr = (hd[]) obj;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    try {
                        hdVar.setOnCancelListener(new v01(i10, z ? 1 : 0));
                        hdVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 10:
                hc1 hc1Var = (hc1) obj;
                kj5 kj5Var = hc1Var.d1;
                if (hc1Var.b1 != i10) {
                    hc1Var.setTimer(i10);
                    vhc vhcVar2 = hc1Var.r1;
                    if (vhcVar2 != null) {
                        vhcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        T2 = ue6.M0(hc1Var.q1 ? 2131743771 : 2131743776, null);
                        kj5Var.h = hc1Var.getMeasuredWidth();
                        kj5Var.q(false);
                        kj5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        kj5Var.f0 = gl.M(0.0f);
                        kj5Var.e0 = -gl.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        T2 = ue6.M0(hc1Var.q1 ? 2131743770 : 2131743775, null);
                        kj5Var.h = hc1Var.getMeasuredWidth();
                        kj5Var.q(false);
                        kj5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        kj5Var.f0 = gl.M(0.0f);
                        kj5Var.e0 = -gl.M(1.0f);
                    } else if (i10 > 0) {
                        T2 = gl.T2(ue6.G(i10, hc1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        kj5Var.q(true);
                        kj5Var.h = kj5.a(T2, kj5Var.getTextPaint());
                        kj5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        kj5Var.f0 = gl.M(2.0f);
                        kj5Var.e0 = 0.0f;
                    }
                    kj5Var.setTranslationY(((-Math.min(gl.M(34.0f), hc1Var.getEditTextHeight())) - gl.M(14.0f)) * (hc1Var instanceof cg8 ? -1.0f : 1.0f));
                    kj5Var.u(T2);
                    t69 t69Var = new t69(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, gl.M(34.0f), gl.M(34.0f));
                    t69Var.start();
                    kj5Var.m(t69Var);
                    kj5Var.w();
                    hc1Var.o1 = false;
                    gl.r(hc1Var.p1);
                    hc1Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((jc1) obj).a(Integer.valueOf(i10));
                break;
            case 12:
                ((jc1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((rj1) obj).f.c(i10);
                break;
            case 14:
                ov1 ov1Var = ((qq1) obj).g;
                if (ov1Var.pc == i10) {
                    ov1Var.hb();
                    break;
                }
                break;
            case 15:
                ((xq1) obj).a.K(this.b, 0, 0, 0, true, true);
                break;
            case 16:
                ov1 ov1Var2 = ((rq1) obj).g;
                if (ov1Var2.pc == i10) {
                    ov1Var2.hb();
                    break;
                }
                break;
            case 17:
                ov1 ov1Var3 = ((qq1) obj).g;
                if (ov1Var3.pc == i10) {
                    ov1Var3.hb();
                    break;
                }
                break;
            case 18:
                ov1 ov1Var4 = ((rq1) obj).g;
                if (ov1Var4.pc == i10) {
                    ov1Var4.hb();
                    break;
                }
                break;
            case 19:
                ov1 ov1Var5 = ((rq1) obj).g;
                if (ov1Var5.pc == i10) {
                    ov1Var5.hb();
                    break;
                }
                break;
            case 20:
                ov1 ov1Var6 = ((cu1) obj).D0;
                ov1Var6.C0.g1(i10, ov1Var6.O4);
                break;
            case 21:
                i6 = ((e) ((yu1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 22:
                ((wsc) obj).a(Integer.valueOf(i10));
                break;
            case 23:
                ((wsc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ec4 ec4Var = (ec4) obj;
                String i29 = bc4.i(i10);
                if (i29 != null) {
                    bc4.e.postRunnable(new ub4(i29, ec4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 25:
                b72 b72Var = (b72) obj;
                UndoView undoView = b72Var.Q.N;
                if (i10 == b72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 26:
                xl6 xl6Var = (xl6) obj;
                xl6Var.getClass();
                try {
                    ((jr1) xl6Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    zd4.g(th5, true);
                    return;
                }
            case 27:
                yc2 yc2Var = ((lc2) obj).a;
                int i30 = yc2Var.N5;
                if (i10 == i30) {
                    hp0 hp0Var = (hp0) yc2Var.I5.get(i30);
                    if (hp0Var != null) {
                        rf0 rf0Var = hp0Var.s;
                        if (rf0Var != null) {
                            rf0Var.setState(StateSet.NOTHING);
                        }
                        hp0Var.c(false);
                        if (!yc2Var.Q5.r1) {
                            if (hp0Var.j != null) {
                                yc2Var.o();
                            } else if (hp0Var.i != null) {
                                yc2Var.o();
                                sc2 sc2Var = yc2Var.fb;
                                if (sc2Var != null) {
                                    sc2Var.m0(yc2Var, hp0Var.i);
                                }
                            }
                        }
                    }
                    yc2Var.N5 = -1;
                    yc2Var.r2();
                    break;
                }
                break;
            case 28:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
            default:
                yx0 yx0Var = (yx0) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    yx0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i10);
                    S.presentFragment(premiumPreviewFragment);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yd(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
