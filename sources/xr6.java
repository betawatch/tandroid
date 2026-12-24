// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xr6 {
    public int a;
    public int b;
    public long c;
    public volatile String g;
    public boolean e = true;
    public final CountDownLatch f = new CountDownLatch(1);
    public int d = 32768;

    public xr6(int i) {
        this.b = i;
        this.a = i;
        this.c = i << 15;
    }
}
