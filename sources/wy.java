// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wy implements fdb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ wy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // fdb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(yy.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(yy.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
