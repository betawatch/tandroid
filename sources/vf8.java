// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vf8 extends FloatProperty {
    public vf8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((mi8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((mi8) obj).b(f);
    }
}
