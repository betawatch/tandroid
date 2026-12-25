// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ wu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.u0;
                float f = -((Integer) obj).intValue();
                oVar.t0 = f;
                b6Var.setTranslationY(((1.0f - oVar.d1) * cn.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.l0.f0.setText(str);
                    ad adVar = oVar.l0.f0;
                    adVar.setSelection(adVar.getText().length());
                    cn.I3(oVar.l0.f0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (oVar.P != null && str2 != null) {
                    oVar.l0.k(false);
                    if (!k31.g(Uri.parse(str2), false, null)) {
                        if (!k31.n(oVar.P, str2, false)) {
                            m mVar = oVar.y0[0];
                            if (mVar != null && mVar.getWebView() != null) {
                                oVar.y0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                k31.p(str2);
                                break;
                            }
                        }
                    } else {
                        sy syVar = oVar.O;
                        if (syVar != null) {
                            syVar.a(true);
                        }
                        k31.m(oVar.P, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                l31 l31Var = (l31) obj;
                if (oVar.P != null && l31Var != null) {
                    oVar.l0.k(false);
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.y0[0].getWebView().d(l31Var.c, l31Var.d);
                        break;
                    } else {
                        k31.p(l31Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
