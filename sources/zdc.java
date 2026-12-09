// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zdc implements gva {
    public int a;
    public boolean b;
    public final /* synthetic */ aec c;

    public zdc(aec aecVar) {
        this.c = aecVar;
    }

    @Override // gva
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > bm.M(20.0f)) {
            aec aecVar = this.c;
            if (aecVar.U) {
                return;
            }
            aecVar.e0.p0 = false;
            aecVar.U = true;
        }
    }
}
