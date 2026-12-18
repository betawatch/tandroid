// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yid implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yid(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                fjd fjdVar = (fjd) this.b;
                ix0 ix0Var = (ix0) this.c;
                File file = (File) this.d;
                ix0Var.saveWebArchive(file.getAbsolutePath(), false, new yid(fjdVar, ix0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                fjd fjdVar2 = (fjd) this.b;
                ix0 ix0Var2 = (ix0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                ix0Var2.evaluateJavascript(cm.y2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new rw0());
                try {
                    zpa zpaVar = new zpa(file2);
                    fjdVar2.b = zpaVar;
                    if (!((ArrayList) zpaVar.c).isEmpty()) {
                        aVar.a(((qu6) ((ArrayList) fjdVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                dkd dkdVar = (dkd) this.b;
                i4d i4dVar = (i4d) this.c;
                WebView webView = (WebView) this.d;
                x66 x66Var = (x66) this.e;
                String str = (String) obj;
                cm.r(i4dVar);
                synchronized (dkdVar.a) {
                    if (dkdVar.u || dkdVar.o != webView || dkdVar.p != x66Var || dkdVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        pj4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        dkdVar.q();
                        return;
                    } else {
                        if (!dkdVar.j(webView)) {
                            dkdVar.h();
                            return;
                        }
                        dkdVar.s = false;
                        dkdVar.r = true;
                        pj4.b("WEB proxy: Base64 bridge ready");
                        dkdVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
