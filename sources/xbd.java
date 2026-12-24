// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xbd implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xbd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                dcd dcdVar = (dcd) this.b;
                qw0 qw0Var = (qw0) this.c;
                File file = (File) this.d;
                qw0Var.saveWebArchive(file.getAbsolutePath(), false, new xbd(dcdVar, qw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                dcd dcdVar2 = (dcd) this.b;
                qw0 qw0Var2 = (qw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                qw0Var2.evaluateJavascript(bm.z2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new zv0());
                try {
                    yja yjaVar = new yja(file2);
                    dcdVar2.b = yjaVar;
                    if (!((ArrayList) yjaVar.c).isEmpty()) {
                        aVar.a(((yp6) ((ArrayList) dcdVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                bdd bddVar = (bdd) this.b;
                ptc ptcVar = (ptc) this.c;
                WebView webView = (WebView) this.d;
                d26 d26Var = (d26) this.e;
                String str = (String) obj;
                bm.r(ptcVar);
                synchronized (bddVar.a) {
                    if (bddVar.u || bddVar.o != webView || bddVar.p != d26Var || bddVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        zf4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        bddVar.q();
                        return;
                    } else {
                        if (!bddVar.j(webView)) {
                            bddVar.h();
                            return;
                        }
                        bddVar.s = false;
                        bddVar.r = true;
                        zf4.b("WEB proxy: Base64 bridge ready");
                        bddVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
