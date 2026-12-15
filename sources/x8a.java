// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x8a extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ maa d;

    public /* synthetic */ x8a(maa maaVar, byte b) {
        this.c = b;
        this.d = maaVar;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        byte b = this.c;
        maa maaVar = this.d;
        switch (b) {
            case 0:
                return (maaVar.x0.indexOfKey(i) >= 0 || maaVar.A0.indexOfKey(i) >= 0 || i == maaVar.f || i == maaVar.E || i == maaVar.n || i == maaVar.h || i == maaVar.w || i == maaVar.a || i == maaVar.y) ? maaVar.s0.J : ((i < maaVar.F || i >= maaVar.G) && !maaVar.R) ? 5 : 8;
            default:
                v9a v9aVar = maaVar.r0;
                int d = v9aVar.d(i);
                if (d == 6) {
                    return maaVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                maa maaVar2 = v9aVar.s;
                if (maaVar2.a0 == 14) {
                    ArrayList arrayList = maaVar2.D1;
                    if (arrayList != null && i >= (i2 = v9aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    if (i > v9aVar.c && (i - r0) - 1 < maaVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}
