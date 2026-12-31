// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v62 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;

    public /* synthetic */ v62(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(new om8((String) obj));
                break;
            case 1:
                e4g e4gVar = (e4g) obj;
                if (e4gVar != null) {
                    yjfVar.a(e4gVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                aa5.m("disconnect session", str);
                yjfVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                yjfVar.a(Boolean.valueOf(z));
                break;
            case 4:
                yjfVar.a((fwc) obj);
                break;
            default:
                yjfVar.a((Boolean) obj);
                break;
        }
    }
}
