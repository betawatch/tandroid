// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y39 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ shc c;
    public final /* synthetic */ e d;

    public /* synthetic */ y39(String str, shc shcVar, e eVar) {
        this.b = str;
        this.c = shcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        shc shcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                a49.p(eVar, 0, new y39(str, shcVar, eVar));
                break;
            default:
                if (str == null) {
                    p31.b0(eVar).N(ve6.M0(2131745581, null), ve6.M0(2131751062, null)).j();
                    break;
                } else {
                    shcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ y39(e eVar, String str, shc shcVar) {
        this.d = eVar;
        this.b = str;
        this.c = shcVar;
    }
}
