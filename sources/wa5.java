// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class wa5 implements xa5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ f9d b;

    public wa5(boolean[] zArr, f9d f9dVar) {
        this.a = zArr;
        this.b = f9dVar;
    }

    @Override // xa5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // xa5
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        f9d f9dVar = this.b;
        f9dVar.b.b(4, null, f9dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        f9d f9dVar = this.b;
        j9d.x(f9dVar.a, f9dVar.b, f9dVar.c, widgetQueryType, f9dVar.d);
    }
}
