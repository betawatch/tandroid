// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
