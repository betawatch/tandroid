// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
