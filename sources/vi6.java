// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm6 b;

    public /* synthetic */ vi6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                dm6Var.d0 = false;
                break;
            case 1:
                dm6Var.y0 = false;
                dm6Var.N1(true, true);
                break;
            default:
                if (dm6Var.getParentActivity() != null && !dm6Var.getParentActivity().isFinishing() && dm6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                    String M0 = ag6.M0(2131745742, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131745621, null);
                    alertDialog$Builder.j(ag6.M0(2131747505, null), new xi6(dm6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
