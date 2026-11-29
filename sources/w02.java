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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w02 implements fe, od9, k99, l05, nm0, k05, m7, s52, c82, hk, v22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o22 b;

    public /* synthetic */ w02(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [j8a] */
    @Override // c82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, uj8 uj8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        e97 e97Var;
        final s67 s67Var;
        zv1 zv1Var;
        final s67 s67Var2;
        final u7a u7aVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 13:
                zv1 zv1Var2 = (zv1) o22Var.Z1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (zv1Var2.r5()) {
                    haa c = haa.c(null, null, null, null, null, null, null, null, null, null, zv1Var2.l6, null, zv1Var2.F5, zv1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = zv1Var2.X6();
                    c.Q = j;
                    c.R = zv1Var2.k7();
                    c.T = zv1Var2.y5;
                    zv1Var2.getSendMessagesHelper().q0(c);
                    zv1Var2.E4();
                    break;
                }
                break;
            default:
                zv1 zv1Var3 = (zv1) o22Var.Z1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (zv1Var3.r5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = zv1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final wk8 wk8Var = new wk8(uj8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = zv1Var3.getAccountInstance();
                    long j5 = zv1Var3.l6;
                    s67 s67Var3 = zv1Var3.F5;
                    s67 s67Var4 = zv1Var3.m4;
                    final ov1 ov1Var = zv1Var3.D5;
                    u7a X6 = zv1Var3.X6();
                    final long k7 = zv1Var3.k7();
                    final e97 e97Var2 = zv1Var3.y5;
                    aq3 aq3Var = jaa.J;
                    if (uj8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        s67Var = s67Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = uj8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            lj8 lj8Var = (lj8) sparseArray.valueAt(i6);
                            zv1 zv1Var4 = zv1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (lj8Var instanceof tj8) {
                                arrayList9.add(((tj8) lj8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (lj8Var instanceof pj8) {
                                iaa iaaVar = ((pj8) lj8Var).c;
                                iaaVar.B = keyAt;
                                arrayList3.add(iaaVar);
                            } else if (lj8Var instanceof oj8) {
                                oj8 oj8Var = (oj8) lj8Var;
                                String str2 = oj8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = oj8Var.c;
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
                            zv1Var3 = zv1Var4;
                            sparseArray = sparseArray2;
                        }
                        zv1 zv1Var5 = zv1Var3;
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
                        zv1Var = zv1Var5;
                        accountInstance = accountInstance;
                        final i8a i8aVar = new i8a(arrayList4, arrayList7, accountInstance, arrayList5, j2, s67Var, s67Var4, ov1Var, z, i, X6, j, k7, e97Var2, wk8Var, arrayList6, arrayList8);
                        s67Var2 = s67Var4;
                        u7aVar = X6;
                        ?? r1 = new Runnable() { // from class: j8a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                i8a i8aVar2 = i8aVar;
                                if (isEmpty) {
                                    i8aVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                jaa.W(accountInstance, arrayList11, j2, s67Var, s67Var2, null, ov1Var, false, true, null, null, z, i, 0, false, null, u7aVar, 0L, false, j, k7, e97Var2, wk8Var, i8 > 0);
                                jaa.J.c(new xy9(i8aVar2, (byte) 15));
                            }
                        };
                        wk8Var = wk8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = k7;
                            e97Var = e97Var2;
                            g8a g8aVar = new g8a(wk8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, s67Var, s67Var2, z, i, 0, null, u7aVar, 0L, false, j, r1);
                            wk8Var = wk8Var;
                            accountInstance = accountInstance;
                            s67Var2 = s67Var2;
                            u7aVar = u7aVar;
                            j4 = j;
                            new Thread(g8aVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = k7;
                            e97Var = e97Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        e97Var = e97Var2;
                        s67Var = s67Var3;
                        zv1Var = zv1Var3;
                        s67Var2 = s67Var4;
                        u7aVar = X6;
                        j3 = k7;
                        j4 = j;
                    }
                    haa c2 = haa.c(null, null, null, null, null, null, null, null, wk8Var.a, null, j2, null, s67Var, s67Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = wk8Var.d;
                    c2.L = true;
                    c2.w = wk8Var.e;
                    c2.K = u7aVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = e97Var;
                    c2.j = wk8Var;
                    jaa.B(accountInstance.a).q0(c2);
                    zv1Var.E4();
                    break;
                }
                break;
        }
    }

    @Override // s52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 11:
                ((zv1) o22Var.Z1).b(messageMedia, i, z, i2, 0L);
                break;
            case 12:
                ((zv1) o22Var.Z1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((zv1) o22Var.Z1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // k99
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof h22)) {
            return false;
        }
        h22 h22Var = (h22) view;
        o22 o22Var = this.b;
        if (o22Var.P1 || (user = h22Var.b) == null) {
            return false;
        }
        o22Var.g1(h22Var.c, user);
        return true;
    }

    @Override // nm0
    public final int e(wqb wqbVar, boolean z) {
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 4:
                float f = ga6.e(262144) ? 0.85f : 0.76f;
                int v0 = brb.v0(z ? brb.a7 : brb.i5, wqbVar);
                int v02 = brb.v0(brb.d6, wqbVar);
                return o22Var.j4 ? co2.f(0.75f, v02, o22Var.k4) : swd.m(f, v0, v02);
            case 5:
                if (o22Var.j4) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (o22Var.j4) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (o22Var.j4) {
                    if (hm.B(o22Var.k4) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // od9
    public final void f(pd9 pd9Var) {
        this.b.e1();
    }

    @Override // v22
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        o22 o22Var = this.b;
        v22 v22Var = o22Var.S1;
        if (v22Var != null) {
            v22Var.g(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = o22Var.Z1;
        if (eVar == null || !(eVar instanceof zv1)) {
            m22 m22Var = o22Var.W3;
            if (m22Var != null) {
                m22Var.z0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        zv1 zv1Var = (zv1) eVar;
        if (zv1Var.r5()) {
            zv1Var.F6(editable, null);
            k5 accountInstance = zv1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = zv1Var.l6;
            s67 s67Var = zv1Var.F5;
            s67 s67Var2 = zv1Var.m4;
            s67 s67Var3 = zv1Var.H5;
            u7a X6 = zv1Var.X6();
            aq3 aq3Var = jaa.J;
            new Thread(new g8a(null, arrayList, j3, accountInstance, editable2, false, null, s67Var3, s67Var, s67Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
            zv1Var.E4();
        }
    }

    @Override // l05
    public final int i() {
        return brb.v0(brb.d6, this.b.J0);
    }

    @Override // m7
    public final void j(int i) {
        this.b.U2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // k05
    public final void p(int i) {
        o22 o22Var = this.b;
        as3 as3Var = o22Var.C4;
        if (Build.VERSION.SDK_INT < 31 || as3Var == null) {
            return;
        }
        if (nwd.a(i, 4)) {
            y05 e = o22Var.X0.e();
            e.b(o22Var.b.getY(), o22Var.b.getWidth(), o22Var.b.getY() + o22Var.b.getHeight());
            as3Var.h(e);
        }
        as3Var.e(o22Var.F4, o22Var.b.getWidth(), o22Var.b.getHeight());
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        o22 o22Var = this.b;
        o22Var.A4 = true;
        o22Var.dismiss();
    }

    @Override // hk
    public final void y(int i, int i2, boolean z) {
        boolean q1;
        switch (this.a) {
            case 14:
                o22 o22Var = this.b;
                g22 g22Var = o22Var.v2;
                if (g22Var != o22Var.d2 && g22Var != o22Var.k2) {
                    if (!g22Var.K(z, i, i2, 0L, o22Var.b1())) {
                        o22Var.A4 = true;
                        o22Var.dismiss();
                        break;
                    }
                } else {
                    o22Var.q1(z, i, 0, o22Var.K2, o22Var.b1());
                    break;
                }
                break;
            default:
                o22 o22Var2 = this.b;
                py1 py1Var = o22Var2.b2;
                long i3 = py1Var != null ? py1Var.i() : 0L;
                v12 v12Var = o22Var2.F2;
                o22Var2.K2 = i3;
                v12Var.setEffect(i3);
                g22 g22Var2 = o22Var2.v2;
                if (g22Var2 == o22Var2.d2 || g22Var2 == o22Var2.k2) {
                    q1 = o22Var2.q1(z, i, i2, i3, o22Var2.b1());
                } else {
                    if (!g22Var2.K(z, i, i2, i3, o22Var2.b1())) {
                        o22Var2.dismiss();
                    }
                    q1 = false;
                }
                py1 py1Var2 = o22Var2.b2;
                if (py1Var2 != null) {
                    py1Var2.f(!q1);
                    o22Var2.b2 = null;
                    break;
                }
                break;
        }
    }

    @Override // od9
    public final void c() {
    }
}
