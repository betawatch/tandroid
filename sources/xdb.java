// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xdb implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xfe c;
    public final /* synthetic */ ege d;

    public /* synthetic */ xdb(ege egeVar, boolean[] zArr, xfe xfeVar) {
        this.d = egeVar;
        this.b = zArr;
        this.c = xfeVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ege egeVar = this.d;
        xfe xfeVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (egeVar != null) {
                    egeVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                xfeVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                xfeVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (egeVar != null) {
                    egeVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xdb(boolean[] zArr, xfe xfeVar, ege egeVar) {
        this.b = zArr;
        this.c = xfeVar;
        this.d = egeVar;
    }
}
