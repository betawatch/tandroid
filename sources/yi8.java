// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi8 implements v68, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj8 b;

    public /* synthetic */ yi8(xj8 xj8Var, byte b) {
        this.a = b;
        this.b = xj8Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        xj8 xj8Var = this.b;
        xj8Var.f0 = J0;
        gj8 gj8Var = xj8Var.h.b;
        int i = J0.a;
        int paddingTop = gj8Var.getPaddingTop();
        r26 r26Var = xj8Var.f0;
        gj8Var.setPadding(i, paddingTop, r26Var.c, an.M(72.0f) + r26Var.d);
        gj8 gj8Var2 = xj8Var.n.b;
        int i2 = xj8Var.f0.a;
        int paddingTop2 = gj8Var2.getPaddingTop();
        r26 r26Var2 = xj8Var.f0;
        gj8Var2.setPadding(i2, paddingTop2, r26Var2.c, an.M(72.0f) + r26Var2.d);
        FrameLayout frameLayout = xj8Var.T;
        r26 r26Var3 = xj8Var.f0;
        frameLayout.setPadding(r26Var3.a, 0, r26Var3.c, r26Var3.d);
        return h8f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        xj8 xj8Var = this.b;
        switch (b) {
            case 1:
                xj8Var.finishFragment();
                break;
            default:
                xj8Var.J0();
                break;
        }
    }
}
