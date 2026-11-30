// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y2d implements RequestTimeDelegate {
    public final /* synthetic */ a3d a;
    public final /* synthetic */ z2d b;

    public /* synthetic */ y2d(a3d a3dVar, z2d z2dVar) {
        this.a = a3dVar;
        this.b = z2dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        hl.d3(new g9b((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
