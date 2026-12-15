// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vy9 implements o11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ bz9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ vy9(bz9 bz9Var, NativeInstance nativeInstance) {
        this.a = bz9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // o11
    public final void onRejoinRequested() {
        bm.f3(new ty9((Object) this.a, (Object) this.b, (byte) 0));
    }
}
