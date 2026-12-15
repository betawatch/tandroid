// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class yy9 implements o11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ ez9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ yy9(ez9 ez9Var, NativeInstance nativeInstance) {
        this.a = ez9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        bm.f3(new pb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // o11
    public final void onRejoinRequested() {
        bm.f3(new wy9((Object) this.a, (Object) this.b, (byte) 0));
    }
}
