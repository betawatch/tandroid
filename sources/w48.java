// default package

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w48 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ w48(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        Object obj = this.b;
        int i2 = 0;
        e eVar = this.c;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i != -1) {
                    if (i == 1) {
                        passcodeActivity.E = !passcodeActivity.E;
                        pl.f3(new s38(this, (b8) obj, (byte) 2), 150L);
                        passcodeActivity.h.setText("");
                        em2[] em2VarArr = passcodeActivity.n.f;
                        int length = em2VarArr.length;
                        while (i2 < length) {
                            em2VarArr[i2].setText("");
                            i2++;
                        }
                        passcodeActivity.y0();
                        break;
                    }
                } else {
                    passcodeActivity.finishFragment();
                    break;
                }
                break;
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.F;
                if (i == -1) {
                    if (!arrayList.isEmpty()) {
                        proxyListActivity.a.F();
                        break;
                    } else {
                        proxyListActivity.finishFragment();
                        break;
                    }
                } else if (i == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    String M0 = ag6.M0(arrayList.size() > 1 ? 2131751467 : 2131751468, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    qdVar.S = ag6.M0(2131751466, null);
                    alertDialog$Builder.j(ag6.M0(2131751555, null), new r58(this, (byte) 22));
                    proxyListActivity.showDialog(qdVar);
                    TextView textView = (TextView) qdVar.c(-1);
                    if (textView != null) {
                        jwb.X(textView, lvb.q7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        sla slaVar = (sla) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(slaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, ag6.M0(arrayList.size() > 1 ? 2131745129 : 2131745130, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    q30 q30Var = proxyListActivity.a;
                    if (q30Var != null) {
                        q30Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
