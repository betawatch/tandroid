// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z5a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ wn3(z5a z5aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = z5aVar;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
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
                z5a z5aVar = this.b;
                z5aVar.f = null;
                byte b2 = z5aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        wl7.a0(z5aVar.t0).a.b(new wn3(z5aVar, lowerCase, i, str, (byte) 2));
                        if (z5aVar.i0 == 15) {
                            wn3 wn3Var = new wn3(z5aVar, i, str, str2);
                            z5aVar.h = wn3Var;
                            bm.f3(wn3Var);
                            break;
                        } else {
                            z5aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        z5aVar.e0 = 0;
                        bm.f3(new xd7((Object) z5aVar, z5aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (z5aVar.i0 == 15) {
                }
            case 1:
                z5a z5aVar2 = this.b;
                byte b3 = z5aVar2.W;
                int i4 = z5aVar2.i0;
                z5aVar2.h = null;
                int i5 = z5aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || z5aVar2.V.a() != 0) {
                        i2 = i6;
                        z5aVar2.E0 -= 2;
                    } else {
                        eo3 eo3Var = z5aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        wl3 wl3Var = z5aVar2.V;
                        eo3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, wl3Var != null ? wl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        z5aVar2.W(str2);
                        z5aVar2.V(i2, str2);
                        z5aVar2.U(i2, str2);
                        break;
                    } else {
                        z5aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                z5a z5aVar3 = this.b;
                z5aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                wl7 a0 = wl7.a0(z5aVar3.t0);
                int i7 = z5aVar3.i0;
                ArrayList arrayList4 = z5aVar3.r0;
                String str4 = this.d;
                a0.O0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                bm.f3(new xd7((Object) z5aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                pl4.I1(str4, z5aVar3.z0);
                z5aVar3.A0 = false;
                if (str4.length() >= 3 && (fi6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    z5aVar3.A0 = true;
                }
                bm.f3(new xf3(z5aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ wn3(z5a z5aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = z5aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
