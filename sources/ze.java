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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        CharSequence S2;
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
                n86 n86Var = (n86) obj;
                ArrayList v = rw2.r(i10).v(11);
                String M0 = nd6.M0(2131751174, null);
                if (v != null && !v.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < v.size()) {
                            if (v.get(i11) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = nd6.M0(2131751174, null);
                            } else {
                                if ((v.get(i11) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i11) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = nd6.M0(2131751175, null);
                                }
                                i11++;
                            }
                        }
                    }
                }
                n86Var.setText(hm.E2(hm.N2(M0, -1, 0, new tf(v, (byte) 0), null), true, hm.L(2.6666667f), hm.L(0.66f)));
                break;
            case 1:
                op7.f(i10).k(4, new Object[0]);
                hm.d3(new vf((fh7) obj, (byte) 1), 250L);
                break;
            case 2:
                ye7.t1(i10).f3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 3:
                ((e10) obj).b.onAudioFocusChange(i10);
                break;
            case 4:
                o40 o40Var = (o40) ((nz6) obj).c;
                String str = ifc.a;
                sv4 sv4Var = ((q74) o40Var).a.C;
                p74 p74Var = new p74(i10);
                sv4Var.getClass();
                kze.p(Looper.myLooper() == ((xjb) sv4Var.c).a.getLooper());
                sv4Var.a++;
                sv4Var.m(new x30(sv4Var, p74Var, (byte) 6));
                sv4Var.t(Integer.valueOf(i10));
                break;
            case 5:
                File file2 = (File) obj;
                Set set = t70.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (f21.a) {
                    fd4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                boolean z3 = false;
                while (i12 < 4) {
                    if (aec.h(i12).o()) {
                        w61 w61Var = aec.h(i12).getMessagesController().i4;
                        arrayList.add(w61Var);
                        if (w61Var.e().size() > 0) {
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
                    int i14 = rha.q().getInt(mk9.k(i13, "keep_media_type_"), w61.b(i13));
                    iArr[i13] = i14;
                    if (i14 != 2) {
                        z4 = false;
                    }
                    long a = w61.a(i14);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = dp5.z().h();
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
                                            arrayList2.add(new v61(listFiles[i18]));
                                        }
                                    }
                                }
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    ((w61) arrayList.get(i19)).g(arrayList2);
                                }
                                int i20 = 0;
                                while (i20 < arrayList2.size()) {
                                    v61 v61Var = (v61) arrayList2.get(i20);
                                    boolean z5 = v61Var.d;
                                    File file3 = v61Var.a;
                                    try {
                                        if (z5) {
                                            j4 = w61.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i21 = v61Var.b;
                                            if (i21 == 2) {
                                                continue;
                                            } else {
                                                if (i21 >= 0) {
                                                    j3 = w61.a(i21);
                                                } else {
                                                    int i22 = v61Var.c;
                                                    if (i22 >= 0) {
                                                        j3 = w61.a(iArr[i22]);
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
                                                if (f21.a) {
                                                    i16++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                            }
                                        }
                                        i20++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        fd4.g(th, true);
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
                                fd4.g(th, true);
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
                int i24 = rha.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i24 != Integer.MAX_VALUE) {
                    long j9 = i24 == i23 ? 314572800L : (i24 << 20) * 1000;
                    long j10 = 0;
                    for (int i25 = 0; i25 < h.size(); i25++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i25)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i26 = 0; i26 < h.size(); i26++) {
                            t70.a((File) h.valueAt(i26), arrayList3);
                        }
                        for (int i27 = 0; i27 < arrayList.size(); i27++) {
                            ((w61) arrayList.get(i27)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new ta((byte) 4));
                        j = 0;
                        int i28 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i28 < arrayList3.size()) {
                                if (((s70) arrayList3.get(i28)).b == 2) {
                                    i = i16;
                                } else {
                                    i = i16;
                                    if (((s70) arrayList3.get(i28)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((s70) arrayList3.get(i28)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((s70) arrayList3.get(i28)).a.delete();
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
                                fd4.g(th4, true);
                            }
                        }
                        ye7.f1().edit().putInt("lastKeepMediaCheckTime", rha.G).apply();
                        if (!f21.a) {
                            fd4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + hm.i0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + hm.i0(j, false, false) + " unknownTimeFiles " + i2);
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
                ye7.f1().edit().putInt("lastKeepMediaCheckTime", rha.G).apply();
                if (!f21.a) {
                }
                break;
            case 6:
                ((w70) ((tp9) obj).b).a0(i10, true);
                break;
            case 7:
                ((a80) obj).u(i10);
                break;
            case 8:
                je0 je0Var = (je0) obj;
                if (je0Var.b) {
                    rfc rfcVar = je0Var.d;
                    if (rfcVar != null) {
                        rfcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            je0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    je0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    hm.d3(new ze((Object) je0Var, max, (byte) 8), max);
                    break;
                }
                break;
            case 9:
                ie[] ieVarArr = (ie[]) obj;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    try {
                        ieVar.setOnCancelListener(new j11(i10, z ? 1 : 0));
                        ieVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 10:
                vc1 vc1Var = (vc1) obj;
                ei5 ei5Var = vc1Var.d1;
                if (vc1Var.b1 != i10) {
                    vc1Var.setTimer(i10);
                    rfc rfcVar2 = vc1Var.r1;
                    if (rfcVar2 != null) {
                        rfcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        S2 = nd6.M0(vc1Var.q1 ? 2131743749 : 2131743754, null);
                        ei5Var.h = vc1Var.getMeasuredWidth();
                        ei5Var.q(false);
                        ei5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        ei5Var.f0 = hm.L(0.0f);
                        ei5Var.e0 = -hm.L(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        S2 = nd6.M0(vc1Var.q1 ? 2131743748 : 2131743753, null);
                        ei5Var.h = vc1Var.getMeasuredWidth();
                        ei5Var.q(false);
                        ei5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        ei5Var.f0 = hm.L(0.0f);
                        ei5Var.e0 = -hm.L(1.0f);
                    } else if (i10 > 0) {
                        S2 = hm.S2(nd6.G(i10, vc1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        ei5Var.q(true);
                        ei5Var.h = ei5.a(S2, ei5Var.getTextPaint());
                        ei5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        ei5Var.f0 = hm.L(2.0f);
                        ei5Var.e0 = 0.0f;
                    }
                    ei5Var.setTranslationY(((-Math.min(hm.L(34.0f), vc1Var.getEditTextHeight())) - hm.L(14.0f)) * (vc1Var instanceof zd8 ? -1.0f : 1.0f));
                    ei5Var.u(S2);
                    q49 q49Var = new q49(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, hm.L(34.0f), hm.L(34.0f));
                    q49Var.start();
                    ei5Var.m(q49Var);
                    ei5Var.w();
                    vc1Var.o1 = false;
                    hm.r(vc1Var.p1);
                    vc1Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((xc1) obj).a(Integer.valueOf(i10));
                break;
            case 12:
                ((xc1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((ek1) obj).f.c(i10);
                break;
            case 14:
                zv1 zv1Var = ((cr1) obj).g;
                if (zv1Var.oc == i10) {
                    zv1Var.hb();
                    break;
                }
                break;
            case 15:
                ((jr1) obj).a.J(this.b, 0, 0, 0, true, true);
                break;
            case 16:
                zv1 zv1Var2 = ((dr1) obj).g;
                if (zv1Var2.oc == i10) {
                    zv1Var2.hb();
                    break;
                }
                break;
            case 17:
                zv1 zv1Var3 = ((cr1) obj).g;
                if (zv1Var3.oc == i10) {
                    zv1Var3.hb();
                    break;
                }
                break;
            case 18:
                zv1 zv1Var4 = ((dr1) obj).g;
                if (zv1Var4.oc == i10) {
                    zv1Var4.hb();
                    break;
                }
                break;
            case 19:
                zv1 zv1Var5 = ((dr1) obj).g;
                if (zv1Var5.oc == i10) {
                    zv1Var5.hb();
                    break;
                }
                break;
            case 20:
                zv1 zv1Var6 = ((nu1) obj).D0;
                zv1Var6.C0.g1(i10, zv1Var6.O4);
                break;
            case 21:
                i6 = ((e) ((jv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 22:
                ((rqc) obj).a(Integer.valueOf(i10));
                break;
            case 23:
                ((rqc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                kb4 kb4Var = (kb4) obj;
                String i29 = hb4.i(i10);
                if (i29 != null) {
                    hb4.e.postRunnable(new ab4(i29, kb4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 25:
                e72 e72Var = (e72) obj;
                UndoView undoView = e72Var.Q.x;
                if (i10 == e72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 26:
                tp9 tp9Var = (tp9) obj;
                tp9Var.getClass();
                try {
                    ((wr1) tp9Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    fd4.g(th5, true);
                    return;
                }
            case 27:
                bd2 bd2Var = ((oc2) obj).a;
                int i30 = bd2Var.N5;
                if (i10 == i30) {
                    wp0 wp0Var = (wp0) bd2Var.I5.get(i30);
                    if (wp0Var != null) {
                        hg0 hg0Var = wp0Var.s;
                        if (hg0Var != null) {
                            hg0Var.setState(StateSet.NOTHING);
                        }
                        wp0Var.c(false);
                        if (!bd2Var.Q5.r1) {
                            if (wp0Var.j != null) {
                                bd2Var.o();
                            } else if (wp0Var.i != null) {
                                bd2Var.o();
                                vc2 vc2Var = bd2Var.fb;
                                if (vc2Var != null) {
                                    vc2Var.l0(bd2Var, wp0Var.i);
                                }
                            }
                        }
                    }
                    bd2Var.N5 = -1;
                    bd2Var.r2();
                    break;
                }
                break;
            case 28:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
            default:
                my0 my0Var = (my0) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    my0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i10);
                    S.presentFragment(premiumPreviewFragment);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ze(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
