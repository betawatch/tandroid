// default package

import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ zf(ngc ngcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(hashMap);
                break;
            default:
                ngcVar.a(hashMap);
                break;
        }
    }
}
