// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ dbd c;

    public /* synthetic */ wv4(Activity activity, dbd dbdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = dbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f21.u(this.b, this.c.url);
                break;
            default:
                f21.u(this.b, this.c.url);
                break;
        }
    }
}
