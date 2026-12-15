// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wy9 implements o11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ cz9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ wy9(cz9 cz9Var, NativeInstance nativeInstance) {
        this.a = cz9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // o11
    public final void onRejoinRequested() {
        bm.f3(new uy9((Object) this.a, (Object) this.b, (byte) 0));
    }
}
