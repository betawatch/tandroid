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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ze(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:324:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x050a  */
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
        CharSequence X2;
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
                af afVar = (af) obj;
                if (afVar.b && afVar.e == i10) {
                    bf bfVar = afVar.j;
                    int i11 = bf.n1;
                    bfVar.c();
                    break;
                }
                break;
            case 1:
                aa6 aa6Var = (aa6) obj;
                ArrayList v = uv2.r(i10).v(11);
                String M0 = rf6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof dqc) {
                                M0 = rf6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof zpc) || (v.get(i12) instanceof gqc)) {
                                    M0 = rf6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                aa6Var.setText(pm.J2(pm.S2(M0, -1, 0, new lg(v, (byte) 0), null), true, pm.M(2.6666667f), pm.M(0.66f)));
                break;
            case 2:
                ws7.f(i10).k(4, new Object[0]);
                pm.i3(new sg((ni7) obj, (byte) 1), 250L);
                break;
            case 3:
                gg7.w1(i10).h3(0, ((iqb) obj).id, true);
                break;
            case 4:
                ((v10) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                l50 l50Var = (l50) ((e17) obj).c;
                String str = pjf.a;
                dx4 dx4Var = ((y74) l50Var).a.C;
                x74 x74Var = new x74(i10);
                dx4Var.getClass();
                a7i.q(Looper.myLooper() == ((zjb) dx4Var.c).a.getLooper());
                dx4Var.a++;
                dx4Var.m(new e20(dx4Var, x74Var, (byte) 7));
                dx4Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = q80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (n21.a) {
                    qe4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (zhf.h(i13).o()) {
                        e71 e71Var = zhf.h(i13).getMessagesController().n4;
                        arrayList.add(e71Var);
                        if (e71Var.e().size() > 0) {
                            z3 = true;
                        }
                    }
                    i13++;
                    z3 = z3;
                }
                int[] iArr = new int[4];
                boolean z4 = true;
                long j6 = Long.MAX_VALUE;
                for (int i14 = 0; i14 < 4; i14++) {
                    int i15 = oia.q().getInt(loa.k(i14, "keep_media_type_"), e71.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = e71.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = sq5.z().h();
                long j7 = 0;
                int i16 = 0;
                int i17 = 0;
                while (i16 < h.size()) {
                    if (z4 && (h.keyAt(i16) == i9 || h.keyAt(i16) == i7)) {
                        i4 = i7;
                        j2 = currentTimeMillis;
                        i5 = i9;
                    } else {
                        int i18 = h.keyAt(i16) == i8 ? i9 : 0;
                        try {
                            File[] listFiles = ((File) h.valueAt(i16)).listFiles();
                            i4 = i7;
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                if (listFiles != null) {
                                    for (int i19 = 0; i19 < listFiles.length; i19++) {
                                        if (!listFiles[i19].isDirectory() && !set.contains(listFiles[i19].getAbsolutePath())) {
                                            arrayList2.add(new d71(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((e71) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    d71 d71Var = (d71) arrayList2.get(i21);
                                    boolean z5 = d71Var.d;
                                    File file3 = d71Var.a;
                                    try {
                                        if (z5) {
                                            j4 = e71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = d71Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = e71.a(i22);
                                                } else {
                                                    int i23 = d71Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = e71.a(iArr[i23]);
                                                    } else if (i18 == 0) {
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
                                            i21++;
                                            currentTimeMillis = j2;
                                        }
                                        long lastUsageFileTime = Utilities.getLastUsageFileTime(file3.getAbsolutePath());
                                        if (lastUsageFileTime > 316000000 && lastUsageFileTime < j5 && !set.contains(file3.getPath())) {
                                            try {
                                                if (n21.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        qe4.g(th, true);
                                        i16++;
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
                                qe4.g(th, true);
                                i16++;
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
                    i16++;
                    i9 = i5;
                    i7 = i4;
                    currentTimeMillis = j2;
                    i8 = 4;
                }
                long j8 = currentTimeMillis;
                int i24 = i9;
                int i25 = oia.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            q80.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((e71) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((p80) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((p80) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((p80) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((p80) arrayList3.get(i29)).a.delete();
                                        } catch (Exception unused) {
                                        }
                                        if (j10 >= j9) {
                                        }
                                    }
                                }
                                i29++;
                                i17 = i;
                            } else {
                                i = i17;
                            }
                        }
                        file = new File(file2, "acache");
                        if (file.exists()) {
                            try {
                                Utilities.clearDir(file.getAbsolutePath(), 0, i10 - 86400, false);
                            } catch (Throwable th4) {
                                qe4.g(th4, true);
                            }
                        }
                        gg7.g1().edit().putInt("lastKeepMediaCheckTime", oia.F).apply();
                        if (!n21.a) {
                            qe4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + pm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + pm.j0(j, false, false) + " unknownTimeFiles " + i2);
                            break;
                        }
                    }
                }
                i = i17;
                j = 0;
                i2 = 0;
                i3 = 0;
                file = new File(file2, "acache");
                if (file.exists()) {
                }
                gg7.g1().edit().putInt("lastKeepMediaCheckTime", oia.F).apply();
                if (!n21.a) {
                }
                break;
            case 7:
                ((t80) ((jt2) obj).b).f0(i10, true);
                break;
            case 8:
                ((x80) obj).L(i10);
                break;
            case 9:
                cf0 cf0Var = (cf0) obj;
                if (cf0Var.b) {
                    yjf yjfVar = cf0Var.d;
                    if (yjfVar != null) {
                        yjfVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            cf0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    cf0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    pm.i3(new ze((Object) cf0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                bf[] bfVarArr = (bf[]) obj;
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    try {
                        bfVar2.setOnCancelListener(new r11(i10, z ? 1 : 0));
                        bfVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                uc1 uc1Var = (uc1) obj;
                wj5 wj5Var = uc1Var.g1;
                if (uc1Var.e1 != i10) {
                    uc1Var.setTimer(i10);
                    yjf yjfVar2 = uc1Var.u1;
                    if (yjfVar2 != null) {
                        yjfVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        X2 = rf6.M0(uc1Var.t1 ? 2131743539 : 2131743544, null);
                        wj5Var.h = uc1Var.getMeasuredWidth();
                        wj5Var.r(false);
                        wj5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        wj5Var.i0 = pm.M(0.0f);
                        wj5Var.h0 = -pm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        X2 = rf6.M0(uc1Var.t1 ? 2131743538 : 2131743543, null);
                        wj5Var.h = uc1Var.getMeasuredWidth();
                        wj5Var.r(false);
                        wj5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        wj5Var.i0 = pm.M(0.0f);
                        wj5Var.h0 = -pm.M(1.0f);
                    } else if (i10 > 0) {
                        X2 = pm.X2(rf6.G(i10, uc1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        wj5Var.r(true);
                        wj5Var.h = wj5.a(X2, wj5Var.getTextPaint());
                        wj5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        wj5Var.i0 = pm.M(2.0f);
                        wj5Var.h0 = 0.0f;
                    }
                    wj5Var.setTranslationY(((-Math.min(pm.M(34.0f), uc1Var.getEditTextHeight())) - pm.M(14.0f)) * (uc1Var instanceof wg8 ? -1.0f : 1.0f));
                    wj5Var.v(X2);
                    a79 a79Var = new a79(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, pm.M(34.0f), pm.M(34.0f));
                    a79Var.start();
                    wj5Var.n(a79Var);
                    wj5Var.y();
                    uc1Var.r1 = false;
                    pm.r(uc1Var.s1);
                    uc1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((wc1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((wc1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((ck1) obj).f.c(i10);
                break;
            case 15:
                wu1 wu1Var = ((tq1) obj).g;
                if (wu1Var.Gc == i10) {
                    wu1Var.sb();
                    break;
                }
                break;
            case 16:
                wu1 wu1Var2 = ((uq1) obj).g;
                if (wu1Var2.Gc == i10) {
                    wu1Var2.sb();
                    break;
                }
                break;
            case 17:
                ((zq1) obj).a.k(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                wu1 wu1Var3 = ((tq1) obj).g;
                if (wu1Var3.Gc == i10) {
                    wu1Var3.sb();
                    break;
                }
                break;
            case 19:
                wu1 wu1Var4 = ((uq1) obj).g;
                if (wu1Var4.Gc == i10) {
                    wu1Var4.sb();
                    break;
                }
                break;
            case 20:
                wu1 wu1Var5 = ((uq1) obj).g;
                if (wu1Var5.Gc == i10) {
                    wu1Var5.sb();
                    break;
                }
                break;
            case 21:
                wu1 wu1Var6 = ((st1) obj).s0;
                wu1Var6.G0.g1(i10, wu1Var6.T4);
                break;
            case 22:
                i6 = ((e) ((iu1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((owf) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((owf) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                vc4 vc4Var = (vc4) obj;
                String i30 = sc4.i(i10);
                if (i30 != null) {
                    sc4.e.postRunnable(new oc4(i30, vc4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                j62 j62Var = (j62) obj;
                UndoView undoView = j62Var.T.Q;
                if (i10 == j62Var.S && undoView.isShown()) {
                    undoView.d(true, 1);
                    break;
                }
                break;
            case 27:
                jt2 jt2Var = (jt2) obj;
                jt2Var.getClass();
                try {
                    ((jr1) jt2Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    qe4.g(th5, true);
                    return;
                }
            case 28:
                hc2 hc2Var = ((rb2) obj).a;
                int i31 = hc2Var.T5;
                if (i10 == i31) {
                    kq0 kq0Var = (kq0) hc2Var.O5.get(i31);
                    if (kq0Var != null) {
                        rq9 rq9Var = kq0Var.s;
                        if (rq9Var != null) {
                            rq9Var.setState(StateSet.NOTHING);
                        }
                        kq0Var.c(false);
                        if (!hc2Var.W5.r1) {
                            if (kq0Var.j != null) {
                                hc2Var.n();
                            } else if (kq0Var.i != null) {
                                hc2Var.n();
                                ac2 ac2Var = hc2Var.Eb;
                                if (ac2Var != null) {
                                    ac2Var.k0(hc2Var, kq0Var.i);
                                }
                            }
                        }
                    }
                    hc2Var.T5 = -1;
                    hc2Var.B2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$18(i10, (gub) obj);
                break;
        }
    }

    public /* synthetic */ ze(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
