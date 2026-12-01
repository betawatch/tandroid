// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af b;

    public /* synthetic */ zb4(af afVar, byte b) {
        this.a = b;
        this.b = afVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        af afVar = this.b;
        switch (b) {
            case 0:
                ((hc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                break;
            case 1:
                ((hc4) afVar.c).a(afVar.b, -3, (ArrayList) afVar.d);
                break;
            default:
                ((hc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                break;
        }
    }
}
