// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ j8d c;

    public /* synthetic */ vv4(Activity activity, j8d j8dVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = j8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e21.u(this.b, this.c.url);
                break;
            default:
                e21.u(this.b, this.c.url);
                break;
        }
    }
}
