// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class y7a implements e31, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ e8a a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ y7a(e8a e8aVar, NativeInstance nativeInstance) {
        this.a = e8aVar;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        cn.g3(new fd1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // e31
    public final void onRejoinRequested() {
        cn.g3(new hw9(this.a, this.b, (byte) 17));
    }
}
