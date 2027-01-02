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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    /* JADX WARN: Removed duplicated region for block: B:324:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0508  */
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
                x76 x76Var = (x76) obj;
                ArrayList v = wu2.r(i10).v(11);
                String M0 = md6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof mpc) {
                                M0 = md6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof ipc) || (v.get(i12) instanceof ppc)) {
                                    M0 = md6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                x76Var.setText(pm.J2(pm.S2(M0, -1, 0, new og(v, (byte) 0), null), true, pm.M(2.6666667f), pm.M(0.66f)));
                break;
            case 2:
                jq7.f(i10).k(4, new Object[0]);
                pm.i3(new vg((yf7) obj, (byte) 1), 250L);
                break;
            case 3:
                rd7.w1(i10).h3(0, ((jlb) obj).id, true);
                break;
            case 4:
                ((u10) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                k50 k50Var = (k50) ((xy6) obj).c;
                String str = ojf.a;
                jv4 jv4Var = ((g64) k50Var).a.C;
                f64 f64Var = new f64(i10);
                jv4Var.getClass();
                d7i.q(Looper.myLooper() == ((reb) jv4Var.c).a.getLooper());
                jv4Var.a++;
                jv4Var.m(new d20(jv4Var, f64Var, (byte) 7));
                jv4Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = p80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (i21.a) {
                    xc4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (yhf.h(i13).o()) {
                        y61 y61Var = yhf.h(i13).getMessagesController().n4;
                        arrayList.add(y61Var);
                        if (y61Var.e().size() > 0) {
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
                    int i15 = yda.q().getInt(dja.j(i14, "keep_media_type_"), y61.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = y61.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = uo5.z().h();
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
                                            arrayList2.add(new x61(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((y61) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    x61 x61Var = (x61) arrayList2.get(i21);
                                    boolean z5 = x61Var.d;
                                    File file3 = x61Var.a;
                                    try {
                                        if (z5) {
                                            j4 = y61.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = x61Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = y61.a(i22);
                                                } else {
                                                    int i23 = x61Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = y61.a(iArr[i23]);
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
                                                if (i21.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        xc4.g(th, true);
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
                                xc4.g(th, true);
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
                int i25 = yda.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            p80.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((y61) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((o80) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((o80) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((o80) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((o80) arrayList3.get(i29)).a.delete();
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
                                xc4.g(th4, true);
                            }
                        }
                        rd7.g1().edit().putInt("lastKeepMediaCheckTime", yda.F).apply();
                        if (!i21.a) {
                            xc4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + pm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + pm.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                rd7.g1().edit().putInt("lastKeepMediaCheckTime", yda.F).apply();
                if (!i21.a) {
                }
                break;
            case 7:
                ((s80) ((t25) obj).a).g0(i10, true);
                break;
            case 8:
                ((w80) obj).y(i10);
                break;
            case 9:
                bf0 bf0Var = (bf0) obj;
                if (bf0Var.b) {
                    xjf xjfVar = bf0Var.d;
                    if (xjfVar != null) {
                        xjfVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            bf0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    bf0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    pm.i3(new ze((Object) bf0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                bf[] bfVarArr = (bf[]) obj;
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    try {
                        bfVar2.setOnCancelListener(new m11(i10, z ? 1 : 0));
                        bfVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                oc1 oc1Var = (oc1) obj;
                yh5 yh5Var = oc1Var.g1;
                if (oc1Var.e1 != i10) {
                    oc1Var.setTimer(i10);
                    xjf xjfVar2 = oc1Var.u1;
                    if (xjfVar2 != null) {
                        xjfVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        X2 = md6.M0(oc1Var.t1 ? 2131743477 : 2131743482, null);
                        yh5Var.h = oc1Var.getMeasuredWidth();
                        yh5Var.r(false);
                        yh5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        yh5Var.i0 = pm.M(0.0f);
                        yh5Var.h0 = -pm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        X2 = md6.M0(oc1Var.t1 ? 2131743476 : 2131743481, null);
                        yh5Var.h = oc1Var.getMeasuredWidth();
                        yh5Var.r(false);
                        yh5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        yh5Var.i0 = pm.M(0.0f);
                        yh5Var.h0 = -pm.M(1.0f);
                    } else if (i10 > 0) {
                        X2 = pm.X2(md6.G(i10, oc1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        yh5Var.r(true);
                        yh5Var.h = yh5.a(X2, yh5Var.getTextPaint());
                        yh5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        yh5Var.i0 = pm.M(2.0f);
                        yh5Var.h0 = 0.0f;
                    }
                    yh5Var.setTranslationY(((-Math.min(pm.M(34.0f), oc1Var.getEditTextHeight())) - pm.M(14.0f)) * (oc1Var instanceof ce8 ? -1.0f : 1.0f));
                    yh5Var.v(X2);
                    n39 n39Var = new n39(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, pm.M(34.0f), pm.M(34.0f));
                    n39Var.start();
                    yh5Var.n(n39Var);
                    yh5Var.y();
                    oc1Var.r1 = false;
                    pm.r(oc1Var.s1);
                    oc1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((qc1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((qc1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((vj1) obj).f.c(i10);
                break;
            case 15:
                ku1 ku1Var = ((mq1) obj).g;
                if (ku1Var.Gc == i10) {
                    ku1Var.sb();
                    break;
                }
                break;
            case 16:
                ku1 ku1Var2 = ((nq1) obj).g;
                if (ku1Var2.Gc == i10) {
                    ku1Var2.sb();
                    break;
                }
                break;
            case 17:
                ((sq1) obj).a.m(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                ku1 ku1Var3 = ((mq1) obj).g;
                if (ku1Var3.Gc == i10) {
                    ku1Var3.sb();
                    break;
                }
                break;
            case 19:
                ku1 ku1Var4 = ((nq1) obj).g;
                if (ku1Var4.Gc == i10) {
                    ku1Var4.sb();
                    break;
                }
                break;
            case 20:
                ku1 ku1Var5 = ((nq1) obj).g;
                if (ku1Var5.Gc == i10) {
                    ku1Var5.sb();
                    break;
                }
                break;
            case 21:
                ku1 ku1Var6 = ((it1) obj).s0;
                ku1Var6.G0.g1(i10, ku1Var6.T4);
                break;
            case 22:
                i6 = ((e) ((wt1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((mwf) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((mwf) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                db4 db4Var = (db4) obj;
                String i30 = ab4.i(i10);
                if (i30 != null) {
                    ab4.e.postRunnable(new va4(i30, db4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                w52 w52Var = (w52) obj;
                UndoView undoView = w52Var.T.Q;
                if (i10 == w52Var.S && undoView.isShown()) {
                    undoView.d(true, 1);
                    break;
                }
                break;
            case 27:
                pa2 pa2Var = (pa2) obj;
                pa2Var.getClass();
                try {
                    pa2Var.a.scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    xc4.g(th5, true);
                    return;
                }
            case 28:
                nb2 nb2Var = ((xa2) obj).a;
                int i31 = nb2Var.T5;
                if (i10 == i31) {
                    hq0 hq0Var = (hq0) nb2Var.O5.get(i31);
                    if (hq0Var != null) {
                        km9 km9Var = hq0Var.s;
                        if (km9Var != null) {
                            km9Var.setState(StateSet.NOTHING);
                        }
                        hq0Var.c(false);
                        if (!nb2Var.W5.r1) {
                            if (hq0Var.j != null) {
                                nb2Var.m();
                            } else if (hq0Var.i != null) {
                                nb2Var.m();
                                gb2 gb2Var = nb2Var.Eb;
                                if (gb2Var != null) {
                                    gb2Var.K0(nb2Var, hq0Var.i);
                                }
                            }
                        }
                    }
                    nb2Var.T5 = -1;
                    nb2Var.B2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$18(i10, (mpb) obj);
                break;
        }
    }

    public /* synthetic */ ze(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
