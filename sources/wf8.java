// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wf8 extends FloatProperty {
    public wf8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((ni8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((ni8) obj).b(f);
    }
}
