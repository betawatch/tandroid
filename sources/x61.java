// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x61 extends a61 {
    public final /* synthetic */ y61 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(y61 y61Var, Context context) {
        super(context, 11, a61.a0, 0, a61.b0);
        this.f0 = y61Var;
    }

    @Override // a61
    public final void c(int i, boolean z) {
        a71 a71Var = (a71) this.f0.f;
        if (!z) {
            a71Var.b.p1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < a71Var.g0.size()) {
                w61 w61Var = (w61) a71Var.g0.get(i3);
                if (w61Var != null && w61Var.a == 11 && w61Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            a71Var.b.i1(new yd(i2, (byte) 2), 0, true);
        } else {
            a71Var.b.p1();
        }
    }
}
