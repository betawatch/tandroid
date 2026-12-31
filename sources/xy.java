// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xy implements nib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ xy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // nib
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(zy.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(zy.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
