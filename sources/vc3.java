// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vc3 extends c81 {
    public final /* synthetic */ wc3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(wc3 wc3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = wc3Var;
    }

    @Override // c81
    public final int b() {
        return v18.s3;
    }

    @Override // c81
    public final void c(int i, boolean z) {
        int i2;
        yc3 yc3Var = (yc3) this.i0.e;
        if (!z) {
            yc3Var.t1();
            return;
        }
        if (i < 0 || i >= yc3Var.s3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            xc3[] xc3VarArr = yc3Var.s3;
            i2 = -1;
            if (i3 >= xc3VarArr.length) {
                i3 = -1;
                break;
            } else if (xc3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < yc3Var.o3.size()) {
                tc3 tc3Var = (tc3) yc3Var.o3.get(i4);
                if (tc3Var != null && tc3Var.a == 2 && tc3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            yc3Var.k1(new ue(i2, (byte) 2), 0, true);
        } else {
            yc3Var.t1();
        }
    }

    @Override // c81
    public final int d() {
        return 10;
    }
}
