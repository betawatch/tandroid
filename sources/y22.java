// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements gkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gkc
    public final Object a(Object obj) {
        gd1 gd1Var;
        byte b = this.a;
        byte b2 = 6;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                e97 e97Var = (e97) obj;
                ((g32) obj2).d0 = e97Var;
                return Boolean.valueOf(MediaController.z().q0(tg4.u(e97Var), e97Var, 0L, true, null, 0L));
            case 1:
                tn8 tn8Var = (tn8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                pnb c = nr3.c((lvb.I.o() ? (byte) 3 : (byte) 6) * 0.12f, lvb.Gc);
                c.t = true;
                c.m = lvb.hf;
                imageReceiver.a0(lr5.p(q5d.b(tn8Var.b.geo, rt7.W4, rt7.x2, 15, Math.min(2, (int) Math.ceil(pl.p)))), null, null, null, new yk2(c), null, 0);
                view.addOnAttachStateChangeListener(new sn8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(pl.M(14.0f));
                return new zb1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((f55) obj2).c ? Boolean.FALSE : Boolean.valueOf(!ahc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((oj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                d36 d36Var = (d36) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    w22 w22Var = new w22(d36Var.getContext(), new s26(d36Var), false, false, false, d36Var.K1);
                    w22Var.Y0(ag6.M0(2131754421, null));
                    w22Var.d3 = new nm4(d36Var, w22Var, objArr2 == true ? 1 : 0, b2);
                    w22Var.setOnDismissListener(new h5((byte) 5));
                    w22Var.X0(1, false);
                    w22Var.v0();
                    MediaController.Z1 = true;
                    w22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    w22Var.show();
                } else if (num.intValue() == 6 && (gd1Var = d36Var.T1) != null) {
                    gd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ml6 ml6Var = (ml6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                pl.e3(new hl6(ml6Var, r3));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.a7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.f3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 7:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 8:
                e97 e97Var2 = (e97) obj;
                ((k8a) obj2).g2 = e97Var2;
                return Boolean.valueOf(MediaController.z().q0(tg4.u(e97Var2), e97Var2, 0L, true, null, 0L));
            case 9:
                y5b y5bVar = (y5b) obj2;
                return y5bVar.r[((Integer) obj).intValue() % y5bVar.r.length];
            case 10:
                apb apbVar = (apb) obj2;
                return apbVar.r[((Integer) obj).intValue() % apbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((fhc) obj2) ? Boolean.FALSE : Boolean.valueOf(!ahc.K(r0.U(r1).f));
            default:
                return new ixc((ju) obj2, (Integer) obj, (byte) 17);
        }
    }
}
