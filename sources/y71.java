// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y71 extends b71 {
    public final /* synthetic */ z71 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y71(z71 z71Var, Context context) {
        super(context, 11, b71.d0, 0, b71.e0);
        this.i0 = z71Var;
    }

    @Override // b71
    public final void c(int i, boolean z) {
        b81 b81Var = (b81) this.i0.f;
        if (!z) {
            b81Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < b81Var.j0.size()) {
                w71 w71Var = (w71) b81Var.j0.get(i3);
                if (w71Var != null && w71Var.a == 11 && w71Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            b81Var.b.l1(new zf(i2, (byte) 3), 0, true);
        } else {
            b81Var.b.u1();
        }
    }
}
