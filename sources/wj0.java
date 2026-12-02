// default package

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
