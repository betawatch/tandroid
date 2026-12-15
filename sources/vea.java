// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ vea(qga qgaVar, String str, List list, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                qgaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
