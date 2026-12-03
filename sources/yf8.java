// default package

import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf8 implements md, jic, qsa, OnCompleteListener, qf3, oic, vx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, ha4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ yf8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new pr2(str + obj + obj2);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // ha4
    public final ea4[] f(Uri uri, Map map) {
        return new ea4[]{new he3()};
    }

    @Override // jic
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? e5b.b1(false, of6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : of6.E(r4.intValue(), ',');
    }

    @Override // qf3
    public final void i(e29 e29Var) {
        e29Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // vx4
    public final Object j(Object obj) {
        int i = wi9.b2;
        return 0;
    }

    @Override // qsa
    public final void k(int i) {
        lka.W0 = i;
        lka.x();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 0:
                pdVar.dismiss();
                break;
            case 1:
                pdVar.dismiss();
                break;
            case 2:
            case 3:
            case 6:
            default:
                pdVar.dismiss();
                break;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                pdVar.dismiss();
                break;
            case 5:
                pdVar.dismiss();
                break;
            case 7:
                pdVar.dismiss();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        lka.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (d21.a) {
            ue4.b("Failed to get regid");
        }
        lka.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    public /* synthetic */ yf8(Object obj, byte b) {
        this.a = b;
    }

    @Override // qsa
    public final void p() {
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
