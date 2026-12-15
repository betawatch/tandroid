// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xv0 implements ov7, pv7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public xv0(sv7 sv7Var, ov7 ov7Var) {
        this.a = (byte) 2;
        this.b = new q9d(sv7Var, this);
        this.c = new WeakReference(ov7Var);
    }

    @Override // pv7
    public final void a() {
        ((q9d) this.b).a();
    }

    @Override // ov7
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
                        sv7.e().n(this, sv7.i5);
                        zw0 zw0Var = (zw0) obj2;
                        if (iArr[0] != 0) {
                            zw0Var.u((ww0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = zw0Var.a0;
                            if (activity != null) {
                                zw0Var.h0 = zb1.k0(activity, 3, new yi9(zw0Var));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 280) {
                    ((de) obj).dismiss();
                    sv7.e().n(this, i);
                    bm.g3(new xb5(this, (byte) 23), 100L);
                    break;
                }
                break;
            default:
                ov7 ov7Var = (ov7) ((WeakReference) obj2).get();
                if (ov7Var == null) {
                    cg4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    ov7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ xv0(ov7 ov7Var, Object obj, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.b = obj;
    }
}
