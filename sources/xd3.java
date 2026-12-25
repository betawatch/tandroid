// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xd3 extends a91 {
    public final /* synthetic */ yd3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd3(yd3 yd3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = yd3Var;
    }

    @Override // a91
    public final int b() {
        return v28.s3;
    }

    @Override // a91
    public final void c(int i, boolean z) {
        int i2;
        ae3 ae3Var = (ae3) this.i0.e;
        if (!z) {
            ae3Var.u1();
            return;
        }
        if (i < 0 || i >= ae3Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            zd3[] zd3VarArr = ae3Var.r3;
            i2 = -1;
            if (i3 >= zd3VarArr.length) {
                i3 = -1;
                break;
            } else if (zd3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < ae3Var.n3.size()) {
                vd3 vd3Var = (vd3) ae3Var.n3.get(i4);
                if (vd3Var != null && vd3Var.a == 2 && vd3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            ae3Var.l1(new vf(i2, (byte) 3), 0, true);
        } else {
            ae3Var.u1();
        }
    }

    @Override // a91
    public final int d() {
        return 10;
    }
}
