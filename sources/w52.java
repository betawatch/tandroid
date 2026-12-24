// default package

import android.location.Location;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w52 implements dw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;

    public /* synthetic */ w52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override // dw2
    public final void accept(Object obj) {
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                c62Var.h0((d75) obj);
                break;
            default:
                c62Var.p0((Location) obj);
                break;
        }
    }
}
