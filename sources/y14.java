// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y14 extends c04 {
    public final WeakReference a;

    public y14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // c04
    public final void a() {
        z14.a((EditText) this.a.get(), 1);
    }
}
