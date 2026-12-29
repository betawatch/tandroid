// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class va3 extends t71 {
    public final /* synthetic */ wa3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va3(wa3 wa3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = wa3Var;
    }

    @Override // t71
    public final int b() {
        return ex7.s3;
    }

    @Override // t71
    public final void c(int i, boolean z) {
        int i2;
        ya3 ya3Var = (ya3) this.i0.e;
        if (!z) {
            ya3Var.u1();
            return;
        }
        if (i < 0 || i >= ya3Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            xa3[] xa3VarArr = ya3Var.r3;
            i2 = -1;
            if (i3 >= xa3VarArr.length) {
                i3 = -1;
                break;
            } else if (xa3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < ya3Var.n3.size()) {
                ta3 ta3Var = (ta3) ya3Var.n3.get(i4);
                if (ta3Var != null && ta3Var.a == 2 && ta3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            ya3Var.l1(new xf(i2, (byte) 3), 0, true);
        } else {
            ya3Var.u1();
        }
    }

    @Override // t71
    public final int d() {
        return 10;
    }
}
