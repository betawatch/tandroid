// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ yf(shc shcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(hashMap);
                break;
            default:
                shcVar.a(hashMap);
                break;
        }
    }
}
