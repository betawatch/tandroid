// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wfb implements dnc {
    public final /* synthetic */ xfb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ wfb(xfb xfbVar, boolean z, int i, List list) {
        this.a = xfbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // dnc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
