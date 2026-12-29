// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yyf implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yyf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.a) {
            case 0:
                fzf fzfVar = (fzf) this.b;
                dx0 dx0Var = (dx0) this.c;
                File file = (File) this.d;
                dx0Var.saveWebArchive(file.getAbsolutePath(), false, new yyf(fzfVar, dx0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                fzf fzfVar2 = (fzf) this.b;
                dx0 dx0Var2 = (dx0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                dx0Var2.evaluateJavascript(nm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new mw0());
                try {
                    zia ziaVar = new zia(file2);
                    fzfVar2.b = ziaVar;
                    if (!((ArrayList) ziaVar.c).isEmpty()) {
                        aVar.a(((gq6) ((ArrayList) fzfVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                d0g d0gVar = (d0g) this.b;
                def defVar = (def) this.c;
                WebView webView = (WebView) this.d;
                g26 g26Var = (g26) this.e;
                String str = (String) obj;
                nm.r(defVar);
                synchronized (d0gVar.a) {
                    if (d0gVar.u || d0gVar.o != webView || d0gVar.p != g26Var || d0gVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        ug4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        d0gVar.q();
                        return;
                    } else {
                        if (!d0gVar.j(webView)) {
                            d0gVar.h();
                            return;
                        }
                        d0gVar.s = false;
                        d0gVar.r = true;
                        ug4.b("WEB proxy: Base64 bridge ready");
                        d0gVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
