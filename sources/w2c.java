// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3c b;

    public /* synthetic */ w2c(b3c b3cVar, byte b) {
        this.a = b;
        this.b = b3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b3c b3cVar = this.b;
        switch (b) {
            case 0:
                new np8((e) b3cVar, 11, false).show();
                break;
            default:
                b3cVar.e.requestFocus();
                gl.F3(b3cVar.e);
                break;
        }
    }
}
