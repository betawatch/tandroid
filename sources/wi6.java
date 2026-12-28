// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi6 implements b8f, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;

    public /* synthetic */ wi6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pj6 pj6Var = this.b;
        d3f d3fVar = (d3f) obj;
        int i = d3fVar.d;
        byte b = 3;
        if (i != 1 && d3fVar.c != pj6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131752637, null);
                alertDialog$Builder.a.X = ki6.M0(2131752638, null);
                alertDialog$Builder.j(ki6.M0(2131745885, null), new wi6(pj6Var, b));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                pj6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (pj6Var.x != null && d3fVar.c != pj6Var.f) {
            pj6Var.x = null;
            pj6Var.a.j3.O(true);
            return;
        }
        qj6 qj6Var = new qj6(8);
        t0c t0cVar = pj6Var.x;
        if (t0cVar != null) {
            jub jubVar = new jub();
            jubVar.address = pj6Var.y;
            t0c t0cVar2 = pj6Var.x;
            jubVar.geo_point = t0cVar2;
            qj6Var.L0 = jubVar;
            t0cVar = t0cVar2;
        }
        qj6Var.P0 = new ix3(pj6Var, qj6Var, (byte) 25);
        if (t0cVar != null || TextUtils.isEmpty(pj6Var.y)) {
            pj6Var.presentFragment(qj6Var);
            return;
        }
        ze zeVar = new ze(3, null, pj6Var.getParentActivity());
        zeVar.m0 = false;
        zeVar.r(200L);
        Utilities.g.b(new ui6(pj6Var, qj6Var, zeVar));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 1:
                pj6Var.j0();
                break;
            case 2:
                pj6Var.finishFragment();
                break;
            default:
                pj6Var.b.b(true);
                rzc c2 = pj6Var.getMessagesController().c2(pj6Var.getUserConfig().e());
                cnd cndVar = new cnd();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                pj6Var.getConnectionsManager().sendRequest(cndVar, new dj6(pj6Var, (byte) 1));
                break;
        }
    }
}
