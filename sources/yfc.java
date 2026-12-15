// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yfc implements owa {
    public int a;
    public boolean b;
    public final /* synthetic */ zfc c;

    public yfc(zfc zfcVar) {
        this.c = zfcVar;
    }

    @Override // owa
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > bm.M(20.0f)) {
            zfc zfcVar = this.c;
            if (zfcVar.V) {
                return;
            }
            zfcVar.f0.p0 = false;
            zfcVar.V = true;
        }
    }
}
