// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iqb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ yjf e;

    public /* synthetic */ yo0(iqb iqbVar, int i, ArrayList arrayList, yjf yjfVar, byte b) {
        this.a = b;
        this.b = iqbVar;
        this.c = i;
        this.d = arrayList;
        this.e = yjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        iqb iqbVar = this.b;
        switch (b) {
            case 0:
                if (iqbVar == null) {
                    fp0.o(i, arrayList);
                }
                yjfVar.a(arrayList);
                break;
            default:
                if (iqbVar == null) {
                    fp0.o(i, arrayList);
                }
                yjfVar.a(arrayList);
                break;
        }
    }
}
