// default package

import android.text.Editable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wx3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile wx3 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new esa(cls, charSequence) : super.newEditable(charSequence);
    }
}
