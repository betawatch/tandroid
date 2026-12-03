// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vi2 implements Comparable {
    public final wpa a;
    public final ComponentName b;

    public vi2(wpa wpaVar, ComponentName componentName) {
        this.a = wpaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((vi2) obj).a.m;
    }
}
