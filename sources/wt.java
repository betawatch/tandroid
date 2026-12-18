// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ wt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.u0;
                float f = -((Integer) obj).intValue();
                oVar.t0 = f;
                b6Var.setTranslationY(((1.0f - oVar.d1) * cm.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.l0.f0.setText(str);
                    uu0 uu0Var = oVar.l0.f0;
                    uu0Var.setSelection(uu0Var.getText().length());
                    cm.H3(oVar.l0.f0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (oVar.P != null && str2 != null) {
                    oVar.l0.k(false);
                    if (!l21.g(Uri.parse(str2), false, null)) {
                        if (!l21.n(oVar.P, str2, false)) {
                            m mVar = oVar.y0[0];
                            if (mVar != null && mVar.getWebView() != null) {
                                oVar.y0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                l21.p(str2);
                                break;
                            }
                        }
                    } else {
                        rx rxVar = oVar.O;
                        if (rxVar != null) {
                            rxVar.a(true);
                        }
                        l21.m(oVar.P, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                n21 n21Var = (n21) obj;
                if (oVar.P != null && n21Var != null) {
                    oVar.l0.k(false);
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.y0[0].getWebView().d(n21Var.c, n21Var.d);
                        break;
                    } else {
                        l21.p(n21Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
