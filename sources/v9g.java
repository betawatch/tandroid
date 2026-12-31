// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class v9g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9g b;

    public /* synthetic */ v9g(w9g w9gVar, byte b) {
        this.a = b;
        this.b = w9gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w9g w9gVar = this.b;
        switch (b) {
            case 0:
                z zVar = w9gVar.e;
                if (zVar != null) {
                    zVar.f(w9gVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = w9gVar.e;
                if (zVar2 != null) {
                    zVar2.f(w9gVar.w);
                    break;
                }
                break;
        }
    }
}
