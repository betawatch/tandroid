// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class vkb implements lo4 {
    public final /* synthetic */ nlb a;

    public vkb(nlb nlbVar) {
        this.a = nlbVar;
    }

    @Override // lo4
    public final void setInvert(float f) {
        nlb nlbVar = this.a;
        bm.m3(nlbVar.n, f > 0.5f);
        bm.p3(nlbVar.n, f > 0.5f);
    }

    @Override // lo4
    public final void invalidate() {
    }
}
