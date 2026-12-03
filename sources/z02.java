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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z02 implements nd, gg9, cc9, lm0, b25, c25, m7, b62, pj, o82, e32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    public /* synthetic */ z02(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [cba] */
    @Override // o82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, om8 om8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        fb7 fb7Var;
        final u87 u87Var;
        cw1 cw1Var;
        final u87 u87Var2;
        final naa naaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 16:
                cw1 cw1Var2 = (cw1) x22Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (cw1Var2.r5()) {
                    bda c = bda.c(null, null, null, null, null, null, null, null, null, null, cw1Var2.l6, null, cw1Var2.F5, cw1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = cw1Var2.X6();
                    c.Q = j;
                    c.R = cw1Var2.j7();
                    c.T = cw1Var2.y5;
                    cw1Var2.getSendMessagesHelper().q0(c);
                    cw1Var2.E4();
                    break;
                }
                break;
            default:
                cw1 cw1Var3 = (cw1) x22Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (cw1Var3.r5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = cw1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final qn8 qn8Var = new qn8(om8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = cw1Var3.getAccountInstance();
                    long j5 = cw1Var3.l6;
                    u87 u87Var3 = cw1Var3.F5;
                    u87 u87Var4 = cw1Var3.m4;
                    final rv1 rv1Var = cw1Var3.D5;
                    naa X6 = cw1Var3.X6();
                    final long j7 = cw1Var3.j7();
                    final fb7 fb7Var2 = cw1Var3.y5;
                    vq3 vq3Var = dda.J;
                    if (om8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        u87Var = u87Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = om8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            fm8 fm8Var = (fm8) sparseArray.valueAt(i6);
                            cw1 cw1Var4 = cw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (fm8Var instanceof nm8) {
                                arrayList9.add(((nm8) fm8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (fm8Var instanceof jm8) {
                                cda cdaVar = ((jm8) fm8Var).c;
                                cdaVar.B = keyAt;
                                arrayList3.add(cdaVar);
                            } else if (fm8Var instanceof im8) {
                                im8 im8Var = (im8) fm8Var;
                                String str2 = im8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = im8Var.c;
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
                            cw1Var3 = cw1Var4;
                            sparseArray = sparseArray2;
                        }
                        cw1 cw1Var5 = cw1Var3;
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
                        cw1Var = cw1Var5;
                        accountInstance = accountInstance;
                        final bba bbaVar = new bba(arrayList4, arrayList7, accountInstance, arrayList5, j2, u87Var, u87Var4, rv1Var, z, i, X6, j, j7, fb7Var2, qn8Var, arrayList6, arrayList8);
                        u87Var2 = u87Var4;
                        naaVar = X6;
                        ?? r1 = new Runnable() { // from class: cba
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                bba bbaVar2 = bbaVar;
                                if (isEmpty) {
                                    bbaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                dda.W(accountInstance, arrayList11, j2, u87Var, u87Var2, null, rv1Var, false, true, null, null, z, i, 0, false, null, naaVar, 0L, false, j, j7, fb7Var2, qn8Var, i8 > 0);
                                dda.J.b(new d1a(bbaVar2, (byte) 18));
                            }
                        };
                        qn8Var = qn8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = j7;
                            fb7Var = fb7Var2;
                            zaa zaaVar = new zaa(qn8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, u87Var, u87Var2, z, i, 0, null, naaVar, 0L, false, j, r1);
                            qn8Var = qn8Var;
                            accountInstance = accountInstance;
                            u87Var2 = u87Var2;
                            naaVar = naaVar;
                            j4 = j;
                            new Thread(zaaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = j7;
                            fb7Var = fb7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        fb7Var = fb7Var2;
                        u87Var = u87Var3;
                        cw1Var = cw1Var3;
                        u87Var2 = u87Var4;
                        naaVar = X6;
                        j3 = j7;
                        j4 = j;
                    }
                    bda c2 = bda.c(null, null, null, null, null, null, null, null, qn8Var.a, null, j2, null, u87Var, u87Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = qn8Var.d;
                    c2.L = true;
                    c2.w = qn8Var.e;
                    c2.K = naaVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = fb7Var;
                    c2.j = qn8Var;
                    dda.B(accountInstance.a).q0(c2);
                    cw1Var.E4();
                    break;
                }
                break;
        }
    }

    @Override // b62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 12:
                ((cw1) x22Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((cw1) x22Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((cw1) x22Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof m22)) {
            return false;
        }
        m22 m22Var = (m22) view;
        x22 x22Var = this.b;
        if (x22Var.W0 || (user = m22Var.b) == null) {
            return false;
        }
        x22Var.E0(m22Var.c, user);
        return true;
    }

    @Override // gg9
    public final void e(hg9 hg9Var) {
        this.b.B0();
    }

    @Override // e32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        x22 x22Var = this.b;
        e32 e32Var = x22Var.Z0;
        if (e32Var != null) {
            e32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = x22Var.k1;
        if (eVar == null || !(eVar instanceof cw1)) {
            r22 r22Var = x22Var.d3;
            if (r22Var != null) {
                r22Var.f0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        cw1 cw1Var = (cw1) eVar;
        if (cw1Var.r5()) {
            cw1Var.F6(editable, null);
            k5 accountInstance = cw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = cw1Var.l6;
            u87 u87Var = cw1Var.F5;
            u87 u87Var2 = cw1Var.m4;
            u87 u87Var3 = cw1Var.H5;
            naa X6 = cw1Var.X6();
            vq3 vq3Var = dda.J;
            new Thread(new zaa(null, arrayList, j3, accountInstance, editable2, false, null, u87Var3, u87Var, u87Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
            cw1Var.E4();
        }
    }

    @Override // c25
    public final int g() {
        return wtb.v0(wtb.d6, this.b.a);
    }

    @Override // m7
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // lm0
    public final int l(stb stbVar, boolean z) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 4:
                float f = hc6.e(262144) ? 0.85f : 0.76f;
                int v0 = wtb.v0(z ? wtb.a7 : wtb.i5, stbVar);
                int v02 = wtb.v0(wtb.d6, stbVar);
                return x22Var.l3 ? mo2.f(0.75f, v02, x22Var.m3) : h0e.m(f, v0, v02);
            case 5:
                if (x22Var.l3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (x22Var.l3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (x22Var.l3) {
                    if (pl.B(x22Var.m3) <= 0.72f) {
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
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.F4 = true;
                x22Var.dismiss();
                break;
            default:
                x22Var.D0();
                break;
        }
    }

    @Override // b25
    public final void o(int i) {
        x22 x22Var = this.b;
        f25 f25Var = x22Var.e;
        t15 t15Var = x22Var.H4;
        if (Build.VERSION.SDK_INT < 31 || t15Var == null || !f25.f().a) {
            return;
        }
        if (a0e.a(i, 4) || a0e.a(i, 2)) {
            p25 e = f25Var.e();
            e.b(0.0f, x22Var.d.getWidth(), x22Var.d.getHeight());
            t15Var.g(e);
        }
        t15Var.c = x22Var.L4;
        t15Var.d = x22Var.d;
        t15Var.f(!(f25Var.j > 0));
        int i2 = f25Var.k;
        int i3 = f25Var.l;
        t15Var.t = i2;
        t15Var.u = i3;
        t15Var.h();
        x22Var.M4++;
        t15Var.e();
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                x22 x22Var = this.b;
                l22 l22Var = x22Var.H1;
                if (l22Var != x22Var.p1 && l22Var != x22Var.w1) {
                    if (!l22Var.W(z, i, i2, 0L, x22Var.w0())) {
                        x22Var.F4 = true;
                        x22Var.dismiss();
                        break;
                    }
                } else {
                    x22Var.R0(z, i, 0, x22Var.W1, x22Var.w0());
                    break;
                }
                break;
            default:
                x22 x22Var2 = this.b;
                ry1 ry1Var = x22Var2.m1;
                long i3 = ry1Var != null ? ry1Var.i() : 0L;
                z12 z12Var = x22Var2.R1;
                x22Var2.W1 = i3;
                z12Var.setEffect(i3);
                l22 l22Var2 = x22Var2.H1;
                if (l22Var2 == x22Var2.p1 || l22Var2 == x22Var2.w1) {
                    R0 = x22Var2.R0(z, i, i2, i3, x22Var2.w0());
                } else {
                    if (!l22Var2.W(z, i, i2, i3, x22Var2.w0())) {
                        x22Var2.dismiss();
                    }
                    R0 = false;
                }
                ry1 ry1Var2 = x22Var2.m1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!R0);
                    x22Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // gg9
    public final void d() {
    }
}
