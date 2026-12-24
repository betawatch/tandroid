// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zf6 {
    public final me5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public zf6(me5 me5Var) {
        this.a = me5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && pk7.e1().getBoolean("asr_live_captions", false);
    }
}
