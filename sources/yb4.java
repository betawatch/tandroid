// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
