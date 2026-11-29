// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w71 extends z61 {
    public final /* synthetic */ x71 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(x71 x71Var, Context context) {
        super(context, 11, z61.a0, 0, z61.b0);
        this.f0 = x71Var;
    }

    @Override // z61
    public final void c(int i, boolean z) {
        z71 z71Var = (z71) this.f0.f;
        if (!z) {
            z71Var.b.o1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < z71Var.g0.size()) {
                v71 v71Var = (v71) z71Var.g0.get(i3);
                if (v71Var != null && v71Var.a == 11 && v71Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            z71Var.b.h1(new ye(i2, (byte) 2), 0, true);
        } else {
            z71Var.b.o1();
        }
    }
}
