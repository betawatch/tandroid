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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y02 implements nd, lh9, jd9, lm0, j25, k25, n7, a62, pj, n82, d32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ y02(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [kca] */
    @Override // n82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, vn8 vn8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        qb7 qb7Var;
        final e97 e97Var;
        bw1 bw1Var;
        final e97 e97Var2;
        final vba vbaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 16:
                bw1 bw1Var2 = (bw1) w22Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (bw1Var2.r5()) {
                    iea c = iea.c(null, null, null, null, null, null, null, null, null, null, bw1Var2.l6, null, bw1Var2.F5, bw1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = bw1Var2.X6();
                    c.Q = j;
                    c.R = bw1Var2.j7();
                    c.T = bw1Var2.y5;
                    bw1Var2.getSendMessagesHelper().q0(c);
                    bw1Var2.E4();
                    break;
                }
                break;
            default:
                bw1 bw1Var3 = (bw1) w22Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (bw1Var3.r5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = bw1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final yo8 yo8Var = new yo8(vn8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = bw1Var3.getAccountInstance();
                    long j5 = bw1Var3.l6;
                    e97 e97Var3 = bw1Var3.F5;
                    e97 e97Var4 = bw1Var3.m4;
                    final qv1 qv1Var = bw1Var3.D5;
                    vba X6 = bw1Var3.X6();
                    final long j7 = bw1Var3.j7();
                    final qb7 qb7Var2 = bw1Var3.y5;
                    vq3 vq3Var = kea.J;
                    if (vn8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        e97Var = e97Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = vn8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            mn8 mn8Var = (mn8) sparseArray.valueAt(i6);
                            bw1 bw1Var4 = bw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (mn8Var instanceof un8) {
                                arrayList9.add(((un8) mn8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (mn8Var instanceof qn8) {
                                jea jeaVar = ((qn8) mn8Var).c;
                                jeaVar.B = keyAt;
                                arrayList3.add(jeaVar);
                            } else if (mn8Var instanceof pn8) {
                                pn8 pn8Var = (pn8) mn8Var;
                                String str2 = pn8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = pn8Var.c;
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
                            bw1Var3 = bw1Var4;
                            sparseArray = sparseArray2;
                        }
                        bw1 bw1Var5 = bw1Var3;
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
                        bw1Var = bw1Var5;
                        accountInstance = accountInstance;
                        final jca jcaVar = new jca(arrayList4, arrayList7, accountInstance, arrayList5, j2, e97Var, e97Var4, qv1Var, z, i, X6, j, j7, qb7Var2, yo8Var, arrayList6, arrayList8);
                        e97Var2 = e97Var4;
                        vbaVar = X6;
                        ?? r1 = new Runnable() { // from class: kca
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                jca jcaVar2 = jcaVar;
                                if (isEmpty) {
                                    jcaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                kea.W(accountInstance, arrayList11, j2, e97Var, e97Var2, null, qv1Var, false, true, null, null, z, i, 0, false, null, vbaVar, 0L, false, j, j7, qb7Var2, yo8Var, i8 > 0);
                                kea.J.b(new ax9(jcaVar2, (byte) 22));
                            }
                        };
                        yo8Var = yo8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = j7;
                            qb7Var = qb7Var2;
                            hca hcaVar = new hca(yo8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, e97Var, e97Var2, z, i, 0, null, vbaVar, 0L, false, j, r1);
                            yo8Var = yo8Var;
                            accountInstance = accountInstance;
                            e97Var2 = e97Var2;
                            vbaVar = vbaVar;
                            j4 = j;
                            new Thread(hcaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = j7;
                            qb7Var = qb7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        qb7Var = qb7Var2;
                        e97Var = e97Var3;
                        bw1Var = bw1Var3;
                        e97Var2 = e97Var4;
                        vbaVar = X6;
                        j3 = j7;
                        j4 = j;
                    }
                    iea c2 = iea.c(null, null, null, null, null, null, null, null, yo8Var.a, null, j2, null, e97Var, e97Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = yo8Var.d;
                    c2.L = true;
                    c2.w = yo8Var.e;
                    c2.K = vbaVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = qb7Var;
                    c2.j = yo8Var;
                    kea.B(accountInstance.a).q0(c2);
                    bw1Var.E4();
                    break;
                }
                break;
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 12:
                ((bw1) w22Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((bw1) w22Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((bw1) w22Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof l22)) {
            return false;
        }
        l22 l22Var = (l22) view;
        w22 w22Var = this.b;
        if (w22Var.W0 || (user = l22Var.b) == null) {
            return false;
        }
        w22Var.E0(l22Var.c, user);
        return true;
    }

    @Override // lh9
    public final void e(mh9 mh9Var) {
        this.b.B0();
    }

    @Override // d32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        w22 w22Var = this.b;
        d32 d32Var = w22Var.Z0;
        if (d32Var != null) {
            d32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = w22Var.k1;
        if (eVar == null || !(eVar instanceof bw1)) {
            q22 q22Var = w22Var.d3;
            if (q22Var != null) {
                q22Var.f0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        bw1 bw1Var = (bw1) eVar;
        if (bw1Var.r5()) {
            bw1Var.F6(editable, null);
            k5 accountInstance = bw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = bw1Var.l6;
            e97 e97Var = bw1Var.F5;
            e97 e97Var2 = bw1Var.m4;
            e97 e97Var3 = bw1Var.H5;
            vba X6 = bw1Var.X6();
            vq3 vq3Var = kea.J;
            new Thread(new hca(null, arrayList, j3, accountInstance, editable2, false, null, e97Var3, e97Var, e97Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
            bw1Var.E4();
        }
    }

    @Override // k25
    public final int g() {
        return lvb.v0(lvb.d6, this.b.a);
    }

    @Override // n7
    public final void h(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 4:
                float f = rc6.e(262144) ? 0.85f : 0.76f;
                int v0 = lvb.v0(z ? lvb.a7 : lvb.i5, hvbVar);
                int v02 = lvb.v0(lvb.d6, hvbVar);
                return w22Var.l3 ? mo2.f(0.75f, v02, w22Var.m3) : x1e.m(f, v0, v02);
            case 5:
                if (w22Var.l3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (w22Var.l3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (w22Var.l3) {
                    if (pl.B(w22Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.F4 = true;
                w22Var.dismiss();
                break;
            default:
                w22Var.D0();
                break;
        }
    }

    @Override // j25
    public final void o(int i) {
        w22 w22Var = this.b;
        n25 n25Var = w22Var.e;
        b25 b25Var = w22Var.H4;
        if (Build.VERSION.SDK_INT < 31 || b25Var == null || !n25.f().a) {
            return;
        }
        if (q1e.a(i, 4) || q1e.a(i, 2)) {
            x25 e = n25Var.e();
            e.b(0.0f, w22Var.d.getWidth(), w22Var.d.getHeight());
            b25Var.g(e);
        }
        b25Var.c = w22Var.L4;
        b25Var.d = w22Var.d;
        b25Var.f(!(n25Var.j > 0));
        int i2 = n25Var.k;
        int i3 = n25Var.l;
        b25Var.t = i2;
        b25Var.u = i3;
        b25Var.h();
        w22Var.M4++;
        b25Var.e();
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                w22 w22Var = this.b;
                k22 k22Var = w22Var.H1;
                if (k22Var != w22Var.p1 && k22Var != w22Var.w1) {
                    if (!k22Var.W(z, i, i2, 0L, w22Var.w0())) {
                        w22Var.F4 = true;
                        w22Var.dismiss();
                        break;
                    }
                } else {
                    w22Var.R0(z, i, 0, w22Var.W1, w22Var.w0());
                    break;
                }
                break;
            default:
                w22 w22Var2 = this.b;
                qy1 qy1Var = w22Var2.m1;
                long i3 = qy1Var != null ? qy1Var.i() : 0L;
                y12 y12Var = w22Var2.R1;
                w22Var2.W1 = i3;
                y12Var.setEffect(i3);
                k22 k22Var2 = w22Var2.H1;
                if (k22Var2 == w22Var2.p1 || k22Var2 == w22Var2.w1) {
                    R0 = w22Var2.R0(z, i, i2, i3, w22Var2.w0());
                } else {
                    if (!k22Var2.W(z, i, i2, i3, w22Var2.w0())) {
                        w22Var2.dismiss();
                    }
                    R0 = false;
                }
                qy1 qy1Var2 = w22Var2.m1;
                if (qy1Var2 != null) {
                    qy1Var2.f(!R0);
                    w22Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // lh9
    public final void d() {
    }
}
