// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ yu6(zv6 zv6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = zv6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        zv6 zv6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new yu6(zv6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                zv6Var.c(str, arrayList);
                break;
            default:
                zv6Var.c(str, arrayList);
                break;
        }
    }
}
