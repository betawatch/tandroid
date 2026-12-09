// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ zw6(ay6 ay6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ay6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ay6 ay6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new zw6(ay6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                ay6Var.h(str, arrayList);
                break;
            default:
                ay6Var.h(str, arrayList);
                break;
        }
    }
}
