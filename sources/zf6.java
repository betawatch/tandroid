// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
