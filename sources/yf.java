// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ yf(vhc vhcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(hashMap);
                break;
            default:
                vhcVar.a(hashMap);
                break;
        }
    }
}
