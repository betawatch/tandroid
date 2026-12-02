// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wj0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public wj0(xj0 xj0Var) {
        this.b = new WeakReference(xj0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((xj0) weakReference.get()).e(true);
                    break;
                }
                break;
            default:
                ((ak4) obj).D0.e(true);
                break;
        }
    }

    public wj0(ak4 ak4Var) {
        this.b = ak4Var;
    }
}
