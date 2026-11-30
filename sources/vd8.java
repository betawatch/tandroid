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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd8 implements fd, hgc, tqa, OnCompleteListener, ce3, mgc, fw4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ vd8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new jq2(str + obj + obj2);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // hgc
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? h3b.a1(false, xd6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : xd6.E(r4.intValue(), ',');
    }

    @Override // ce3
    public final void i(k09 k09Var) {
        k09Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // fw4
    public final Object k(Object obj) {
        int i = dh9.f2;
        return 0;
    }

    @Override // tqa
    public final void l(int i) {
        qia.X0 = i;
        qia.x();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        qia.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (g11.a) {
            ed4.b("Failed to get regid");
        }
        qia.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                break;
            case 1:
                idVar.dismiss();
                break;
            case 2:
                idVar.dismiss();
                break;
            case 3:
            case 4:
            case 7:
            default:
                idVar.dismiss();
                break;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                idVar.dismiss();
                break;
            case 6:
                idVar.dismiss();
                break;
            case 8:
                idVar.dismiss();
                break;
        }
    }

    public /* synthetic */ vd8(Object obj, byte b) {
        this.a = b;
    }

    @Override // tqa
    public final void o() {
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
