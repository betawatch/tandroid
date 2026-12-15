// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xv0 implements kv7, lv7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public xv0(ov7 ov7Var, kv7 kv7Var) {
        this.a = (byte) 2;
        this.b = new f9d(ov7Var, this);
        this.c = new WeakReference(kv7Var);
    }

    @Override // lv7
    public final void a() {
        ((f9d) this.b).a();
    }

    @Override // kv7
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
                        ov7.e().n(this, ov7.i5);
                        zw0 zw0Var = (zw0) obj2;
                        if (iArr[0] != 0) {
                            zw0Var.u((ww0) obj, "scan_qr_popup_closed", new JSONObject());
                            break;
                        } else {
                            Activity activity = zw0Var.a0;
                            if (activity != null) {
                                zw0Var.h0 = zb1.k0(activity, 3, new ui9(zw0Var));
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i == 280) {
                    ((de) obj).dismiss();
                    ov7.e().n(this, i);
                    bm.g3(new ub5(this, (byte) 23), 100L);
                    break;
                }
                break;
            default:
                kv7 kv7Var = (kv7) ((WeakReference) obj2).get();
                if (kv7Var == null) {
                    zf4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                    a();
                    break;
                } else {
                    kv7Var.didReceivedNotification(i, i2, objArr);
                    break;
                }
        }
    }

    public /* synthetic */ xv0(kv7 kv7Var, Object obj, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.b = obj;
    }
}
