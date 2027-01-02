// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jlb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ xjf e;

    public /* synthetic */ vo0(jlb jlbVar, int i, ArrayList arrayList, xjf xjfVar, byte b) {
        this.a = b;
        this.b = jlbVar;
        this.c = i;
        this.d = arrayList;
        this.e = xjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjf xjfVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        jlb jlbVar = this.b;
        switch (b) {
            case 0:
                if (jlbVar == null) {
                    cp0.o(i, arrayList);
                }
                xjfVar.a(arrayList);
                break;
            default:
                if (jlbVar == null) {
                    cp0.o(i, arrayList);
                }
                xjfVar.a(arrayList);
                break;
        }
    }
}
