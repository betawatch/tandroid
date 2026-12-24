// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxc b;

    public /* synthetic */ vwc(bxc bxcVar, byte b) {
        this.a = b;
        this.b = bxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxc bxcVar = this.b;
        switch (b) {
            case 0:
                bxcVar.Y0(true);
                break;
            case 1:
                bxcVar.X1.setVisibility(8);
                break;
            case 2:
                bxcVar.U0();
                bxcVar.c1(true, false);
                break;
            case 3:
                hw7 hw7Var = bxcVar.T1;
                hw7Var.b.s(xo6.M0(2131745395, null), true);
                break;
            case 4:
                hw7 hw7Var2 = bxcVar.T1;
                hw7Var2.b.s(xo6.M0(2131749336, null), true);
                break;
            case 5:
                bxcVar.U0();
                bxcVar.c1(true, false);
                break;
            case 6:
                bxcVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = bxcVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(x57.e0(bxcVar.a).m1);
                    bxcVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                bxcVar.U0();
                bxcVar.c1(true, false);
                break;
            case 9:
                bxcVar.b1(true, true);
                break;
            case 10:
                bxcVar.dismiss();
                break;
            default:
                bxcVar.U0();
                bxcVar.c1(true, false);
                break;
        }
    }
}
