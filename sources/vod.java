// default package

import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class vod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpd b;

    public /* synthetic */ vod(jpd jpdVar, byte b) {
        this.a = b;
        this.b = jpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jpd jpdVar = this.b;
        switch (b) {
            case 0:
                ji6 ji6Var = jpd.i;
                Log.i(ji6Var.a, ji6Var.d("transfer with type = %d has timed out", Integer.valueOf(jpdVar.e)));
                jpdVar.b(101);
                break;
            default:
                xed xedVar = new xed((Object) jpdVar, (byte) 3);
                ofa ofaVar = jpdVar.f;
                v2f.h(ofaVar);
                ofaVar.a(xedVar);
                break;
        }
    }
}
