// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements d32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;

    public /* synthetic */ y22(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override // d32
    public final String run() {
        oc8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                g = oc8.g();
                sb = new StringBuilder("+");
                str = s8dVar.phone;
                break;
            default:
                g = oc8.g();
                sb = new StringBuilder("+");
                str = s8dVar.phone;
                break;
        }
        return loa.m(sb, str, g);
    }
}
