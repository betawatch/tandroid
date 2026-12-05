// default package

import android.content.ComponentName;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vi2 implements Comparable {
    public final era a;
    public final ComponentName b;

    public vi2(era eraVar, ComponentName componentName) {
        this.a = eraVar;
        this.b = componentName;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.m - ((vi2) obj).a.m;
    }
}
