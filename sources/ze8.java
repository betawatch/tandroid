// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze8 implements ed, mhc, xra, OnCompleteListener, xe3, rhc, cx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ ze8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new cr2(str + obj + obj2);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // xe3
    public final void f(n19 n19Var) {
        n19Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // mhc
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? l4b.a1(false, ve6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : ve6.E(r4.intValue(), ',');
    }

    @Override // cx4
    public final Object i(Object obj) {
        int i = hi9.b2;
        return 0;
    }

    @Override // xra
    public final void j(int i) {
        vja.X0 = i;
        vja.x();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        vja.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (r11.a) {
            ae4.b("Failed to get regid");
        }
        vja.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
            case 1:
                hdVar.dismiss();
                break;
            case 2:
                hdVar.dismiss();
                break;
            case 3:
            case 4:
            case 7:
            default:
                hdVar.dismiss();
                break;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                hdVar.dismiss();
                break;
            case 6:
                hdVar.dismiss();
                break;
            case 8:
                hdVar.dismiss();
                break;
        }
    }

    public /* synthetic */ ze8(Object obj, byte b) {
        this.a = b;
    }

    @Override // xra
    public final void m() {
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
