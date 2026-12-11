// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class z0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1a b;

    public /* synthetic */ z0a(b1a b1aVar, byte b) {
        this.a = b;
        this.b = b1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b1a b1aVar = this.b;
        switch (b) {
            case 0:
                b1aVar.o = false;
                b1aVar.l = false;
                break;
            case 1:
                b1aVar.o = false;
                break;
            case 2:
                b1aVar.k();
                break;
            case 3:
                b1aVar.g(false);
                break;
            default:
                if (!b1aVar.o) {
                    b1aVar.o = true;
                    ArrayList arrayList = new ArrayList(b1aVar.j);
                    zk7 a0 = zk7.a0(b1aVar.a);
                    a0.a.b(new ep9((Object) b1aVar, (Object) a0, (Object) arrayList, (byte) 9));
                    break;
                }
                break;
        }
    }
}
