// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
