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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                kd6 kd6Var = (kd6) obj;
                ArrayList v = hx2.r(i10).v(11);
                String M0 = ki6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof pkc) {
                                M0 = ki6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof lkc) || (v.get(i12) instanceof skc)) {
                                    M0 = ki6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                kd6Var.setText(nm.J2(nm.S2(M0, -1, 0, new kg(v, (byte) 0), null), true, nm.M(2.6666667f), nm.M(0.66f)));
                break;
            case 2:
                yv7.f(i10).k(4, new Object[0]);
                nm.i3(new rg((ol7) obj, (byte) 1), 250L);
                break;
            case 3:
                gj7.w1(i10).j3(0, ((tub) obj).id, true);
                break;
            case 4:
                ((a20) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                q50 q50Var = (q50) ((v37) obj).c;
                String str = t7f.a;
                sz4 sz4Var = ((y94) q50Var).a.C;
                x94 x94Var = new x94(i10);
                sz4Var.getClass();
                evh.q(Looper.myLooper() == ((cpb) sz4Var.c).a.getLooper());
                sz4Var.a++;
                sz4Var.m(new j20(sz4Var, x94Var, (byte) 7));
                sz4Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = v80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (y21.a) {
                    tg4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (b6f.h(i13).o()) {
                        p71 p71Var = b6f.h(i13).getMessagesController().n4;
                        arrayList.add(p71Var);
                        if (p71Var.e().size() > 0) {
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
                    int i15 = fna.q().getInt(emb.j(i14, "keep_media_type_"), p71.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = p71.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = xt5.z().h();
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
                                            arrayList2.add(new o71(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((p71) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    o71 o71Var = (o71) arrayList2.get(i21);
                                    boolean z5 = o71Var.d;
                                    File file3 = o71Var.a;
                                    try {
                                        if (z5) {
                                            j4 = p71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = o71Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = p71.a(i22);
                                                } else {
                                                    int i23 = o71Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = p71.a(iArr[i23]);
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
                                                if (y21.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                tg4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        tg4.g(th, true);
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
                                tg4.g(th, true);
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
                int i25 = fna.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                            ((p71) arrayList.get(i28)).g(arrayList3);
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
                                tg4.g(th4, true);
                            }
                        }
                        gj7.g1().edit().putInt("lastKeepMediaCheckTime", fna.F).apply();
                        if (!y21.a) {
                            tg4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + nm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + nm.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                gj7.g1().edit().putInt("lastKeepMediaCheckTime", fna.F).apply();
                if (!y21.a) {
                }
                break;
            case 7:
                ((y80) ((i75) obj).b).i0(i10, true);
                break;
            case 8:
                ((c90) obj).F(i10);
                break;
            case 9:
                if0 if0Var = (if0) obj;
                if (if0Var.b) {
                    d8f d8fVar = if0Var.d;
                    if (d8fVar != null) {
                        d8fVar.a(Boolean.valueOf(i10 < 300));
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
                        zeVar2.setOnCancelListener(new b21(i10, z ? 1 : 0));
                        zeVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                id1 id1Var = (id1) obj;
                ym5 ym5Var = id1Var.g1;
                if (id1Var.e1 != i10) {
                    id1Var.setTimer(i10);
                    d8f d8fVar2 = id1Var.u1;
                    if (d8fVar2 != null) {
                        d8fVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        X2 = ki6.M0(id1Var.t1 ? 2131743575 : 2131743580, null);
                        ym5Var.h = id1Var.getMeasuredWidth();
                        ym5Var.r(false);
                        ym5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ym5Var.i0 = nm.M(0.0f);
                        ym5Var.h0 = -nm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        X2 = ki6.M0(id1Var.t1 ? 2131743574 : 2131743579, null);
                        ym5Var.h = id1Var.getMeasuredWidth();
                        ym5Var.r(false);
                        ym5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ym5Var.i0 = nm.M(0.0f);
                        ym5Var.h0 = -nm.M(1.0f);
                    } else if (i10 > 0) {
                        X2 = nm.X2(ki6.G(i10, id1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        ym5Var.r(true);
                        ym5Var.h = ym5.a(X2, ym5Var.getTextPaint());
                        ym5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        ym5Var.i0 = nm.M(2.0f);
                        ym5Var.h0 = 0.0f;
                    }
                    ym5Var.setTranslationY(((-Math.min(nm.M(34.0f), id1Var.getEditTextHeight())) - nm.M(14.0f)) * (id1Var instanceof zj8 ? -1.0f : 1.0f));
                    ym5Var.v(X2);
                    pa9 pa9Var = new pa9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, nm.M(34.0f), nm.M(34.0f));
                    pa9Var.start();
                    ym5Var.n(pa9Var);
                    ym5Var.y();
                    id1Var.r1 = false;
                    nm.r(id1Var.s1);
                    id1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((kd1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((kd1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((tk1) obj).f.c(i10);
                break;
            case 15:
                yv1 yv1Var = ((kr1) obj).g;
                if (yv1Var.Gc == i10) {
                    yv1Var.sb();
                    break;
                }
                break;
            case 16:
                yv1 yv1Var2 = ((lr1) obj).g;
                if (yv1Var2.Gc == i10) {
                    yv1Var2.sb();
                    break;
                }
                break;
            case 17:
                ((rr1) obj).a.l(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                yv1 yv1Var3 = ((kr1) obj).g;
                if (yv1Var3.Gc == i10) {
                    yv1Var3.sb();
                    break;
                }
                break;
            case 19:
                yv1 yv1Var4 = ((lr1) obj).g;
                if (yv1Var4.Gc == i10) {
                    yv1Var4.sb();
                    break;
                }
                break;
            case 20:
                yv1 yv1Var5 = ((lr1) obj).g;
                if (yv1Var5.Gc == i10) {
                    yv1Var5.sb();
                    break;
                }
                break;
            case 21:
                yv1 yv1Var6 = ((pu1) obj).s0;
                yv1Var6.G0.g1(i10, yv1Var6.T4);
                break;
            case 22:
                i6 = ((e) ((kv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((rkf) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((rkf) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                xe4 xe4Var = (xe4) obj;
                String i30 = ue4.i(i10);
                if (i30 != null) {
                    ue4.e.postRunnable(new oe4(i30, xe4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                n72 n72Var = (n72) obj;
                UndoView undoView = n72Var.T.Q;
                if (i10 == n72Var.S && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                pp6 pp6Var = (pp6) obj;
                pp6Var.getClass();
                try {
                    ((cs1) pp6Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    tg4.g(th5, true);
                    return;
                }
            case 28:
                od2 od2Var = ((yc2) obj).a;
                int i31 = od2Var.T5;
                if (i10 == i31) {
                    sq0 sq0Var = (sq0) od2Var.O5.get(i31);
                    if (sq0Var != null) {
                        wu9 wu9Var = sq0Var.s;
                        if (wu9Var != null) {
                            wu9Var.setState(StateSet.NOTHING);
                        }
                        sq0Var.c(false);
                        if (!od2Var.W5.r1) {
                            if (sq0Var.j != null) {
                                od2Var.m();
                            } else if (sq0Var.i != null) {
                                od2Var.m();
                                hd2 hd2Var = od2Var.rb;
                                if (hd2Var != null) {
                                    hd2Var.k0(od2Var, sq0Var.i);
                                }
                            }
                        }
                    }
                    od2Var.T5 = -1;
                    od2Var.z2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$18(i10, (oxb) obj);
                break;
        }
    }

    public /* synthetic */ xe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
