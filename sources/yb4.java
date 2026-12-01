// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af b;

    public /* synthetic */ yb4(af afVar, byte b) {
        this.a = b;
        this.b = afVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        af afVar = this.b;
        switch (b) {
            case 0:
                ((gc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                break;
            case 1:
                ((gc4) afVar.c).a(afVar.b, -3, (ArrayList) afVar.d);
                break;
            default:
                ((gc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                break;
        }
    }
}
