// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yt1 implements v22 {
    public final /* synthetic */ hw1 a;

    public yt1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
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
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() == null || (o51Var = hw1Var.Y1) == null) {
            return;
        }
        boolean z8 = o51Var.H0;
        ca7 ca7Var = o51Var.L2;
        hw1Var.H5 = ca7Var;
        if (ca7Var != null && (message = ca7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || o51Var.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var2 = hw1Var.Y1;
            if (o51Var2 != null) {
                o51Var2.Y(i);
            }
            hw1Var.Ta(i);
            return;
        }
        o51 o51Var3 = hw1Var.Y1;
        if (o51Var3 != null && i != 8) {
            o51Var3.W(true);
        }
        HashMap<Object, Object> selectedPhotos = hw1Var.Y1.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = hw1Var.Y1.p1.getSelectedPhotosOrder();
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
                        vt6 vt6Var = (vt6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        hfa hfaVar = new hfa();
                        hfaVar.b = vt6Var.h;
                        boolean d = vt6Var.d();
                        hfaVar.p = d;
                        boolean z9 = vt6Var.b;
                        if (z8 && d) {
                            hfaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = vt6Var.h) == null) {
                            String str2 = vt6Var.I;
                            if (str2 != null) {
                                hfaVar.c = str2;
                            }
                        } else {
                            hfaVar.c = str;
                            if (!z8 && vt6Var.c()) {
                                hfaVar.y = vt6Var.clone();
                            }
                        }
                        hfaVar.e = vt6Var.c;
                        hfaVar.f = vt6Var.g;
                        hfaVar.g = vt6Var.e;
                        hfaVar.o = z9;
                        hfaVar.q = vt6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        hfaVar.z = vt6Var.m;
                        hfaVar.A = vt6Var.P;
                        CharSequence charSequence = vt6Var.a;
                        hfaVar.d = charSequence != null ? charSequence.toString() : null;
                        hfaVar.i = vt6Var.n;
                        hfaVar.j = vt6Var.r;
                        hfaVar.h = vt6Var.x;
                        hfaVar.k = vt6Var.s;
                        hfaVar.r = vt6Var.L;
                        hfaVar.t = ifa.h(vt6Var.a);
                        hfaVar.u = vt6Var.M;
                        hfaVar.w = vt6Var.N;
                        hfaVar.x = !z7 && vt6Var.c();
                        arrayList2.add(hfaVar);
                        vt6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    hw1Var.G6(((hfa) arrayList2.get(0)).d, ((hfa) arrayList2.get(0)).i);
                    z5 = ((hfa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                ca7 ca7Var2 = hw1Var.H5;
                if (ca7Var2 == null || !ca7Var2.r5()) {
                    i5 = ceil;
                    i6 = i7;
                    ifa.W(hw1Var.getAccountInstance(), arrayList2, hw1Var.l6, hw1Var.F5, hw1Var.m4, null, hw1Var.D5, i == 4 || z4, z, hw1Var.H5, null, z2, i2, i3, z5, null, hw1Var.Y6(), j, z3, j2, hw1Var.k7(), hw1Var.y5, null, false);
                } else {
                    pc7 pc7Var = hw1Var.y5;
                    if (pc7Var == null) {
                        pc7Var = pc7.b(hw1Var.H5.k.suggested_post);
                    }
                    pc7 pc7Var2 = pc7Var;
                    k5 accountInstance = hw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = hw1Var.l6;
                    ca7 ca7Var3 = hw1Var.H5;
                    int i12 = i7;
                    ca7 ca7Var4 = hw1Var.m4;
                    wv1 wv1Var = hw1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    ifa.W(accountInstance, arrayList, j3, ca7Var3, ca7Var4, null, wv1Var, z6, z, null, null, z2, i2, i3, z5, null, hw1Var.Y6(), j, z3, j2, hw1Var.k7(), pc7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            hw1Var.F4();
            hw1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = hw1Var.h4;
            if (i13 == -1) {
                hw1Var.h4 = i4;
                i13 = i4;
            }
            hw1Var.h4 = hashMap.size() + i13;
            hw1Var.pd(true);
        }
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    @Override // v22
    public final void h0() {
        this.a.a0.V();
    }

    @Override // v22
    public final void m(p1 p1Var) {
        this.a.A6(p1Var);
    }

    @Override // v22
    public final boolean w() {
        return this.a.fa();
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
        String p = rjc.p(user);
        hw1 hw1Var = this.a;
        if (hw1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        hw1Var.a0.setFieldText("@" + p + " ");
        hw1Var.a0.n1();
    }

    @Override // v22
    public final void a0() {
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
