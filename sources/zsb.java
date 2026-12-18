// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zsb implements gs4 {
    public final /* synthetic */ qtb a;

    public zsb(qtb qtbVar) {
        this.a = qtbVar;
    }

    @Override // gs4
    public final void setInvert(float f) {
        qtb qtbVar = this.a;
        cm.m3(qtbVar.n, f > 0.5f);
        cm.p3(qtbVar.n, f > 0.5f);
    }

    @Override // gs4
    public final void invalidate() {
    }
}
