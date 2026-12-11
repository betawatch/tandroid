// default package

import android.text.Editable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile vz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new nwa(cls, charSequence) : super.newEditable(charSequence);
    }
}
