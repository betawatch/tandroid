// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ws1 implements m12 {
    public final /* synthetic */ wu1 a;

    public ws1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override // m12
    public final void A0() {
        this.a.e0.W();
    }

    @Override // m12
    public final boolean G1() {
        return false;
    }

    @Override // m12
    public final void V(s8d s8dVar) {
        String p = iif.p(s8dVar);
        wu1 wu1Var = this.a;
        if (wu1Var.e0 == null || s8dVar == null || TextUtils.isEmpty(p)) {
            return;
        }
        wu1Var.e0.setFieldText("@" + p + " ");
        wu1Var.e0.v1();
    }

    @Override // m12
    public final boolean Z() {
        return this.a.pa();
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        l51 l51Var;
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
        fac facVar;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() == null || (l51Var = wu1Var.c2) == null) {
            return;
        }
        boolean z8 = l51Var.K0;
        z77 z77Var = l51Var.O2;
        wu1Var.M5 = z77Var;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            facVar.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || l51Var.s1.getSelectedPhotos().isEmpty())) {
            l51 l51Var2 = wu1Var.c2;
            if (l51Var2 != null) {
                l51Var2.X(i);
            }
            wu1Var.db(i);
            return;
        }
        l51 l51Var3 = wu1Var.c2;
        if (l51Var3 != null && i != 8) {
            l51Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = wu1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = wu1Var.c2.s1.getSelectedPhotosOrder();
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
                        ds6 ds6Var = (ds6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        gba gbaVar = new gba();
                        gbaVar.b = ds6Var.h;
                        boolean d = ds6Var.d();
                        gbaVar.p = d;
                        boolean z9 = ds6Var.b;
                        if (z8 && d) {
                            gbaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = ds6Var.h) == null) {
                            String str2 = ds6Var.I;
                            if (str2 != null) {
                                gbaVar.c = str2;
                            }
                        } else {
                            gbaVar.c = str;
                            if (!z8 && ds6Var.c()) {
                                gbaVar.y = ds6Var.clone();
                            }
                        }
                        gbaVar.e = ds6Var.c;
                        gbaVar.f = ds6Var.g;
                        gbaVar.g = ds6Var.e;
                        gbaVar.o = z9;
                        gbaVar.q = ds6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        gbaVar.z = ds6Var.m;
                        gbaVar.A = ds6Var.P;
                        CharSequence charSequence = ds6Var.a;
                        gbaVar.d = charSequence != null ? charSequence.toString() : null;
                        gbaVar.i = ds6Var.n;
                        gbaVar.j = ds6Var.r;
                        gbaVar.h = ds6Var.x;
                        gbaVar.k = ds6Var.s;
                        gbaVar.r = ds6Var.L;
                        gbaVar.t = hba.h(ds6Var.a);
                        gbaVar.u = ds6Var.M;
                        gbaVar.w = ds6Var.N;
                        gbaVar.x = !z7 && ds6Var.c();
                        arrayList2.add(gbaVar);
                        ds6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    wu1Var.N6(((gba) arrayList2.get(0)).d, ((gba) arrayList2.get(0)).i);
                    z5 = ((gba) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                z77 z77Var2 = wu1Var.M5;
                if (z77Var2 == null || !z77Var2.F5()) {
                    i5 = ceil;
                    i6 = i7;
                    hba.W(wu1Var.getAccountInstance(), arrayList2, wu1Var.q6, wu1Var.K5, wu1Var.q4, null, wu1Var.I5, i == 4 || z4, z, wu1Var.M5, null, z2, i2, i3, z5, null, wu1Var.h7(), j, z3, j2, wu1Var.t7(), wu1Var.D5, null, false);
                } else {
                    ha7 ha7Var = wu1Var.D5;
                    if (ha7Var == null) {
                        ha7Var = ha7.b(wu1Var.M5.k.suggested_post);
                    }
                    ha7 ha7Var2 = ha7Var;
                    l5 accountInstance = wu1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = wu1Var.q6;
                    z77 z77Var3 = wu1Var.M5;
                    int i12 = i7;
                    z77 z77Var4 = wu1Var.q4;
                    nu1 nu1Var = wu1Var.I5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    hba.W(accountInstance, arrayList, j3, z77Var3, z77Var4, null, nu1Var, z6, z, null, null, z2, i2, i3, z5, null, wu1Var.h7(), j, z3, j2, wu1Var.t7(), ha7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            wu1Var.K4();
            wu1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = wu1Var.l4;
            if (i13 == -1) {
                wu1Var.l4 = i4;
                i13 = i4;
            }
            wu1Var.l4 = hashMap.size() + i13;
            wu1Var.Hd(true);
        }
    }

    @Override // m12
    public final void x(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override // m12
    public final void n0() {
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
