// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wl2 implements Comparable {
    public final b3b a;
    public final ComponentName b;

    public wl2(b3b b3bVar, ComponentName componentName) {
        this.a = b3bVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((wl2) obj).a.m;
    }
}
