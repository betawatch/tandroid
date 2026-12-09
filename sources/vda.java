// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ vda(qfa qfaVar, String str, List list, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                qfaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
