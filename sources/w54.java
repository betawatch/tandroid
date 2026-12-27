// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w54 extends b44 {
    public final WeakReference a;

    public w54(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // b44
    public final void a() {
        x54.a((EditText) this.a.get(), 1);
    }
}
