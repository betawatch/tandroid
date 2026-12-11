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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z58 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ z58(e eVar, Object obj, byte b) {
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
                        am.g3(new m38(this, (c8) obj, (byte) 4), 150L);
                        passcodeActivity.h.setText("");
                        nm2[] nm2VarArr = passcodeActivity.n.f;
                        int length = nm2VarArr.length;
                        while (i2 < length) {
                            nm2VarArr[i2].setText("");
                            i2++;
                        }
                        passcodeActivity.z0();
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
                    String M0 = jh6.M0(arrayList.size() > 1 ? 2131751469 : 2131751470, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.U = M0;
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    ceVar.S = jh6.M0(2131751468, null);
                    alertDialog$Builder.j(jh6.M0(2131751557, null), new e68(this, (byte) 23));
                    proxyListActivity.showDialog(ceVar);
                    TextView textView = (TextView) ceVar.d(-1);
                    if (textView != null) {
                        hxb.X(textView, jwb.q7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tma tmaVar = (tma) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(tmaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, jh6.M0(arrayList.size() > 1 ? 2131745107 : 2131745108, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    t82 t82Var = proxyListActivity.a;
                    if (t82Var != null) {
                        t82Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
