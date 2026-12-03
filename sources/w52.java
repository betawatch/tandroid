// default package

import android.location.Location;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w52 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;

    public /* synthetic */ w52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                c62Var.h0((h45) obj);
                break;
            default:
                c62Var.o0((Location) obj);
                break;
        }
    }
}
