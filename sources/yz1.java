// default package

import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz1 implements te, kf9, hb9, gn0, f35, g35, o7, v42, qk, h72, z12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ yz1(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                s12 s12Var = this.b;
                g12 g12Var = s12Var.K1;
                if (g12Var != s12Var.s1 && g12Var != s12Var.z1) {
                    if (!g12Var.W(z, i, i2, 0L, s12Var.v0())) {
                        s12Var.I4 = true;
                        s12Var.dismiss();
                        break;
                    }
                } else {
                    s12Var.R0(z, i, 0, s12Var.Z1, s12Var.v0());
                    break;
                }
                break;
            default:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.p1;
                long i3 = rx1Var != null ? rx1Var.i() : 0L;
                w02 w02Var = s12Var2.U1;
                s12Var2.Z1 = i3;
                w02Var.setEffect(i3);
                g12 g12Var2 = s12Var2.K1;
                if (g12Var2 == s12Var2.s1 || g12Var2 == s12Var2.z1) {
                    R0 = s12Var2.R0(z, i, i2, i3, s12Var2.v0());
                } else {
                    if (!g12Var2.W(z, i, i2, i3, s12Var2.v0())) {
                        s12Var2.dismiss();
                    }
                    R0 = false;
                }
                rx1 rx1Var2 = s12Var2.p1;
                if (rx1Var2 != null) {
                    rx1Var2.f(!R0);
                    s12Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [i9a] */
    @Override // h72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(mfc mfcVar, Editable editable, sm8 sm8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        ha7 ha7Var;
        final z77 z77Var;
        wu1 wu1Var;
        final z77 z77Var2;
        final v8a v8aVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 16:
                wu1 wu1Var2 = (wu1) s12Var.n1;
                kgc kgcVar = (kgc) mfcVar;
                if (wu1Var2.y5()) {
                    fba e = fba.e(null, null, null, null, null, null, null, null, null, null, wu1Var2.q6, null, wu1Var2.K5, wu1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    e.l = kgcVar;
                    e.K = wu1Var2.h7();
                    e.S = j;
                    e.T = wu1Var2.t7();
                    e.V = wu1Var2.D5;
                    wu1Var2.getSendMessagesHelper().q0(e);
                    wu1Var2.K4();
                    break;
                }
                break;
            default:
                wu1 wu1Var3 = (wu1) s12Var.n1;
                hgc hgcVar = (hgc) mfcVar;
                if (wu1Var3.y5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = wu1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final tn8 tn8Var = new tn8(sm8Var, hgcVar, nextLong, str, arrayList2, arrayList);
                    final l5 accountInstance = wu1Var3.getAccountInstance();
                    long j5 = wu1Var3.q6;
                    z77 z77Var3 = wu1Var3.K5;
                    z77 z77Var4 = wu1Var3.q4;
                    final nu1 nu1Var = wu1Var3.I5;
                    v8a h7 = wu1Var3.h7();
                    final long t7 = wu1Var3.t7();
                    final ha7 ha7Var2 = wu1Var3.D5;
                    tq3 tq3Var = hba.M;
                    if (sm8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        z77Var = z77Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = sm8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            jm8 jm8Var = (jm8) sparseArray.valueAt(i6);
                            wu1 wu1Var4 = wu1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (jm8Var instanceof rm8) {
                                arrayList9.add(((rm8) jm8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (jm8Var instanceof nm8) {
                                gba gbaVar = ((nm8) jm8Var).c;
                                gbaVar.B = keyAt;
                                arrayList3.add(gbaVar);
                            } else if (jm8Var instanceof mm8) {
                                mm8 mm8Var = (mm8) jm8Var;
                                String str2 = mm8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = mm8Var.c;
                                    if (uri != null) {
                                        arrayList7.add(uri);
                                        arrayList8.add(Integer.valueOf(keyAt));
                                    }
                                } else {
                                    arrayList4.add(str2);
                                    arrayList5.add(str2);
                                    arrayList6.add(Integer.valueOf(keyAt));
                                }
                            }
                            i6++;
                            size = i7;
                            wu1Var3 = wu1Var4;
                            sparseArray = sparseArray2;
                        }
                        wu1 wu1Var5 = wu1Var3;
                        if (arrayList3.isEmpty()) {
                            i2 = 0;
                        } else {
                            iArr[0] = iArr[0] + 1;
                            i2 = 1;
                        }
                        if (arrayList4.isEmpty() && arrayList7.isEmpty()) {
                            i4 = i2;
                            i3 = 1;
                        } else {
                            i3 = 1;
                            iArr[0] = iArr[0] + 1;
                            i4 = 1;
                        }
                        if (arrayList9.isEmpty()) {
                            i5 = i4;
                        } else {
                            iArr[0] = iArr[0] + i3;
                            i5 = i3;
                        }
                        wu1Var = wu1Var5;
                        accountInstance = accountInstance;
                        final h9a h9aVar = new h9a(arrayList4, arrayList7, accountInstance, arrayList5, j2, z77Var, z77Var4, nu1Var, z, i, h7, j, t7, ha7Var2, tn8Var, arrayList6, arrayList8);
                        z77Var2 = z77Var4;
                        v8aVar = h7;
                        ?? r1 = new Runnable() { // from class: i9a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                h9a h9aVar2 = h9aVar;
                                if (isEmpty) {
                                    h9aVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                hba.W(accountInstance, arrayList11, j2, z77Var, z77Var2, null, nu1Var, false, true, null, null, z, i, 0, false, null, v8aVar, 0L, false, j, t7, ha7Var2, tn8Var, i8 > 0);
                                hba.M.b(new d5a(h9aVar2, (byte) 7));
                            }
                        };
                        tn8Var = tn8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = t7;
                            ha7Var = ha7Var2;
                            o9a o9aVar = new o9a(tn8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, z77Var, z77Var2, z, i, 0, null, v8aVar, 0L, false, j, r1);
                            tn8Var = tn8Var;
                            accountInstance = accountInstance;
                            z77Var2 = z77Var2;
                            v8aVar = v8aVar;
                            j4 = j;
                            new Thread(o9aVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = t7;
                            ha7Var = ha7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        ha7Var = ha7Var2;
                        z77Var = z77Var3;
                        wu1Var = wu1Var3;
                        z77Var2 = z77Var4;
                        v8aVar = h7;
                        j3 = t7;
                        j4 = j;
                    }
                    fba e2 = fba.e(null, null, null, null, null, null, null, null, tn8Var.a, null, j2, null, z77Var, z77Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    e2.b = tn8Var.d;
                    e2.L = true;
                    e2.w = tn8Var.e;
                    e2.K = v8aVar;
                    e2.S = j4;
                    e2.T = j3;
                    e2.V = ha7Var;
                    e2.j = tn8Var;
                    hba.B(accountInstance.a).q0(e2);
                    wu1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // v42
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 12:
                ((wu1) s12Var.n1).c(mfcVar, i, z, i2, 0L);
                break;
            case 15:
                ((wu1) s12Var.n1).c(mfcVar, i, z, i2, j);
                break;
            default:
                ((wu1) s12Var.n1).c(mfcVar, i, z, i2, j);
                break;
        }
    }

    @Override // z12
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        s12 s12Var = this.b;
        z12 z12Var = s12Var.c1;
        if (z12Var != null) {
            z12Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = s12Var.n1;
        if (eVar == null || !(eVar instanceof wu1)) {
            m12 m12Var = s12Var.g3;
            if (m12Var != null) {
                m12Var.K0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        wu1 wu1Var = (wu1) eVar;
        if (wu1Var.y5()) {
            wu1Var.N6(editable, null);
            l5 accountInstance = wu1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = wu1Var.q6;
            z77 z77Var = wu1Var.K5;
            z77 z77Var2 = wu1Var.q4;
            z77 z77Var3 = wu1Var.M5;
            v8a h7 = wu1Var.h7();
            tq3 tq3Var = hba.M;
            new Thread(new o9a(null, arrayList, j3, accountInstance, editable2, false, null, z77Var3, z77Var, z77Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
            wu1Var.K4();
        }
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 4:
                float f = a3i.e(262144) ? 0.85f : 0.76f;
                int u0 = ave.u0(z ? ave.U6 : ave.c5, wueVar);
                int u02 = ave.u0(ave.X5, wueVar);
                return s12Var.o3 ? en2.f(0.75f, u02, s12Var.p3) : u3h.n(f, u0, u02);
            case 5:
                if (s12Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (s12Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (s12Var.o3) {
                    if (pm.B(s12Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        s8d s8dVar;
        if (!(view instanceof h12)) {
            return false;
        }
        h12 h12Var = (h12) view;
        s12 s12Var = this.b;
        if (s12Var.Z0 || (s8dVar = h12Var.b) == null) {
            return false;
        }
        s12Var.D0(h12Var.c, s8dVar);
        return true;
    }

    @Override // kf9
    public final void g(lf9 lf9Var) {
        this.b.A0();
    }

    @Override // g35
    public final int h() {
        return ave.u0(ave.X5, this.b.a);
    }

    @Override // o7
    public final void l(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.I4 = true;
                s12Var.dismiss();
                break;
            default:
                s12Var.C0();
                break;
        }
    }

    @Override // f35
    public final void r(int i) {
        s12 s12Var = this.b;
        j35 j35Var = s12Var.e;
        y25 y25Var = s12Var.K4;
        if (Build.VERSION.SDK_INT < 31 || y25Var == null || !j35.f().a) {
            return;
        }
        if (o3h.a(i, 4) || o3h.a(i, 2)) {
            t35 e = j35Var.e();
            e.b(0.0f, s12Var.d.getWidth(), s12Var.d.getHeight());
            y25Var.g(e);
        }
        y25Var.c = s12Var.O4;
        y25Var.d = s12Var.d;
        y25Var.f(!(j35Var.j > 0));
        int i2 = j35Var.k;
        int i3 = j35Var.l;
        y25Var.t = i2;
        y25Var.u = i3;
        y25Var.h();
        s12Var.P4++;
        y25Var.e();
    }

    @Override // kf9
    public final void a() {
    }
}
