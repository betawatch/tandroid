// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vdb implements e8f {
    public final /* synthetic */ wdb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ vdb(wdb wdbVar, boolean z, int i, List list) {
        this.a = wdbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // e8f
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
