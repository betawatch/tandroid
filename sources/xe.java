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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xe(int i, Object obj, byte b) {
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
                ye yeVar = (ye) obj;
                if (yeVar.b && yeVar.e == i10) {
                    ze zeVar = yeVar.j;
                    int i11 = ze.n1;
                    zeVar.c();
                    break;
                }
                break;
            case 1:
                od6 od6Var = (od6) obj;
                ArrayList v = jx2.r(i10).v(11);
                String M0 = fj6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof hnc) {
                                M0 = fj6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof dnc) || (v.get(i12) instanceof knc)) {
                                    M0 = fj6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                od6Var.setText(nm.J2(nm.S2(M0, -1, 0, new kg(v, (byte) 0), null), true, nm.M(2.6666667f), nm.M(0.66f)));
                break;
            case 2:
                ex7.f(i10).k(4, new Object[0]);
                nm.i3(new rg((tm7) obj, (byte) 1), 250L);
                break;
            case 3:
                mk7.w1(i10).h3(0, ((bxb) obj).id, true);
                break;
            case 4:
                ((a20) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                q50 q50Var = (q50) ((c57) obj).c;
                String str = lbf.a;
                tz4 tz4Var = ((z94) q50Var).a.C;
                y94 y94Var = new y94(i10);
                tz4Var.getClass();
                wyh.q(Looper.myLooper() == ((krb) tz4Var.c).a.getLooper());
                tz4Var.a++;
                tz4Var.m(new j20(tz4Var, y94Var, (byte) 7));
                tz4Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = v80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (z21.a) {
                    ug4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (t9f.h(i13).o()) {
                        q71 q71Var = t9f.h(i13).getMessagesController().n4;
                        arrayList.add(q71Var);
                        if (q71Var.e().size() > 0) {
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
                    int i15 = apa.q().getInt(mob.j(i14, "keep_media_type_"), q71.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = q71.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = zt5.z().h();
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
                                            arrayList2.add(new p71(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((q71) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    p71 p71Var = (p71) arrayList2.get(i21);
                                    boolean z5 = p71Var.d;
                                    File file3 = p71Var.a;
                                    try {
                                        if (z5) {
                                            j4 = q71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = p71Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = q71.a(i22);
                                                } else {
                                                    int i23 = p71Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = q71.a(iArr[i23]);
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
                                                if (z21.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        ug4.g(th, true);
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
                                ug4.g(th, true);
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
                int i25 = apa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            v80.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((q71) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new ua((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((u80) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((u80) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((u80) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((u80) arrayList3.get(i29)).a.delete();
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
                                ug4.g(th4, true);
                            }
                        }
                        mk7.g1().edit().putInt("lastKeepMediaCheckTime", apa.F).apply();
                        if (!z21.a) {
                            ug4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + nm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + nm.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                mk7.g1().edit().putInt("lastKeepMediaCheckTime", apa.F).apply();
                if (!z21.a) {
                }
                break;
            case 7:
                ((y80) ((j75) obj).b).i0(i10, true);
                break;
            case 8:
                ((c90) obj).F(i10);
                break;
            case 9:
                if0 if0Var = (if0) obj;
                if (if0Var.b) {
                    ubf ubfVar = if0Var.d;
                    if (ubfVar != null) {
                        ubfVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            if0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    if0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    nm.i3(new xe((Object) if0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                ze[] zeVarArr = (ze[]) obj;
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    try {
                        zeVar2.setOnCancelListener(new c21(i10, z ? 1 : 0));
                        zeVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                jd1 jd1Var = (jd1) obj;
                an5 an5Var = jd1Var.g1;
                if (jd1Var.e1 != i10) {
                    jd1Var.setTimer(i10);
                    ubf ubfVar2 = jd1Var.u1;
                    if (ubfVar2 != null) {
                        ubfVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        X2 = fj6.M0(jd1Var.t1 ? 2131743541 : 2131743546, null);
                        an5Var.h = jd1Var.getMeasuredWidth();
                        an5Var.r(false);
                        an5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        an5Var.i0 = nm.M(0.0f);
                        an5Var.h0 = -nm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        X2 = fj6.M0(jd1Var.t1 ? 2131743540 : 2131743545, null);
                        an5Var.h = jd1Var.getMeasuredWidth();
                        an5Var.r(false);
                        an5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        an5Var.i0 = nm.M(0.0f);
                        an5Var.h0 = -nm.M(1.0f);
                    } else if (i10 > 0) {
                        X2 = nm.X2(fj6.G(i10, jd1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        an5Var.r(true);
                        an5Var.h = an5.a(X2, an5Var.getTextPaint());
                        an5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        an5Var.i0 = nm.M(2.0f);
                        an5Var.h0 = 0.0f;
                    }
                    an5Var.setTranslationY(((-Math.min(nm.M(34.0f), jd1Var.getEditTextHeight())) - nm.M(14.0f)) * (jd1Var instanceof rl8 ? -1.0f : 1.0f));
                    an5Var.v(X2);
                    ic9 ic9Var = new ic9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, nm.M(34.0f), nm.M(34.0f));
                    ic9Var.start();
                    an5Var.n(ic9Var);
                    an5Var.y();
                    jd1Var.r1 = false;
                    nm.r(jd1Var.s1);
                    jd1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((ld1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((ld1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((uk1) obj).f.c(i10);
                break;
            case 15:
                yv1 yv1Var = ((mr1) obj).g;
                if (yv1Var.Gc == i10) {
                    yv1Var.sb();
                    break;
                }
                break;
            case 16:
                yv1 yv1Var2 = ((nr1) obj).g;
                if (yv1Var2.Gc == i10) {
                    yv1Var2.sb();
                    break;
                }
                break;
            case 17:
                ((tr1) obj).a.l(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                yv1 yv1Var3 = ((mr1) obj).g;
                if (yv1Var3.Gc == i10) {
                    yv1Var3.sb();
                    break;
                }
                break;
            case 19:
                yv1 yv1Var4 = ((nr1) obj).g;
                if (yv1Var4.Gc == i10) {
                    yv1Var4.sb();
                    break;
                }
                break;
            case 20:
                yv1 yv1Var5 = ((nr1) obj).g;
                if (yv1Var5.Gc == i10) {
                    yv1Var5.sb();
                    break;
                }
                break;
            case 21:
                yv1 yv1Var6 = ((qu1) obj).s0;
                yv1Var6.G0.g1(i10, yv1Var6.T4);
                break;
            case 22:
                i6 = ((e) ((kv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((lof) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((lof) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                ye4 ye4Var = (ye4) obj;
                String i30 = ve4.i(i10);
                if (i30 != null) {
                    ve4.e.postRunnable(new pe4(i30, ye4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                o72 o72Var = (o72) obj;
                UndoView undoView = o72Var.T.Q;
                if (i10 == o72Var.S && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                kq6 kq6Var = (kq6) obj;
                kq6Var.getClass();
                try {
                    ((es1) kq6Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    ug4.g(th5, true);
                    return;
                }
            case 28:
                pd2 pd2Var = ((zc2) obj).a;
                int i31 = pd2Var.T5;
                if (i10 == i31) {
                    sq0 sq0Var = (sq0) pd2Var.O5.get(i31);
                    if (sq0Var != null) {
                        qw9 qw9Var = sq0Var.s;
                        if (qw9Var != null) {
                            qw9Var.setState(StateSet.NOTHING);
                        }
                        sq0Var.c(false);
                        if (!pd2Var.W5.r1) {
                            if (sq0Var.j != null) {
                                pd2Var.m();
                            } else if (sq0Var.i != null) {
                                pd2Var.m();
                                id2 id2Var = pd2Var.Eb;
                                if (id2Var != null) {
                                    id2Var.j0(pd2Var, sq0Var.i);
                                }
                            }
                        }
                    }
                    pd2Var.T5 = -1;
                    pd2Var.B2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$18(i10, (wzb) obj);
                break;
        }
    }

    public /* synthetic */ xe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
