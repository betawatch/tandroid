// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z92 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga2 b;

    public /* synthetic */ z92(ga2 ga2Var, byte b) {
        this.a = b;
        this.b = ga2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ga2 ga2Var = this.b;
        switch (b) {
            case 0:
                iqb currentChannel = ((nb) view.getParent()).getCurrentChannel();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ga2Var.getParentActivity());
                String M0 = rf6.M0(R.string.AppName, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                byte b2 = 2;
                if (ga2Var.e0) {
                    bfVar.X = pm.X2(rf6.a0("RevokeLinkAlertChannel", null, 2131745549, ga2Var.getMessagesController().S2 + "/" + gd2.K(false, currentChannel), currentChannel.title));
                } else {
                    bfVar.X = pm.X2(rf6.a0("RevokeLinkAlert", null, 2131745550, ga2Var.getMessagesController().S2 + "/" + gd2.K(false, currentChannel), currentChannel.title));
                }
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131745552, null), new y72(ga2Var, currentChannel, b2));
                ga2Var.showDialog(bfVar);
                break;
            case 1:
                if (!ga2Var.Z) {
                    ga2Var.Z = true;
                    ga2Var.p0();
                    break;
                }
                break;
            case 2:
                if (ga2Var.Z) {
                    if (!ga2Var.g0) {
                        ga2Var.n0();
                        break;
                    } else {
                        ga2Var.Z = false;
                        ga2Var.p0();
                        break;
                    }
                }
                break;
            case 3:
                zn6 zn6Var = new zn6(ga2Var.d0, 0, 0L);
                zn6Var.t0(ga2Var.c0, ga2Var.p0);
                ga2Var.presentFragment(zn6Var);
                break;
            default:
                boolean z = !ga2Var.f0;
                ga2Var.f0 = z;
                ((vre) view).setChecked(z);
                break;
        }
    }
}
