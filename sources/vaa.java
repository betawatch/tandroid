// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vaa extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ jca d;

    public /* synthetic */ vaa(jca jcaVar, byte b) {
        this.c = b;
        this.d = jcaVar;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        jca jcaVar = this.d;
        switch (b) {
            case 0:
                return (jcaVar.x0.indexOfKey(i) >= 0 || jcaVar.A0.indexOfKey(i) >= 0 || i == jcaVar.f || i == jcaVar.E || i == jcaVar.n || i == jcaVar.h || i == jcaVar.w || i == jcaVar.a || i == jcaVar.y) ? jcaVar.s0.J : ((i < jcaVar.F || i >= jcaVar.G) && !jcaVar.R) ? 5 : 8;
            default:
                tba tbaVar = jcaVar.r0;
                int d = tbaVar.d(i);
                if (d == 6) {
                    return jcaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                jca jcaVar2 = tbaVar.s;
                if (jcaVar2.a0 == 14) {
                    ArrayList arrayList = jcaVar2.D1;
                    if (arrayList != null && i >= (i2 = tbaVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > tbaVar.c && (i - r0) - 1 < jcaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
