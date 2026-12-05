// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jb2 b;

    public /* synthetic */ za2(jb2 jb2Var, byte b) {
        this.a = b;
        this.b = jb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jb2 jb2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jb2Var.getParentActivity());
                String M0 = ag6.M0(R.string.AppName, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                byte b2 = 2;
                if (jb2Var.b0) {
                    qdVar.U = pl.U2(ag6.a0("RevokeLinkAlertChannel", null, 2131745692, jb2Var.getMessagesController().P2 + "/" + ne2.K(currentChannel, false), currentChannel.title));
                } else {
                    qdVar.U = pl.U2(ag6.a0("RevokeLinkAlert", null, 2131745693, jb2Var.getMessagesController().P2 + "/" + ne2.K(currentChannel, false), currentChannel.title));
                }
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.j(ag6.M0(2131745695, null), new e92(jb2Var, currentChannel, b2));
                jb2Var.showDialog(qdVar);
                break;
            case 1:
                if (!jb2Var.W) {
                    jb2Var.W = true;
                    jb2Var.h0();
                    break;
                }
                break;
            case 2:
                if (jb2Var.W) {
                    if (!jb2Var.d0) {
                        jb2Var.f0();
                        break;
                    } else {
                        jb2Var.W = false;
                        jb2Var.h0();
                        break;
                    }
                }
                break;
            case 3:
                no6 no6Var = new no6(jb2Var.a0, 0, 0L);
                no6Var.m0(jb2Var.Z, jb2Var.m0);
                jb2Var.presentFragment(no6Var);
                break;
            default:
                boolean z = !jb2Var.c0;
                jb2Var.c0 = z;
                ((hsb) view).setChecked(z);
                break;
        }
    }
}
