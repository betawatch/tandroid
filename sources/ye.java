// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
