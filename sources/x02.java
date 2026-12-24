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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x02 implements vd, tl9, rh9, um0, t45, u45, o7, a62, bk, p82, b32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u22 b;

    public /* synthetic */ x02(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                u22 u22Var = this.b;
                i22 i22Var = u22Var.H1;
                if (i22Var != u22Var.p1 && i22Var != u22Var.w1) {
                    if (!i22Var.W(z, i, i2, 0L, u22Var.w0())) {
                        u22Var.F4 = true;
                        u22Var.dismiss();
                        break;
                    }
                } else {
                    u22Var.R0(z, i, 0, u22Var.W1, u22Var.w0());
                    break;
                }
                break;
            default:
                u22 u22Var2 = this.b;
                py1 py1Var = u22Var2.m1;
                long i3 = py1Var != null ? py1Var.i() : 0L;
                w12 w12Var = u22Var2.R1;
                u22Var2.W1 = i3;
                w12Var.setEffect(i3);
                i22 i22Var2 = u22Var2.H1;
                if (i22Var2 == u22Var2.p1 || i22Var2 == u22Var2.w1) {
                    R0 = u22Var2.R0(z, i, i2, i3, u22Var2.w0());
                } else {
                    if (!i22Var2.W(z, i, i2, i3, u22Var2.w0())) {
                        u22Var2.dismiss();
                    }
                    R0 = false;
                }
                py1 py1Var2 = u22Var2.m1;
                if (py1Var2 != null) {
                    py1Var2.f(!R0);
                    u22Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 12:
                ((zv1) u22Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((zv1) u22Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((zv1) u22Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [rga] */
    @Override // p82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageMedia messageMedia, Editable editable, vr8 vr8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        te7 te7Var;
        final fc7 fc7Var;
        zv1 zv1Var;
        final fc7 fc7Var2;
        final zfa zfaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 16:
                zv1 zv1Var2 = (zv1) u22Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (zv1Var2.q5()) {
                    nia c = nia.c(null, null, null, null, null, null, null, null, null, null, zv1Var2.m6, null, zv1Var2.G5, zv1Var2.n4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = zv1Var2.W6();
                    c.S = j;
                    c.T = zv1Var2.i7();
                    c.V = zv1Var2.z5;
                    zv1Var2.getSendMessagesHelper().q0(c);
                    zv1Var2.D4();
                    break;
                }
                break;
            default:
                zv1 zv1Var3 = (zv1) u22Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (zv1Var3.q5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = zv1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final xs8 xs8Var = new xs8(vr8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = zv1Var3.getAccountInstance();
                    long j5 = zv1Var3.m6;
                    fc7 fc7Var3 = zv1Var3.G5;
                    fc7 fc7Var4 = zv1Var3.n4;
                    final ov1 ov1Var = zv1Var3.E5;
                    zfa W6 = zv1Var3.W6();
                    final long i7 = zv1Var3.i7();
                    final te7 te7Var2 = zv1Var3.z5;
                    wr3 wr3Var = pia.J;
                    if (vr8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        fc7Var = fc7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = vr8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i8 = size;
                            mr8 mr8Var = (mr8) sparseArray.valueAt(i6);
                            zv1 zv1Var4 = zv1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (mr8Var instanceof ur8) {
                                arrayList9.add(((ur8) mr8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (mr8Var instanceof qr8) {
                                oia oiaVar = ((qr8) mr8Var).c;
                                oiaVar.B = keyAt;
                                arrayList3.add(oiaVar);
                            } else if (mr8Var instanceof pr8) {
                                pr8 pr8Var = (pr8) mr8Var;
                                String str2 = pr8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = pr8Var.c;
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
                            size = i8;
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
                        final qga qgaVar = new qga(arrayList4, arrayList7, accountInstance, arrayList5, j2, fc7Var, fc7Var4, ov1Var, z, i, W6, j, i7, te7Var2, xs8Var, arrayList6, arrayList8);
                        fc7Var2 = fc7Var4;
                        zfaVar = W6;
                        ?? r1 = new Runnable() { // from class: rga
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                qga qgaVar2 = qgaVar;
                                if (isEmpty) {
                                    qgaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i9 = iArr2[0] - 1;
                                iArr2[0] = i9;
                                pia.W(accountInstance, arrayList11, j2, fc7Var, fc7Var2, null, ov1Var, false, true, null, null, z, i, 0, false, null, zfaVar, 0L, false, j, i7, te7Var2, xs8Var, i9 > 0);
                                pia.J.b(new gx9(qgaVar2, (byte) 28));
                            }
                        };
                        xs8Var = xs8Var;
                        if (!arrayList9.isEmpty()) {
                            int i9 = iArr[0] - 1;
                            iArr[0] = i9;
                            j3 = i7;
                            te7Var = te7Var2;
                            lga lgaVar = new lga(xs8Var, arrayList9, j2, accountInstance, "", i9 > 0, arrayList10, null, fc7Var, fc7Var2, z, i, 0, null, zfaVar, 0L, false, j, r1);
                            xs8Var = xs8Var;
                            accountInstance = accountInstance;
                            fc7Var2 = fc7Var2;
                            zfaVar = zfaVar;
                            j4 = j;
                            new Thread(lgaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = i7;
                            te7Var = te7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        te7Var = te7Var2;
                        fc7Var = fc7Var3;
                        zv1Var = zv1Var3;
                        fc7Var2 = fc7Var4;
                        zfaVar = W6;
                        j3 = i7;
                        j4 = j;
                    }
                    nia c2 = nia.c(null, null, null, null, null, null, null, null, xs8Var.a, null, j2, null, fc7Var, fc7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = xs8Var.d;
                    c2.L = true;
                    c2.w = xs8Var.e;
                    c2.K = zfaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = te7Var;
                    c2.j = xs8Var;
                    pia.B(accountInstance.a).q0(c2);
                    zv1Var.D4();
                    break;
                }
                break;
        }
    }

    @Override // tl9
    public final void d(ul9 ul9Var) {
        this.b.B0();
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof j22)) {
            return false;
        }
        j22 j22Var = (j22) view;
        u22 u22Var = this.b;
        if (u22Var.W0 || (user = j22Var.b) == null) {
            return false;
        }
        u22Var.E0(j22Var.c, user);
        return true;
    }

    @Override // b32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        u22 u22Var = this.b;
        b32 b32Var = u22Var.Z0;
        if (b32Var != null) {
            b32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = u22Var.k1;
        if (eVar == null || !(eVar instanceof zv1)) {
            o22 o22Var = u22Var.d3;
            if (o22Var != null) {
                o22Var.m0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        zv1 zv1Var = (zv1) eVar;
        if (zv1Var.q5()) {
            zv1Var.E6(editable, null);
            k5 accountInstance = zv1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = zv1Var.m6;
            fc7 fc7Var = zv1Var.G5;
            fc7 fc7Var2 = zv1Var.n4;
            fc7 fc7Var3 = zv1Var.I5;
            zfa W6 = zv1Var.W6();
            wr3 wr3Var = pia.J;
            new Thread(new lga(null, arrayList, j3, accountInstance, editable2, false, null, fc7Var3, fc7Var, fc7Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
            zv1Var.D4();
        }
    }

    @Override // u45
    public final int i() {
        return p0c.u0(p0c.X5, this.b.a);
    }

    @Override // o7
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 4:
                float f = nf6.e(262144) ? 0.85f : 0.76f;
                int u0 = p0c.u0(z ? p0c.U6 : p0c.c5, k0cVar);
                int u02 = p0c.u0(p0c.X5, k0cVar);
                return u22Var.l3 ? fp2.f(0.75f, u02, u22Var.m3) : v7e.n(f, u0, u02);
            case 5:
                if (u22Var.l3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (u22Var.l3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (u22Var.l3) {
                    if (bm.B(u22Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // t45
    public final void o(int i) {
        u22 u22Var = this.b;
        x45 x45Var = u22Var.e;
        m45 m45Var = u22Var.H4;
        if (Build.VERSION.SDK_INT < 31 || m45Var == null || !x45.f().a) {
            return;
        }
        if (q7e.a(i, 4) || q7e.a(i, 2)) {
            h55 e = x45Var.e();
            e.b(0.0f, u22Var.d.getWidth(), u22Var.d.getHeight());
            m45Var.g(e);
        }
        m45Var.c = u22Var.L4;
        m45Var.d = u22Var.d;
        m45Var.f(!(x45Var.j > 0));
        int i2 = x45Var.k;
        int i3 = x45Var.l;
        m45Var.t = i2;
        m45Var.u = i3;
        m45Var.h();
        u22Var.M4++;
        m45Var.e();
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                u22Var.F4 = true;
                u22Var.dismiss();
                break;
            default:
                u22Var.D0();
                break;
        }
    }

    @Override // tl9
    public final void a() {
    }
}
