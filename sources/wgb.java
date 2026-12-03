// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class wgb implements in4 {
    public final /* synthetic */ ohb a;

    public wgb(ohb ohbVar) {
        this.a = ohbVar;
    }

    @Override // in4
    public final void setInvert(float f) {
        ohb ohbVar = this.a;
        ol.k3(ohbVar.n, f > 0.5f);
        ol.n3(ohbVar.n, f > 0.5f);
    }

    @Override // in4
    public final void invalidate() {
    }
}
