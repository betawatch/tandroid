// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xv0 implements zu7, av7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public xv0(dv7 dv7Var, zu7 zu7Var) {
        this.a = (byte) 2;
        this.b = new t7d(dv7Var, this);
        this.c = new WeakReference(zu7Var);
    }

    @Override // av7
    public final void a() {
        ((t7d) this.b).a();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 312) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        dv7.e().n(this, dv7.i5);
                        zw0 zw0Var = (zw0) obj2;
                        if (iArr[0] != 0) {
                            zw0Var.u((xw0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = zw0Var.a0;
                            if (activity != null) {
                                zw0Var.h0 = wb1.j0(activity, 3, new a55(zw0Var, (byte) 9));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 280) {
                    ((de) obj).dismiss();
                    dv7.e().n(this, i);
                    bm.g3(new k75(this, (byte) 24), 100L);
                    break;
                }
                break;
            default:
                zu7 zu7Var = (zu7) ((WeakReference) obj2).get();
                if (zu7Var == null) {
                    mf4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    zu7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ xv0(zu7 zu7Var, Object obj, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.b = obj;
    }
}
