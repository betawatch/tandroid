// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd6 implements vjf, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe6 b;

    public /* synthetic */ yd6(pe6 pe6Var, byte b) {
        this.a = b;
        this.b = pe6Var;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pe6 pe6Var = this.b;
        zef zefVar = (zef) obj;
        int i = zefVar.d;
        byte b = 3;
        if (i != 1 && zefVar.c != pe6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pe6Var.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131752637, null);
                alertDialog$Builder.a.X = md6.M0(2131752638, null);
                alertDialog$Builder.j(md6.M0(2131745852, null), new yd6(pe6Var, b));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                pe6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (pe6Var.x != null && zefVar.c != pe6Var.f) {
            pe6Var.x = null;
            pe6Var.a.j3.O(true);
            return;
        }
        qe6 qe6Var = new qe6(8);
        dwb dwbVar = pe6Var.x;
        if (dwbVar != null) {
            zkb zkbVar = new zkb();
            zkbVar.address = pe6Var.y;
            dwb dwbVar2 = pe6Var.x;
            zkbVar.geo_point = dwbVar2;
            qe6Var.L0 = zkbVar;
            dwbVar = dwbVar2;
        }
        qe6Var.P0 = new ju3(pe6Var, qe6Var, (byte) 26);
        if (dwbVar != null || TextUtils.isEmpty(pe6Var.y)) {
            pe6Var.presentFragment(qe6Var);
            return;
        }
        bf bfVar = new bf(3, null, pe6Var.getParentActivity());
        bfVar.m0 = false;
        bfVar.r(200L);
        Utilities.g.b(new zd6(pe6Var, qe6Var, bfVar));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        pe6 pe6Var = this.b;
        switch (b) {
            case 1:
                pe6Var.h0();
                break;
            case 2:
                pe6Var.finishFragment();
                break;
            default:
                pe6Var.b.b(true);
                x8d c2 = pe6Var.getMessagesController().c2(pe6Var.getUserConfig().e());
                ezd ezdVar = new ezd();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                pe6Var.getConnectionsManager().sendRequest(ezdVar, new fe6(pe6Var, (byte) 1));
                break;
        }
    }
}
