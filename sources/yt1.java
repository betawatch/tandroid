// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        db7 db7Var = o51Var.L2;
        gw1Var.H5 = db7Var;
        if (db7Var != null && (message = db7Var.k) != null) {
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
                        wu6 wu6Var = (wu6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        sga sgaVar = new sga();
                        sgaVar.b = wu6Var.h;
                        boolean d = wu6Var.d();
                        sgaVar.p = d;
                        boolean z9 = wu6Var.b;
                        if (z8 && d) {
                            sgaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = wu6Var.h) == null) {
                            String str2 = wu6Var.I;
                            if (str2 != null) {
                                sgaVar.c = str2;
                            }
                        } else {
                            sgaVar.c = str;
                            if (!z8 && wu6Var.c()) {
                                sgaVar.y = wu6Var.clone();
                            }
                        }
                        sgaVar.e = wu6Var.c;
                        sgaVar.f = wu6Var.g;
                        sgaVar.g = wu6Var.e;
                        sgaVar.o = z9;
                        sgaVar.q = wu6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        sgaVar.z = wu6Var.m;
                        sgaVar.A = wu6Var.P;
                        CharSequence charSequence = wu6Var.a;
                        sgaVar.d = charSequence != null ? charSequence.toString() : null;
                        sgaVar.i = wu6Var.n;
                        sgaVar.j = wu6Var.r;
                        sgaVar.h = wu6Var.x;
                        sgaVar.k = wu6Var.s;
                        sgaVar.r = wu6Var.L;
                        sgaVar.t = tga.h(wu6Var.a);
                        sgaVar.u = wu6Var.M;
                        sgaVar.w = wu6Var.N;
                        sgaVar.x = !z7 && wu6Var.c();
                        arrayList2.add(sgaVar);
                        wu6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    gw1Var.E6(((sga) arrayList2.get(0)).d, ((sga) arrayList2.get(0)).i);
                    z5 = ((sga) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                db7 db7Var2 = gw1Var.H5;
                if (db7Var2 == null || !db7Var2.t5()) {
                    i5 = ceil;
                    i6 = i7;
                    tga.W(gw1Var.getAccountInstance(), arrayList2, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, gw1Var.D5, i == 4 || z4, z, gw1Var.H5, null, z2, i2, i3, z5, null, gw1Var.W6(), j, z3, j2, gw1Var.i7(), gw1Var.y5, null, false);
                } else {
                    sd7 sd7Var = gw1Var.y5;
                    if (sd7Var == null) {
                        sd7Var = sd7.b(gw1Var.H5.k.suggested_post);
                    }
                    sd7 sd7Var2 = sd7Var;
                    k5 accountInstance = gw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = gw1Var.l6;
                    db7 db7Var3 = gw1Var.H5;
                    int i12 = i7;
                    db7 db7Var4 = gw1Var.m4;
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
                    tga.W(accountInstance, arrayList, j3, db7Var3, db7Var4, null, vv1Var, z6, z, null, null, z2, i2, i3, z5, null, gw1Var.W6(), j, z3, j2, gw1Var.i7(), sd7Var2, null, false);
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
        String p = wlc.p(user);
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
