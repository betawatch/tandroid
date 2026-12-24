// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ wn3(mo3 mo3Var, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = mo3Var;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0150  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        String str;
        int i2;
        byte b = this.a;
        String str2 = this.e;
        switch (b) {
            case 0:
                mo3 mo3Var = this.b;
                mo3Var.f = null;
                byte b2 = mo3Var.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        en7.a0(mo3Var.t0).a.b(new wn3(mo3Var, lowerCase, i, str, (byte) 2));
                        if (mo3Var.i0 == 15) {
                            wn3 wn3Var = new wn3(mo3Var, i, str, str2);
                            mo3Var.h = wn3Var;
                            bm.g3(wn3Var);
                            break;
                        } else {
                            mo3Var.E0 -= 2;
                            break;
                        }
                    } else {
                        mo3Var.e0 = 0;
                        bm.g3(new ef7((Object) mo3Var, mo3Var.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (mo3Var.i0 == 15) {
                }
            case 1:
                mo3 mo3Var2 = this.b;
                byte b3 = mo3Var2.W;
                int i4 = mo3Var2.i0;
                mo3Var2.h = null;
                int i5 = mo3Var2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || mo3Var2.V.a() != 0) {
                        i2 = i6;
                        mo3Var2.E0 -= 2;
                    } else {
                        fo3 fo3Var = mo3Var2.k0;
                        long j = 0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        wl3 wl3Var = mo3Var2.V;
                        if (wl3Var != null) {
                            j = wl3Var.a();
                        }
                        fo3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, j, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        mo3Var2.W(str2);
                        mo3Var2.V(i2, str2);
                        mo3Var2.U(i2, str2);
                        break;
                    } else {
                        mo3Var2.E0--;
                        break;
                    }
                }
                break;
            default:
                mo3 mo3Var3 = this.b;
                mo3Var3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                en7 a0 = en7.a0(mo3Var3.t0);
                int i7 = mo3Var3.i0;
                ArrayList arrayList4 = mo3Var3.r0;
                String str4 = this.d;
                a0.P0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                bm.g3(new ef7((Object) mo3Var3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                ol4.J1(str4, mo3Var3.z0);
                mo3Var3.A0 = false;
                if (str4.length() >= 3 && (wi6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    mo3Var3.A0 = true;
                }
                bm.g3(new co3(mo3Var3, (byte) 0));
                break;
        }
    }

    public /* synthetic */ wn3(mo3 mo3Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = mo3Var;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
