// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb6 b;

    public /* synthetic */ ya6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                if (!zb6Var.x0) {
                    zb6Var.y0(0);
                    break;
                } else {
                    zb6Var.n0(null, true);
                    break;
                }
            case 1:
                int i = zb6Var.K0;
                zb6Var.y0(1);
                zb6Var.postDelayed(new cb6(zb6Var, b3), 350L);
                nb6 nb6Var = new nb6(zb6Var, zb6Var.getContext(), zb6Var.v1);
                zb6Var.F1 = nb6Var;
                nb6Var.x1 = new fb6(zb6Var);
                nb6Var.F0(new c52(zb6Var, (byte) 4));
                nb6Var.setOnDismissListener(new hb6(zb6Var, nb6Var, i, b2));
                nb6Var.show();
                zb6Var.k0(true);
                break;
            case 2:
                zb6Var.a0();
                o8 o8Var = zb6Var.w1;
                if (o8Var != null && o8Var.isShowing()) {
                    zb6Var.w1.d(true);
                    break;
                }
                break;
            case 3:
                zb6Var.h0();
                break;
            default:
                zb6Var.y0(2);
                if (!(zb6Var.w0 instanceof d6c)) {
                    zb6Var.Z(true);
                    break;
                }
                break;
        }
    }
}
