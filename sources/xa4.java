// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af b;

    public /* synthetic */ xa4(af afVar, byte b) {
        this.a = b;
        this.b = afVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        af afVar = this.b;
        switch (b) {
            case 0:
                ((fb4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                break;
            case 1:
                ((fb4) afVar.c).a(afVar.b, -3, (ArrayList) afVar.d);
                break;
            default:
                ((fb4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                break;
        }
    }
}
