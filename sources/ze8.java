// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, uy4, wpc, qya, OnCompleteListener, jg3, bqc, kz4, Vector.TLDeserializer, e0a {
    public final /* synthetic */ byte a;

    public /* synthetic */ ze8(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void h() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) {
        throw new is2(str + obj + obj2);
    }

    @Override // e0a
    public final void a(int i) {
        ewd.b.b(i == 0 ? a0a.b : a0a.c);
    }

    @Override // uy4
    public final void c(Object obj, sy4 sy4Var, int[] iArr) {
        ei8 ei8Var = (ei8) obj;
        eq eqVar = ei8Var.e;
        if (eqVar.q(sy4Var, new ai8(ei8Var, (byte) 1)) || ei8Var.d == null) {
            byte b = ei8Var.E;
            ei8Var.d = (b == 1 || b == 2 || b == 10 || !ei8Var.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
            FrameLayout frameLayout = ei8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            bi9 bi9Var = ei8Var.r;
            if (bi9Var != null && bi9Var.getEmptyView() == null) {
                ei8Var.r.setEmptyView(ei8Var.x);
            }
            o82 o82Var = ei8Var.s;
            if (o82Var != null) {
                o82Var.f();
            }
            ei8Var.h = false;
        }
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        PeerConnectionFactory.lambda$dispose$12(j);
    }

    @Override // jg3
    public final void g(x79 x79Var) {
        x79Var.get().getClass();
        throw new ClassCastException();
    }

    @Override // wpc
    public final Object i(Integer num, Object obj) {
        return num.intValue() == 0 ? fbb.c1(false, wi6.H(',', "Stars", ((Integer) obj).intValue()), 0.66f, null) : wi6.E(r4.intValue(), ',');
    }

    @Override // kz4
    public final Object k(Object obj) {
        int i = go9.f2;
        return 0;
    }

    @Override // qya
    public final void l(int i) {
        hqa.Y0 = i;
        hqa.z();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        hqa.i = SystemClock.elapsedRealtime();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(2, str);
            return;
        }
        if (l21.a) {
            zf4.b("Failed to get regid");
        }
        hqa.g = "__FIREBASE_FAILED__";
        PushListenerController.sendRegistrationToServer(2, null);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 2:
                deVar.dismiss();
                break;
            case 3:
                deVar.dismiss();
                break;
            case 4:
            case 8:
            case 9:
            default:
                deVar.dismiss();
                break;
            case 5:
                Drawable[] drawableArr = PhotoViewer.f9;
                break;
            case 6:
                deVar.dismiss();
                break;
            case 7:
                deVar.dismiss();
                break;
            case 10:
                RectF rectF = ProfileActivity.g7;
                deVar.dismiss();
                break;
            case 11:
                deVar.dismiss();
                break;
        }
    }

    public /* synthetic */ ze8(Object obj, byte b) {
        this.a = b;
    }

    @Override // qya
    public final void p() {
    }
}
