// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj b;
    public final /* synthetic */ pd c;
    public final /* synthetic */ e d;

    public /* synthetic */ ye(pj pjVar, pd pdVar, e eVar, byte b) {
        this.a = b;
        this.b = pjVar;
        this.c = pdVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        pd pdVar = this.c;
        pj pjVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new ye(pjVar, pdVar, eVar, (byte) 1));
                break;
            default:
                qj.b0(pjVar, pdVar, eVar);
                break;
        }
    }
}
