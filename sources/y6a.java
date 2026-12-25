// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class y6a implements c31, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ e7a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ y6a(e7a e7aVar, NativeInstance nativeInstance) {
        this.a = e7aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        cn.g3(new dd1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // c31
    public final void onRejoinRequested() {
        cn.g3(new qy9(this.a, this.b, (byte) 13));
    }
}
