// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xt1 implements v22 {
    public final /* synthetic */ gw1 a;

    public xt1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j51 j51Var;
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
        if (gw1Var.getParentActivity() == null || (j51Var = gw1Var.Y1) == null) {
            return;
        }
        boolean z8 = j51Var.H0;
        k97 k97Var = j51Var.L2;
        gw1Var.H5 = k97Var;
        if (k97Var != null && (message = k97Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || j51Var.p1.getSelectedPhotos().isEmpty())) {
            j51 j51Var2 = gw1Var.Y1;
            if (j51Var2 != null) {
                j51Var2.Y(i);
            }
            gw1Var.Sa(i);
            return;
        }
        j51 j51Var3 = gw1Var.Y1;
        if (j51Var3 != null && i != 8) {
            j51Var3.W(true);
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
                        ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        uea ueaVar = new uea();
                        ueaVar.b = ct6Var.h;
                        boolean d = ct6Var.d();
                        ueaVar.p = d;
                        boolean z9 = ct6Var.b;
                        if (z8 && d) {
                            ueaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = ct6Var.h) == null) {
                            String str2 = ct6Var.I;
                            if (str2 != null) {
                                ueaVar.c = str2;
                            }
                        } else {
                            ueaVar.c = str;
                            if (!z8 && ct6Var.c()) {
                                ueaVar.y = ct6Var.clone();
                            }
                        }
                        ueaVar.e = ct6Var.c;
                        ueaVar.f = ct6Var.g;
                        ueaVar.g = ct6Var.e;
                        ueaVar.o = z9;
                        ueaVar.q = ct6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        ueaVar.z = ct6Var.m;
                        ueaVar.A = ct6Var.P;
                        CharSequence charSequence = ct6Var.a;
                        ueaVar.d = charSequence != null ? charSequence.toString() : null;
                        ueaVar.i = ct6Var.n;
                        ueaVar.j = ct6Var.r;
                        ueaVar.h = ct6Var.x;
                        ueaVar.k = ct6Var.s;
                        ueaVar.r = ct6Var.L;
                        ueaVar.t = vea.h(ct6Var.a);
                        ueaVar.u = ct6Var.M;
                        ueaVar.w = ct6Var.N;
                        ueaVar.x = !z7 && ct6Var.c();
                        arrayList2.add(ueaVar);
                        ct6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    gw1Var.F6(((uea) arrayList2.get(0)).d, ((uea) arrayList2.get(0)).i);
                    z5 = ((uea) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                k97 k97Var2 = gw1Var.H5;
                if (k97Var2 == null || !k97Var2.q5()) {
                    i5 = ceil;
                    i6 = i7;
                    vea.W(gw1Var.getAccountInstance(), arrayList2, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, gw1Var.D5, i == 4 || z4, z, gw1Var.H5, null, z2, i2, i3, z5, null, gw1Var.X6(), j, z3, j2, gw1Var.j7(), gw1Var.y5, null, false);
                } else {
                    wb7 wb7Var = gw1Var.y5;
                    if (wb7Var == null) {
                        wb7Var = wb7.b(gw1Var.H5.k.suggested_post);
                    }
                    wb7 wb7Var2 = wb7Var;
                    k5 accountInstance = gw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = gw1Var.l6;
                    k97 k97Var3 = gw1Var.H5;
                    int i12 = i7;
                    k97 k97Var4 = gw1Var.m4;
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
                    vea.W(accountInstance, arrayList, j3, k97Var3, k97Var4, null, vv1Var, z6, z, null, null, z2, i2, i3, z5, null, gw1Var.X6(), j, z3, j2, gw1Var.j7(), wb7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            gw1Var.E4();
            gw1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = gw1Var.h4;
            if (i13 == -1) {
                gw1Var.h4 = i4;
                i13 = i4;
            }
            gw1Var.h4 = hashMap.size() + i13;
            gw1Var.od(true);
        }
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // v22
    public final void e0() {
        this.a.a0.V();
    }

    @Override // v22
    public final void n(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override // v22
    public final boolean x() {
        return this.a.ea();
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
        String p = ijc.p(user);
        gw1 gw1Var = this.a;
        if (gw1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        gw1Var.a0.setFieldText("@" + p + " ");
        gw1Var.a0.n1();
    }

    @Override // v22
    public final void Q() {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
