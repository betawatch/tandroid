// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y8a extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ naa d;

    public /* synthetic */ y8a(naa naaVar, byte b) {
        this.c = b;
        this.d = naaVar;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        naa naaVar = this.d;
        switch (b) {
            case 0:
                return (naaVar.x0.indexOfKey(i) >= 0 || naaVar.A0.indexOfKey(i) >= 0 || i == naaVar.f || i == naaVar.E || i == naaVar.n || i == naaVar.h || i == naaVar.w || i == naaVar.a || i == naaVar.y) ? naaVar.s0.J : ((i < naaVar.F || i >= naaVar.G) && !naaVar.R) ? 5 : 8;
            default:
                w9a w9aVar = naaVar.r0;
                int d = w9aVar.d(i);
                if (d == 6) {
                    return naaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                naa naaVar2 = w9aVar.s;
                if (naaVar2.a0 == 14) {
                    ArrayList arrayList = naaVar2.D1;
                    if (arrayList != null && i >= (i2 = w9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > w9aVar.c && (i - r0) - 1 < naaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
