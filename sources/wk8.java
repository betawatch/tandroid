// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wk8 extends FloatProperty {
    public wk8() {
        super("progress");
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Float.valueOf(((ln8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((ln8) obj).b(f);
    }
}
