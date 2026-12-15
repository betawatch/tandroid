// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dmc b;

    public /* synthetic */ xlc(dmc dmcVar, byte b) {
        this.a = b;
        this.b = dmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dmc dmcVar = this.b;
        switch (b) {
            case 0:
                dmcVar.X0(true);
                break;
            case 1:
                dmcVar.U1.setVisibility(8);
                break;
            case 2:
                dmcVar.T0();
                dmcVar.b1(true, false);
                break;
            case 3:
                ap7 ap7Var = dmcVar.Q1;
                ap7Var.b.s(ki6.M0(2131745476, null), true);
                break;
            case 4:
                ap7 ap7Var2 = dmcVar.Q1;
                ap7Var2.b.s(ki6.M0(2131749406, null), true);
                break;
            case 5:
                dmcVar.T0();
                dmcVar.b1(true, false);
                break;
            case 6:
                dmcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = dmcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(sy6.d0(dmcVar.a).j1);
                    dmcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                dmcVar.T0();
                dmcVar.b1(true, false);
                break;
            case 9:
                dmcVar.a1(true, true);
                break;
            case 10:
                dmcVar.dismiss();
                break;
            default:
                dmcVar.T0();
                dmcVar.b1(true, false);
                break;
        }
    }
}
