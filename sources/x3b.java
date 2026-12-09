// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x3b implements zkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zkc c;
    public final /* synthetic */ glc d;

    public /* synthetic */ x3b(glc glcVar, boolean[] zArr, zkc zkcVar) {
        this.d = glcVar;
        this.b = zArr;
        this.c = zkcVar;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        glc glcVar = this.d;
        zkc zkcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (glcVar != null) {
                    glcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                zkcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                zkcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (glcVar != null) {
                    glcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x3b(boolean[] zArr, zkc zkcVar, glc glcVar) {
        this.b = zArr;
        this.c = zkcVar;
        this.d = glcVar;
    }
}
