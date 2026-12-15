// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f6a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ wn3(f6a f6aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = f6aVar;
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
                f6a f6aVar = this.b;
                f6aVar.f = null;
                byte b2 = f6aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        cm7.a0(f6aVar.t0).a.b(new wn3(f6aVar, lowerCase, i, str, (byte) 2));
                        if (f6aVar.i0 == 15) {
                            wn3 wn3Var = new wn3(f6aVar, i, str, str2);
                            f6aVar.h = wn3Var;
                            bm.f3(wn3Var);
                            break;
                        } else {
                            f6aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        f6aVar.e0 = 0;
                        bm.f3(new de7((Object) f6aVar, f6aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (f6aVar.i0 == 15) {
                }
            case 1:
                f6a f6aVar2 = this.b;
                byte b3 = f6aVar2.W;
                int i4 = f6aVar2.i0;
                f6aVar2.h = null;
                int i5 = f6aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || f6aVar2.V.a() != 0) {
                        i2 = i6;
                        f6aVar2.E0 -= 2;
                    } else {
                        eo3 eo3Var = f6aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        xl3 xl3Var = f6aVar2.V;
                        eo3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, xl3Var != null ? xl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        f6aVar2.W(str2);
                        f6aVar2.V(i2, str2);
                        f6aVar2.U(i2, str2);
                        break;
                    } else {
                        f6aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                f6a f6aVar3 = this.b;
                f6aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                cm7 a0 = cm7.a0(f6aVar3.t0);
                int i7 = f6aVar3.i0;
                ArrayList arrayList4 = f6aVar3.r0;
                String str4 = this.d;
                a0.P0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                bm.f3(new de7((Object) f6aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                sl4.I1(str4, f6aVar3.z0);
                f6aVar3.A0 = false;
                if (str4.length() >= 3 && (ki6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    f6aVar3.A0 = true;
                }
                bm.f3(new xf3(f6aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ wn3(f6a f6aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = f6aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
