// default package

import android.util.Base64;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ycd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bdd b;

    public /* synthetic */ ycd(bdd bddVar, byte b) {
        this.a = b;
        this.b = bddVar;
    }

    private final void a() {
        bdd bddVar = this.b;
        bddVar.g();
        synchronized (bddVar.a) {
            if (bddVar.u) {
                return;
            }
            bm.h3(new ycd(bddVar, (byte) 2), 1000L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0087, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.a) {
            case 0:
                bdd bddVar = this.b;
                d26 d26Var = bddVar.p;
                if (d26Var != null) {
                    try {
                        if (!ndd.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        d26Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                bddVar.g();
                return;
            case 1:
                this.b.c();
                return;
            case 2:
                this.b.e();
                return;
            case 3:
                a();
                return;
            default:
                bdd bddVar2 = this.b;
                while (true) {
                    synchronized (bddVar2.a) {
                        d26 d26Var2 = bddVar2.p;
                        if (!bddVar2.u && d26Var2 != null && bddVar2.r && !bddVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) bddVar2.n.removeFirst();
                            bddVar2.w -= bArr.length;
                            try {
                                if (!bddVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!ndd.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    d26Var2.a.postMessage(str);
                                } else {
                                    if (!ndd.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    d26Var2.a.postMessageWithPayload(new tz0(new ecd(bArr)));
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                                bddVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
