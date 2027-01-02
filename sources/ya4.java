// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg b;

    public /* synthetic */ ya4(xg xgVar, byte b) {
        this.a = b;
        this.b = xgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg xgVar = this.b;
        switch (b) {
            case 0:
                ((fb4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                break;
            case 1:
                ((fb4) xgVar.c).a(xgVar.b, -3, (ArrayList) xgVar.d);
                break;
            default:
                ((fb4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                break;
        }
    }
}
