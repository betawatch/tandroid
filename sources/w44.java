// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w44 extends z24 {
    public final WeakReference a;

    public w44(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // z24
    public final void a() {
        x44.a((EditText) this.a.get(), 1);
    }
}
