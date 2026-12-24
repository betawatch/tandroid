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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x88 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ e c;

    public /* synthetic */ x88(e eVar, Object obj, byte b) {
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
                        bm.h3(new b08(this, (c8) obj, (byte) 10), 150L);
                        passcodeActivity.h.setText("");
                        ym2[] ym2VarArr = passcodeActivity.n.f;
                        int length = ym2VarArr.length;
                        while (i2 < length) {
                            ym2VarArr[i2].setText("");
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
                    String M0 = wi6.M0(arrayList.size() > 1 ? 2131751466 : 2131751467, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    deVar.S = wi6.M0(2131751465, null);
                    alertDialog$Builder.j(wi6.M0(2131751554, null), new e78(this, (byte) 25));
                    proxyListActivity.showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        r1c.X(textView, p0c.k7, null);
                        break;
                    }
                } else if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        gqa gqaVar = (gqa) obj2;
                        if (sb.length() > 0) {
                            sb.append("\n\n");
                        }
                        sb.append(gqaVar.a.e());
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", sb.toString());
                    Intent createChooser = Intent.createChooser(intent, wi6.M0(arrayList.size() > 1 ? 2131745041 : 2131745042, null));
                    createChooser.setFlags(TLObject.FLAG_28);
                    ((Context) obj).startActivity(createChooser);
                    o82 o82Var = proxyListActivity.a;
                    if (o82Var != null) {
                        o82Var.F();
                        break;
                    }
                }
                break;
        }
    }
}
