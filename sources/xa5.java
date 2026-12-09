// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class xa5 implements ya5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ o9d b;

    public xa5(boolean[] zArr, o9d o9dVar) {
        this.a = zArr;
        this.b = o9dVar;
    }

    @Override // ya5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // ya5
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
        o9d o9dVar = this.b;
        o9dVar.b.b(4, null, o9dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        o9d o9dVar = this.b;
        s9d.x(o9dVar.a, o9dVar.b, o9dVar.c, widgetQueryType, o9dVar.d);
    }
}
