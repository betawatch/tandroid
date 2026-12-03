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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf8 implements nd, kic, rsa, OnCompleteListener, rf3, pic, xx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, ia4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zf8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void d() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new qr2(str + obj + obj2);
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
        return new fa4[]{new ie3()};
    }

    @Override // kic
    public final Object g(Integer num, Object obj) {
        return num.intValue() == 0 ? f5b.b1(false, qf6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : qf6.E(r4.intValue(), ',');
    }

    @Override // rf3
    public final void i(f29 f29Var) {
        f29Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // xx4
    public final Object j(Object obj) {
        int i = xi9.b2;
        return 0;
    }

    @Override // rsa
    public final void k(int i) {
        mka.W0 = i;
        mka.x();
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 0:
                qdVar.dismiss();
                break;
            case 1:
                qdVar.dismiss();
                break;
            case 2:
            case 3:
            case 6:
            default:
                qdVar.dismiss();
                break;
            case 4:
                RectF rectF = ProfileActivity.a7;
                qdVar.dismiss();
                break;
            case 5:
                qdVar.dismiss();
                break;
            case 7:
                qdVar.dismiss();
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
        if (e21.a) {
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
