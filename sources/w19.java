// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w19 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ rfc c;
    public final /* synthetic */ e d;

    public /* synthetic */ w19(String str, rfc rfcVar, e eVar) {
        this.b = str;
        this.c = rfcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        rfc rfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                y19.p(eVar, 0, new w19(str, rfcVar, eVar));
                break;
            default:
                if (str == null) {
                    d41.b0(eVar).N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                    break;
                } else {
                    rfcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ w19(e eVar, String str, rfc rfcVar) {
        this.d = eVar;
        this.b = str;
        this.c = rfcVar;
    }
}
