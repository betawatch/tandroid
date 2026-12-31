// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xs3(yjf yjfVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(arrayList);
                break;
            default:
                if (yjfVar != null) {
                    yjfVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
