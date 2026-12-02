// default package

import android.util.FloatProperty;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
