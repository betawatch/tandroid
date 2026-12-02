// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
