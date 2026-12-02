// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
