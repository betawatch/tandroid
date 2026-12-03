// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vi2 implements Comparable {
    public final xpa a;
    public final ComponentName b;

    public vi2(xpa xpaVar, ComponentName componentName) {
        this.a = xpaVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((vi2) obj).a.m;
    }
}
