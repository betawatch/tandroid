// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ya3 extends d71 {
    public final /* synthetic */ za3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya3(za3 za3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = za3Var;
    }

    @Override // d71
    public final int b() {
        return yt7.s3;
    }

    @Override // d71
    public final void c(int i, boolean z) {
        int i2;
        bb3 bb3Var = (bb3) this.f0.e;
        if (!z) {
            bb3Var.t1();
            return;
        }
        if (i < 0 || i >= bb3Var.p3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            ab3[] ab3VarArr = bb3Var.p3;
            i2 = -1;
            if (i3 >= ab3VarArr.length) {
                i3 = -1;
                break;
            } else if (ab3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < bb3Var.l3.size()) {
                wa3 wa3Var = (wa3) bb3Var.l3.get(i4);
                if (wa3Var != null && wa3Var.a == 2 && wa3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            bb3Var.k1(new me(i2, (byte) 2), 0, true);
        } else {
            bb3Var.t1();
        }
    }

    @Override // d71
    public final int d() {
        return 10;
    }
}
