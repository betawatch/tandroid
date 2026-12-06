// default package

import org.telegram.messenger.voip.NativeInstance;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class yw9 implements j11, NativeInstance.BroadcastStateCallback {
    public final /* synthetic */ fx9 a;
    public final /* synthetic */ NativeInstance b;

    public /* synthetic */ yw9(fx9 fx9Var, NativeInstance nativeInstance) {
        this.a = fx9Var;
        this.b = nativeInstance;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.BroadcastStateCallback
    public final void onBroadcastStateChanged(boolean z, boolean z2) {
        ul.e3(new hb1((Object) this.a, (Object) this.b, z2, z, (byte) 5));
    }

    @Override // j11
    public final void onRejoinRequested() {
        ul.e3(new si9(this.a, this.b, (byte) 21));
    }
}
