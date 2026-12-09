// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh4 implements vd, xe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi4 b;

    public /* synthetic */ wh4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        zi4 zi4Var = this.b;
        qi4 qi4Var = (qi4) zi4Var.Q.get(i);
        if (qi4Var == null || !(view instanceof kjc)) {
            return false;
        }
        kjc kjcVar = (kjc) view;
        zi4Var.B0(qi4Var, kjcVar.getName(), kjcVar.getCurrentObject(), qi4Var.g);
        return true;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                zi4Var.w0();
                break;
            case 1:
            default:
                zi4Var.finishFragment();
                break;
            case 2:
                de deVar2 = null;
                if (zi4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, zi4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = zi4Var.r.a;
                zi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new zy3(zi4Var, deVar2, (byte) 2));
                break;
            case 3:
                zi4Var.w0();
                break;
        }
    }
}
