// default package

import android.text.Editable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xz3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile xz3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new twa(cls, charSequence) : super.newEditable(charSequence);
    }
}
