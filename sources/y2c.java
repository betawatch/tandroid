// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3c b;

    public /* synthetic */ y2c(d3c d3cVar, byte b) {
        this.a = b;
        this.b = d3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d3c d3cVar = this.b;
        switch (b) {
            case 0:
                new op8((e) d3cVar, 11, false).show();
                break;
            default:
                d3cVar.e.requestFocus();
                gl.F3(d3cVar.e);
                break;
        }
    }
}
