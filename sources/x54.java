// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x54 extends c44 {
    public final WeakReference a;

    public x54(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // c44
    public final void a() {
        y54.a((EditText) this.a.get(), 1);
    }
}
