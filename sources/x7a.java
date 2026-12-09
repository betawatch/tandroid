// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x7a extends xp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ m9a d;

    public /* synthetic */ x7a(m9a m9aVar, byte b) {
        this.c = b;
        this.d = m9aVar;
    }

    @Override // xp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        m9a m9aVar = this.d;
        switch (b) {
            case 0:
                return (m9aVar.x0.indexOfKey(i) >= 0 || m9aVar.A0.indexOfKey(i) >= 0 || i == m9aVar.f || i == m9aVar.E || i == m9aVar.n || i == m9aVar.h || i == m9aVar.w || i == m9aVar.a || i == m9aVar.y) ? m9aVar.s0.J : ((i < m9aVar.F || i >= m9aVar.G) && !m9aVar.R) ? 5 : 8;
            default:
                v8a v8aVar = m9aVar.r0;
                int d = v8aVar.d(i);
                if (d == 6) {
                    return m9aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                m9a m9aVar2 = v8aVar.s;
                if (m9aVar2.a0 == 14) {
                    ArrayList arrayList = m9aVar2.D1;
                    if (arrayList != null && i >= (i2 = v8aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > v8aVar.c && (i - r0) - 1 < m9aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
