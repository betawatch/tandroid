// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wab implements whc {
    public final /* synthetic */ xab a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ wab(xab xabVar, boolean z, int i, List list) {
        this.a = xabVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // whc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
