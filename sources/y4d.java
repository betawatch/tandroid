// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y4d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z4d z4dVar = (z4d) obj;
                if (z4dVar.K && !TextUtils.equals(editable, z4dVar.L)) {
                    z4dVar.K = false;
                }
                z4dVar.r0();
                break;
            case 1:
                m5d m5dVar = (m5d) obj;
                if (m5dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && m5dVar.b()) {
                    m5dVar.setError(false);
                }
                m5dVar.e();
                m5dVar.d();
                if (m5dVar.a.hasFocus()) {
                    m5dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = m5dVar.f;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                tu tuVar = (tu) obj;
                bm.S3(tuVar.K, editable.length() > 0 && tuVar.U, true);
                String obj2 = editable.toString();
                o oVar = tuVar.C0;
                String lowerCase = obj2.toLowerCase();
                ml7 ml7Var = oVar.X0;
                if (ml7Var != null) {
                    bm.r(ml7Var);
                    oVar.X0 = null;
                }
                byte b2 = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        ml7 ml7Var2 = new ml7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = ml7Var2;
                        bm.g3(ml7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            uw0 webView = oVar.v0[0].getWebView();
                            webView.J = new xt(oVar, b2);
                            webView.findAllAsync(lowerCase);
                            oVar.f0();
                            break;
                        }
                    }
                } else {
                    oVar.F.clear();
                    oVar.G = lowerCase;
                    oVar.v0[0].c.E.clear();
                    oVar.b0(false);
                    boolean e = oVar.v0[0].e();
                    m[] mVarArr = oVar.v0;
                    if (!e) {
                        mVarArr[0].b.m1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        uw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xt(oVar, b2);
                        webView2.findAllAsync("");
                        oVar.f0();
                    }
                    oVar.Y0 = -1;
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
