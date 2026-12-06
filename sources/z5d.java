// default package

import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.web.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class z5d implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z5d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                f6d f6dVar = (f6d) this.b;
                qw0 qw0Var = (qw0) this.c;
                File file = (File) this.d;
                qw0Var.saveWebArchive(file.getAbsolutePath(), false, new z5d(f6dVar, qw0Var, file, (a) this.e, (byte) 1));
                return;
            case 1:
                f6d f6dVar2 = (f6d) this.b;
                qw0 qw0Var2 = (qw0) this.c;
                File file2 = (File) this.d;
                a aVar = (a) this.e;
                qw0Var2.evaluateJavascript(ul.x2(null, R.raw.open_collapsed).replace("$OPEN$", "false"), new zv0());
                try {
                    z6d z6dVar = new z6d(file2);
                    f6dVar2.b = z6dVar;
                    if (!((ArrayList) z6dVar.c).isEmpty()) {
                        aVar.a(((en6) ((ArrayList) f6dVar2.b.c).get(0)).a());
                        return;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                aVar.a(null);
                return;
            default:
                d7d d7dVar = (d7d) this.b;
                azc azcVar = (azc) this.c;
                WebView webView = (WebView) this.d;
                pz5 pz5Var = (pz5) this.e;
                String str = (String) obj;
                ul.r(azcVar);
                synchronized (d7dVar.a) {
                    if (d7dVar.u || d7dVar.o != webView || d7dVar.p != pz5Var || d7dVar.r) {
                        return;
                    }
                    if (!"true".equals(str)) {
                        if4.d("WEB proxy: Base64 bridge installation failed; transport stopped");
                        d7dVar.q();
                        return;
                    } else {
                        if (!d7dVar.j(webView)) {
                            d7dVar.h();
                            return;
                        }
                        d7dVar.s = false;
                        d7dVar.r = true;
                        if4.b("WEB proxy: Base64 bridge ready");
                        d7dVar.n(16, 0, new byte[]{1});
                        return;
                    }
                }
        }
    }
}
