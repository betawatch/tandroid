// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class yea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tga b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ yea(tga tgaVar, String str, List list, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                tgaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
