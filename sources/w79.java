// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w79 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ d8f c;
    public final /* synthetic */ e d;

    public /* synthetic */ w79(String str, d8f d8fVar, e eVar) {
        this.b = str;
        this.c = d8fVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        d8f d8fVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                y79.p(eVar, 0, new w79(str, d8fVar, eVar));
                break;
            default:
                if (str == null) {
                    u41.b0(eVar).N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                    break;
                } else {
                    d8fVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ w79(e eVar, String str, d8f d8fVar) {
        this.d = eVar;
        this.b = str;
        this.c = d8fVar;
    }
}
