// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh4 implements ud, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi4 b;

    public /* synthetic */ vh4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        yi4 yi4Var = this.b;
        oi4 oi4Var = (oi4) yi4Var.Q.get(i);
        if (oi4Var == null || !(view instanceof ajc)) {
            return false;
        }
        ajc ajcVar = (ajc) view;
        yi4Var.C0(oi4Var, ajcVar.getName(), ajcVar.getCurrentObject(), oi4Var.g);
        return true;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                yi4Var.x0();
                break;
            case 1:
            default:
                yi4Var.finishFragment();
                break;
            case 2:
                ce ceVar2 = null;
                if (yi4Var.getParentActivity() != null) {
                    ce ceVar3 = new ce(3, null, yi4Var.getParentActivity());
                    ceVar3.j0 = false;
                    ceVar3.show();
                    ceVar2 = ceVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = yi4Var.r.a;
                yi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new xy3(yi4Var, ceVar2, (byte) 2));
                break;
            case 3:
                yi4Var.x0();
                break;
        }
    }
}
