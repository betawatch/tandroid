// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ wea(rga rgaVar, String str, List list, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                rgaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
