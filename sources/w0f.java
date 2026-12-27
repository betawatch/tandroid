// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class w0f implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w0f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        String str = null;
        final byte b2 = 1;
        Object obj = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ((c1f) obj).K0();
                break;
            case 1:
                final k1f k1fVar = (k1f) obj;
                ArrayList arrayList = k1fVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = k1fVar.O;
                if (runnable != null) {
                    an.r(runnable);
                    k1fVar.O = null;
                }
                if (k1fVar.I != 0) {
                    k1fVar.getConnectionsManager().cancelRequest(k1fVar.I, true);
                    k1fVar.I = 0;
                }
                String str2 = WalletEngine2.isValidRecipientAddress(trim) ? trim : null;
                k1fVar.y = str2;
                if (str2 == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str = lowerCase;
                    }
                }
                k1fVar.H = str;
                final int i = k1fVar.N + 1;
                k1fVar.N = i;
                k1fVar.P = !TextUtils.isEmpty(trim) && k1fVar.y == null;
                k1fVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                z71 z71Var = k1fVar.d0;
                if (z71Var != null) {
                    z71Var.setEnabled(k1fVar.y != null);
                }
                if (!TextUtils.isEmpty(trim) && k1fVar.y == null && k1fVar.H == null) {
                    k1fVar.r0(trim);
                    Runnable runnable2 = new Runnable() { // from class: j1f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            k1f k1fVar2 = k1fVar;
                            switch (b4) {
                                case 0:
                                    k1fVar2.o0(i, trim);
                                    break;
                                default:
                                    k1fVar2.O = null;
                                    oda odaVar = k1fVar2.x;
                                    int i2 = i;
                                    odaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new hhe(k1fVar2, i2, (byte) 7));
                                    break;
                            }
                        }
                    };
                    k1fVar.O = runnable2;
                    an.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    k1fVar.a.j3.O(true);
                    final String str3 = k1fVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() { // from class: j1f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                k1f k1fVar2 = k1fVar;
                                switch (b4) {
                                    case 0:
                                        k1fVar2.o0(i, str3);
                                        break;
                                    default:
                                        k1fVar2.O = null;
                                        oda odaVar = k1fVar2.x;
                                        int i2 = i;
                                        odaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new hhe(k1fVar2, i2, (byte) 7));
                                        break;
                                }
                            }
                        };
                        k1fVar.O = runnable3;
                        an.i3(runnable3, 300L);
                    }
                }
                k1fVar.x0(true);
                break;
            case 2:
                r1f r1fVar = (r1f) obj;
                if (r1fVar.N && !TextUtils.equals(editable, r1fVar.O)) {
                    r1fVar.N = false;
                }
                r1fVar.z0();
                break;
            case 3:
                e2f e2fVar = (e2f) obj;
                if (e2fVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && e2fVar.b()) {
                    e2fVar.setError(false);
                }
                e2fVar.e();
                e2fVar.d();
                if (e2fVar.a.hasFocus()) {
                    e2fVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = e2fVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
            default:
                tv tvVar = (tv) obj;
                an.U3(tvVar.N, editable.length() > 0 && tvVar.a0, true);
                String obj2 = editable.toString();
                o oVar = tvVar.F0;
                String lowerCase2 = obj2.toLowerCase();
                ps7 ps7Var = oVar.a1;
                if (ps7Var != null) {
                    an.r(ps7Var);
                    oVar.a1 = null;
                }
                byte b4 = 7;
                if (!TextUtils.isEmpty(lowerCase2)) {
                    int i2 = oVar.b1 + 1;
                    oVar.b1 = i2;
                    if (!oVar.y0[0].e()) {
                        ps7 ps7Var2 = new ps7((Object) oVar, (Object) lowerCase2, i2, (byte) 3);
                        oVar.a1 = ps7Var2;
                        an.i3(ps7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.y0[0].getWebView() != null) {
                            cy0 webView = oVar.y0[0].getWebView();
                            webView.M = new xu(oVar, b4);
                            webView.findAllAsync(lowerCase2);
                            oVar.f0();
                            break;
                        }
                    }
                } else {
                    oVar.I.clear();
                    oVar.J = lowerCase2;
                    oVar.y0[0].c.H.clear();
                    oVar.b0(false);
                    boolean e = oVar.y0[0].e();
                    m[] mVarArr = oVar.y0;
                    if (!e) {
                        mVarArr[0].b.n1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        cy0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new xu(oVar, b4);
                        webView2.findAllAsync("");
                        oVar.f0();
                    }
                    oVar.b1 = -1;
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

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }
}
