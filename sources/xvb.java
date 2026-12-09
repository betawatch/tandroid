// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xvb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ xvb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        e4d e4dVar = (e4d) obj;
        switch (b) {
            case 0:
                if (e4dVar != null && z && nwb.Bm.add(str)) {
                    mwb mwbVar = nwb.I;
                    lwb i = mwbVar != null ? mwbVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        nwb.u1(true);
                        break;
                    }
                }
                break;
            default:
                if (e4dVar != null && z && nwb.Bm.add(str)) {
                    mwb mwbVar2 = nwb.I;
                    hwb hwbVar = mwbVar2 != null ? mwbVar2.j0 : null;
                    if (hwbVar != null && str.equals(hwbVar.c)) {
                        nwb.u1(true);
                        break;
                    }
                }
                break;
        }
    }
}
