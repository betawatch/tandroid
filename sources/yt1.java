// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yt1 implements v22 {
    public final /* synthetic */ gw1 a;

    public yt1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        this.a.y6(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var;
        HashMap<Object, Object> hashMap;
        int i4;
        boolean z5;
        int i5;
        int i6;
        ArrayList arrayList;
        boolean z6;
        HashMap<Object, Object> hashMap2;
        boolean z7;
        String str;
        TLRPC.Message message;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() == null || (o51Var = gw1Var.Y1) == null) {
            return;
        }
        boolean z8 = o51Var.H0;
        bb7 bb7Var = o51Var.L2;
        gw1Var.H5 = bb7Var;
        if (bb7Var != null && (message = bb7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || o51Var.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var2 = gw1Var.Y1;
            if (o51Var2 != null) {
                o51Var2.Y(i);
            }
            gw1Var.Pa(i);
            return;
        }
        o51 o51Var3 = gw1Var.Y1;
        if (o51Var3 != null && i != 8) {
            o51Var3.W(true);
        }
        HashMap<Object, Object> selectedPhotos = gw1Var.Y1.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = gw1Var.Y1.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            hashMap = selectedPhotos;
            i4 = 0;
        } else {
            int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
            int i7 = 0;
            while (i7 < ceil) {
                int i8 = i7 * 10;
                int min = Math.min(10, selectedPhotos.size() - i8);
                ArrayList arrayList2 = new ArrayList();
                int i9 = 0;
                while (i9 < min) {
                    int i10 = i8 + i9;
                    if (i10 >= selectedPhotosOrder.size()) {
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                    } else {
                        uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        qga qgaVar = new qga();
                        qgaVar.b = uu6Var.h;
                        boolean d = uu6Var.d();
                        qgaVar.p = d;
                        boolean z9 = uu6Var.b;
                        if (z8 && d) {
                            qgaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = uu6Var.h) == null) {
                            String str2 = uu6Var.I;
                            if (str2 != null) {
                                qgaVar.c = str2;
                            }
                        } else {
                            qgaVar.c = str;
                            if (!z8 && uu6Var.c()) {
                                qgaVar.y = uu6Var.clone();
                            }
                        }
                        qgaVar.e = uu6Var.c;
                        qgaVar.f = uu6Var.g;
                        qgaVar.g = uu6Var.e;
                        qgaVar.o = z9;
                        qgaVar.q = uu6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        qgaVar.z = uu6Var.m;
                        qgaVar.A = uu6Var.P;
                        CharSequence charSequence = uu6Var.a;
                        qgaVar.d = charSequence != null ? charSequence.toString() : null;
                        qgaVar.i = uu6Var.n;
                        qgaVar.j = uu6Var.r;
                        qgaVar.h = uu6Var.x;
                        qgaVar.k = uu6Var.s;
                        qgaVar.r = uu6Var.L;
                        qgaVar.t = rga.h(uu6Var.a);
                        qgaVar.u = uu6Var.M;
                        qgaVar.w = uu6Var.N;
                        qgaVar.x = !z7 && uu6Var.c();
                        arrayList2.add(qgaVar);
                        uu6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    gw1Var.E6(((qga) arrayList2.get(0)).d, ((qga) arrayList2.get(0)).i);
                    z5 = ((qga) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                bb7 bb7Var2 = gw1Var.H5;
                if (bb7Var2 == null || !bb7Var2.t5()) {
                    i5 = ceil;
                    i6 = i7;
                    rga.W(gw1Var.getAccountInstance(), arrayList2, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, gw1Var.D5, i == 4 || z4, z, gw1Var.H5, null, z2, i2, i3, z5, null, gw1Var.W6(), j, z3, j2, gw1Var.i7(), gw1Var.y5, null, false);
                } else {
                    qd7 qd7Var = gw1Var.y5;
                    if (qd7Var == null) {
                        qd7Var = qd7.b(gw1Var.H5.k.suggested_post);
                    }
                    qd7 qd7Var2 = qd7Var;
                    k5 accountInstance = gw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = gw1Var.l6;
                    bb7 bb7Var3 = gw1Var.H5;
                    int i12 = i7;
                    bb7 bb7Var4 = gw1Var.m4;
                    vv1 vv1Var = gw1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    rga.W(accountInstance, arrayList, j3, bb7Var3, bb7Var4, null, vv1Var, z6, z, null, null, z2, i2, i3, z5, null, gw1Var.W6(), j, z3, j2, gw1Var.i7(), qd7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            gw1Var.D4();
            gw1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = gw1Var.h4;
            if (i13 == -1) {
                gw1Var.h4 = i4;
                i13 = i4;
            }
            gw1Var.h4 = hashMap.size() + i13;
            gw1Var.nd(true);
        }
    }

    @Override // v22
    public final void M0() {
        this.a.a0.V();
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return this.a.ba();
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
        String p = tlc.p(user);
        gw1 gw1Var = this.a;
        if (gw1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        gw1Var.a0.setFieldText("@" + p + " ");
        gw1Var.a0.n1();
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
