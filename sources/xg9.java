// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qhe c;
    public final /* synthetic */ e d;

    public /* synthetic */ xg9(String str, qhe qheVar, e eVar) {
        this.b = str;
        this.c = qheVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qhe qheVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                zg9.p(eVar, 0, new xg9(str, qheVar, eVar));
                break;
            default:
                if (str == null) {
                    x51.b0(eVar).N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                    break;
                } else {
                    qheVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ xg9(e eVar, String str, qhe qheVar) {
        this.d = eVar;
        this.b = str;
        this.c = qheVar;
    }
}
