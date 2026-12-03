// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
