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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w22 implements ve, hs9, eo9, io0, aa5, ba5, o7, y72, bl, na2, a52 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ w22(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                t42 t42Var = this.b;
                h42 h42Var = t42Var.K1;
                if (h42Var != t42Var.s1 && h42Var != t42Var.z1) {
                    if (!h42Var.W(z, i, i2, 0L, t42Var.w0())) {
                        t42Var.I4 = true;
                        t42Var.dismiss();
                        break;
                    }
                } else {
                    t42Var.R0(z, i, 0, t42Var.Z1, t42Var.w0());
                    break;
                }
                break;
            default:
                t42 t42Var2 = this.b;
                m02 m02Var = t42Var2.p1;
                long i3 = m02Var != null ? m02Var.i() : 0L;
                v32 v32Var = t42Var2.U1;
                t42Var2.Z1 = i3;
                v32Var.setEffect(i3);
                h42 h42Var2 = t42Var2.K1;
                if (h42Var2 == t42Var2.s1 || h42Var2 == t42Var2.z1) {
                    R0 = t42Var2.R0(z, i, i2, i3, t42Var2.w0());
                } else {
                    if (!h42Var2.W(z, i, i2, i3, t42Var2.w0())) {
                        t42Var2.dismiss();
                    }
                    R0 = false;
                }
                m02 m02Var2 = t42Var2.p1;
                if (m02Var2 != null) {
                    m02Var2.f(!R0);
                    t42Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    @Override // y72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 12:
                ((rx1) t42Var.n1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((rx1) t42Var.n1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((rx1) t42Var.n1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // ba5
    public final int c() {
        return ord.u0(ord.X5, this.b.a);
    }

    @Override // a52
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        t42 t42Var = this.b;
        a52 a52Var = t42Var.c1;
        if (a52Var != null) {
            a52Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = t42Var.n1;
        if (eVar == null || !(eVar instanceof rx1)) {
            n42 n42Var = t42Var.g3;
            if (n42Var != null) {
                n42Var.A0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        rx1 rx1Var = (rx1) eVar;
        if (rx1Var.y5()) {
            rx1Var.N6(editable, null);
            k5 accountInstance = rx1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = rx1Var.q6;
            vh7 vh7Var = rx1Var.K5;
            vh7 vh7Var2 = rx1Var.q4;
            vh7 vh7Var3 = rx1Var.M5;
            hna h7 = rx1Var.h7();
            jv3 jv3Var = wpa.M;
            new Thread(new tna(null, arrayList, j3, accountInstance, editable2, false, null, vh7Var3, vh7Var, vh7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
            rx1Var.K4();
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof i42)) {
            return false;
        }
        i42 i42Var = (i42) view;
        t42 t42Var = this.b;
        if (t42Var.Z0 || (user = i42Var.b) == null) {
            return false;
        }
        t42Var.E0(i42Var.c, user);
        return true;
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 4:
                float f = il6.e(262144) ? 0.85f : 0.76f;
                int u0 = ord.u0(z ? ord.U6 : ord.c5, krdVar);
                int u02 = ord.u0(ord.X5, krdVar);
                return t42Var.o3 ? gr2.f(0.75f, u02, t42Var.p3) : r1g.n(f, u0, u02);
            case 5:
                if (t42Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (t42Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (t42Var.o3) {
                    if (an.B(t42Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // hs9
    public final void g(is9 is9Var) {
        this.b.B0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [zna] */
    @Override // na2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(TLRPC.MessageMedia messageMedia, Editable editable, ey8 ey8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        kk7 kk7Var;
        final vh7 vh7Var;
        rx1 rx1Var;
        final vh7 vh7Var2;
        final hna hnaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 16:
                rx1 rx1Var2 = (rx1) t42Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (rx1Var2.y5()) {
                    upa c = upa.c(null, null, null, null, null, null, null, null, null, null, rx1Var2.q6, null, rx1Var2.K5, rx1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = rx1Var2.h7();
                    c.S = j;
                    c.T = rx1Var2.t7();
                    c.V = rx1Var2.D5;
                    rx1Var2.getSendMessagesHelper().q0(c);
                    rx1Var2.K4();
                    break;
                }
                break;
            default:
                rx1 rx1Var3 = (rx1) t42Var.n1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (rx1Var3.y5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = rx1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final gz8 gz8Var = new gz8(ey8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = rx1Var3.getAccountInstance();
                    long j5 = rx1Var3.q6;
                    vh7 vh7Var3 = rx1Var3.K5;
                    vh7 vh7Var4 = rx1Var3.q4;
                    final gx1 gx1Var = rx1Var3.I5;
                    hna h7 = rx1Var3.h7();
                    final long t7 = rx1Var3.t7();
                    final kk7 kk7Var2 = rx1Var3.D5;
                    jv3 jv3Var = wpa.M;
                    if (ey8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        vh7Var = vh7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = ey8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            vx8 vx8Var = (vx8) sparseArray.valueAt(i6);
                            rx1 rx1Var4 = rx1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (vx8Var instanceof dy8) {
                                arrayList9.add(((dy8) vx8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (vx8Var instanceof zx8) {
                                vpa vpaVar = ((zx8) vx8Var).c;
                                vpaVar.B = keyAt;
                                arrayList3.add(vpaVar);
                            } else if (vx8Var instanceof yx8) {
                                yx8 yx8Var = (yx8) vx8Var;
                                String str2 = yx8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = yx8Var.c;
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
                            rx1Var3 = rx1Var4;
                            sparseArray = sparseArray2;
                        }
                        rx1 rx1Var5 = rx1Var3;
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
                        rx1Var = rx1Var5;
                        accountInstance = accountInstance;
                        final yna ynaVar = new yna(arrayList4, arrayList7, accountInstance, arrayList5, j2, vh7Var, vh7Var4, gx1Var, z, i, h7, j, t7, kk7Var2, gz8Var, arrayList6, arrayList8);
                        vh7Var2 = vh7Var4;
                        hnaVar = h7;
                        ?? r1 = new Runnable() { // from class: zna
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                yna ynaVar2 = ynaVar;
                                if (isEmpty) {
                                    ynaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                wpa.W(accountInstance, arrayList11, j2, vh7Var, vh7Var2, null, gx1Var, false, true, null, null, z, i, 0, false, null, hnaVar, 0L, false, j, t7, kk7Var2, gz8Var, i8 > 0);
                                wpa.M.b(new yja(ynaVar2, (byte) 5));
                            }
                        };
                        gz8Var = gz8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = t7;
                            kk7Var = kk7Var2;
                            tna tnaVar = new tna(gz8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, vh7Var, vh7Var2, z, i, 0, null, hnaVar, 0L, false, j, r1);
                            gz8Var = gz8Var;
                            accountInstance = accountInstance;
                            vh7Var2 = vh7Var2;
                            hnaVar = hnaVar;
                            j4 = j;
                            new Thread(tnaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = t7;
                            kk7Var = kk7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        kk7Var = kk7Var2;
                        vh7Var = vh7Var3;
                        rx1Var = rx1Var3;
                        vh7Var2 = vh7Var4;
                        hnaVar = h7;
                        j3 = t7;
                        j4 = j;
                    }
                    upa c2 = upa.c(null, null, null, null, null, null, null, null, gz8Var.a, null, j2, null, vh7Var, vh7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = gz8Var.d;
                    c2.L = true;
                    c2.w = gz8Var.e;
                    c2.K = hnaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = kk7Var;
                    c2.j = gz8Var;
                    wpa.B(accountInstance.a).q0(c2);
                    rx1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // o7
    public final void l(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                t42Var.I4 = true;
                t42Var.dismiss();
                break;
            default:
                t42Var.D0();
                break;
        }
    }

    @Override // aa5
    public final void r(int i) {
        t42 t42Var = this.b;
        ea5 ea5Var = t42Var.e;
        t95 t95Var = t42Var.K4;
        if (Build.VERSION.SDK_INT < 31 || t95Var == null || !ea5.f().a) {
            return;
        }
        if (e1g.a(i, 4) || e1g.a(i, 2)) {
            oa5 e = ea5Var.e();
            e.b(0.0f, t42Var.d.getWidth(), t42Var.d.getHeight());
            t95Var.g(e);
        }
        t95Var.c = t42Var.O4;
        t95Var.d = t42Var.d;
        t95Var.f(!(ea5Var.j > 0));
        int i2 = ea5Var.k;
        int i3 = ea5Var.l;
        t95Var.t = i2;
        t95Var.u = i3;
        t95Var.h();
        t42Var.P4++;
        t95Var.e();
    }

    @Override // hs9
    public final void a() {
    }
}
