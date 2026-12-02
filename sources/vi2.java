// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
