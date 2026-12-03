// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wi2 implements Comparable {
    public final xpa a;
    public final ComponentName b;

    public wi2(xpa xpaVar, ComponentName componentName) {
        this.a = xpaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((wi2) obj).a.m;
    }
}
