// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zf8 implements me9 {
    public final /* synthetic */ tg8 a;

    public zf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override // me9
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        s28 s28Var = new s28(this, af9Var, view, (byte) 12);
        if (z) {
            s28Var.run();
        } else {
            this.a.X(s28Var);
        }
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        ((cmb) this.a.u1).b(false);
        return false;
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    @Override // me9
    public final void b0() {
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
