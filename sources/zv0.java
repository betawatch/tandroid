// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zv0 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw0 b;

    public /* synthetic */ zv0(xw0 xw0Var, byte b) {
        this.a = b;
        this.b = xw0Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        xw0 xw0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                pw0 pw0Var = xw0Var.E;
                if (pw0Var != null) {
                    if (!bool.booleanValue()) {
                        pw0Var.Q = System.currentTimeMillis();
                        pw0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        pw0Var.Q = System.currentTimeMillis();
                        pw0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                hl.d3(new z20(xw0Var, (TLRPC.UserFull) obj, (byte) 20));
                break;
        }
    }
}
