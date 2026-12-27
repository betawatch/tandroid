// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ ege c;
    public final /* synthetic */ e d;

    public /* synthetic */ wf9(String str, ege egeVar, e eVar) {
        this.b = str;
        this.c = egeVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ege egeVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yf9.p(eVar, 0, new wf9(str, egeVar, eVar));
                break;
            default:
                if (str == null) {
                    w51.b0(eVar).N(oo6.M0(2131745423, null), oo6.M0(2131751028, null)).j();
                    break;
                } else {
                    egeVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ wf9(e eVar, String str, ege egeVar) {
        this.d = eVar;
        this.b = str;
        this.c = egeVar;
    }
}
