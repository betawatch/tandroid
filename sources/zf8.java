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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf8 implements md, kic, rsa, OnCompleteListener, qf3, pic, wx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, ia4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zf8(byte b) {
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

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // ia4
    public final fa4[] f(Uri uri, Map map) {
        return new fa4[]{new he3()};
    }

    @Override // kic
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? f5b.b1(false, pf6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : pf6.E(r4.intValue(), ',');
    }

    @Override // qf3
    public final void i(f29 f29Var) {
        f29Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // wx4
    public final Object j(Object obj) {
        int i = xi9.b2;
        return 0;
    }

    @Override // rsa
    public final void k(int i) {
        mka.W0 = i;
        mka.x();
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
        mka.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (d21.a) {
            ve4.b("Failed to get regid");
        }
        mka.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    public /* synthetic */ zf8(Object obj, byte b) {
        this.a = b;
    }

    @Override // rsa
    public final void p() {
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
