// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zd3 extends c91 {
    public final /* synthetic */ ae3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd3(ae3 ae3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = ae3Var;
    }

    @Override // c91
    public final int b() {
        return j38.s3;
    }

    @Override // c91
    public final void c(int i, boolean z) {
        int i2;
        ce3 ce3Var = (ce3) this.i0.e;
        if (!z) {
            ce3Var.u1();
            return;
        }
        if (i < 0 || i >= ce3Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            be3[] be3VarArr = ce3Var.r3;
            i2 = -1;
            if (i3 >= be3VarArr.length) {
                i3 = -1;
                break;
            } else if (be3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < ce3Var.n3.size()) {
                xd3 xd3Var = (xd3) ce3Var.n3.get(i4);
                if (xd3Var != null && xd3Var.a == 2 && xd3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            ce3Var.l1(new vf(i2, (byte) 3), 0, true);
        } else {
            ce3Var.u1();
        }
    }

    @Override // c91
    public final int d() {
        return 10;
    }
}
