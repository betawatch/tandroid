// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wfc implements mwa {
    public int a;
    public boolean b;
    public final /* synthetic */ xfc c;

    public wfc(xfc xfcVar) {
        this.c = xfcVar;
    }

    @Override // mwa
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > bm.M(20.0f)) {
            xfc xfcVar = this.c;
            if (xfcVar.V) {
                return;
            }
            xfcVar.f0.p0 = false;
            xfcVar.V = true;
        }
    }
}
