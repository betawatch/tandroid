// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xa4 implements uo4 {
    @Override // uo4
    public final void a() {
        ab4.b = SystemClock.elapsedRealtime();
    }

    @Override // uo4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ab4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ab4.c = elapsedRealtime;
        }
        ab4.b = 0L;
    }
}
